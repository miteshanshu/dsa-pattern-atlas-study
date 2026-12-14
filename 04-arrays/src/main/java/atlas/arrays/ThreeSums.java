package atlas.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.TreeSet;

/** Distinct-position triples, returned as unique sorted values. Inputs stay unchanged. */
public final class ThreeSums {
  private ThreeSums() {}

  public record Triple(int first, int second, int third) implements Comparable<Triple> {
    public Triple {
      if (first > second || second > third) {
        throw new IllegalArgumentException("triple values must be nondecreasing");
      }
    }

    public long sum() {
      return (long) first + second + third;
    }

    @Override
    public int compareTo(Triple other) {
      int result = Integer.compare(first, other.first);
      if (result == 0) result = Integer.compare(second, other.second);
      if (result == 0) result = Integer.compare(third, other.third);
      return result;
    }
  }

  /** All index triples are checked, then equal value triples are deduplicated. */
  public static List<Triple> byCubicEnumeration(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    TreeSet<Triple> answers = new TreeSet<>();
    for (int i = 0; i < values.length; i++) {
      for (int j = i + 1; j < values.length; j++) {
        for (int k = j + 1; k < values.length; k++) {
          if ((long) values[i] + values[j] + values[k] == target) {
            int low = Math.min(values[i], Math.min(values[j], values[k]));
            int high = Math.max(values[i], Math.max(values[j], values[k]));
            int middle = (int) ((long) values[i] + values[j] + values[k] - low - high);
            answers.add(new Triple(low, middle, high));
          }
        }
      }
    }
    return List.copyOf(answers);
  }

  /** Sorts a copy, fixes one value, and discards impossible endpoint rows or columns. */
  public static List<Triple> bySortingAndPointers(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    if (values.length < 3) return List.of();
    if (target < 3L * Integer.MIN_VALUE || target > 3L * Integer.MAX_VALUE) {
      return List.of();
    }
    int[] ordered = values.clone();
    Arrays.sort(ordered);
    List<Triple> answers = new ArrayList<>();
    for (int anchor = 0; anchor < ordered.length - 2; anchor++) {
      if (anchor > 0 && ordered[anchor] == ordered[anchor - 1]) continue;
      int left = anchor + 1;
      int right = ordered.length - 1;
      while (left < right) {
        long sum = (long) ordered[anchor] + ordered[left] + ordered[right];
        if (sum < target) {
          left++;
        } else if (sum > target) {
          right--;
        } else {
          answers.add(new Triple(ordered[anchor], ordered[left], ordered[right]));
          int usedLeft = ordered[left];
          int usedRight = ordered[right];
          while (left < right && ordered[left] == usedLeft) left++;
          while (left < right && ordered[right] == usedRight) right--;
        }
      }
    }
    return List.copyOf(answers);
  }

  /** Returns the closest sum; equal distances choose the smaller sum. Requires three values. */
  public static long closestByCubicEnumeration(int[] values, int target) {
    requireThree(values);
    long best = (long) values[0] + values[1] + values[2];
    for (int i = 0; i < values.length; i++) {
      for (int j = i + 1; j < values.length; j++) {
        for (int k = j + 1; k < values.length; k++) {
          long sum = (long) values[i] + values[j] + values[k];
          if (better(sum, best, target)) best = sum;
        }
      }
    }
    return best;
  }

  /** Same closest-sum and tie contract, using a sorted copy and quadratic endpoint scans. */
  public static long closestBySortingAndPointers(int[] values, int target) {
    requireThree(values);
    int[] ordered = values.clone();
    Arrays.sort(ordered);
    long best = (long) ordered[0] + ordered[1] + ordered[2];
    for (int anchor = 0; anchor < ordered.length - 2; anchor++) {
      if (anchor > 0 && ordered[anchor] == ordered[anchor - 1]) continue;
      int left = anchor + 1;
      int right = ordered.length - 1;
      while (left < right) {
        long sum = (long) ordered[anchor] + ordered[left] + ordered[right];
        if (better(sum, best, target)) best = sum;
        if (sum == target) return sum;
        if (sum < target) left++;
        else right--;
      }
    }
    return best;
  }

  private static boolean better(long sum, long best, int target) {
    // Three int values minus an int target has magnitude below 2^34, far below long limits.
    long distance = Math.abs(sum - target);
    long bestDistance = Math.abs(best - target);
    return distance < bestDistance || (distance == bestDistance && sum < best);
  }

  private static void requireThree(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 3) throw new IllegalArgumentException("three values required");
  }
}
