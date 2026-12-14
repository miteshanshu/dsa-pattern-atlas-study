package atlas.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeSet;

/** Four distinct positions, unique sorted value outputs, and explicit index/count variants. */
public final class FourSums {
  private FourSums() {}

  public record Quadruple(int first, int second, int third, int fourth)
      implements Comparable<Quadruple> {
    public Quadruple {
      if (first > second || second > third || third > fourth) {
        throw new IllegalArgumentException("quadruple values must be nondecreasing");
      }
    }

    public long sum() {
      return (long) first + second + third + fourth;
    }

    @Override
    public int compareTo(Quadruple other) {
      int c = Integer.compare(first, other.first);
      if (c == 0) c = Integer.compare(second, other.second);
      if (c == 0) c = Integer.compare(third, other.third);
      if (c == 0) c = Integer.compare(fourth, other.fourth);
      return c;
    }
  }

  /** Strictly increasing zero-based original positions, not sorted-copy indices. */
  public record Indices(int first, int second, int third, int fourth) {
    public Indices {
      if (first < 0 || first >= second || second >= third || third >= fourth) {
        throw new IllegalArgumentException("four increasing nonnegative positions required");
      }
    }
  }

  private record Pair(int first, int second) {}

  /** All n-choose-four position combinations, canonicalised and deduplicated by values. */
  public static List<Quadruple> byQuarticEnumeration(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    TreeSet<Quadruple> answer = new TreeSet<>();
    for (int a = 0; a < values.length; a++) {
      for (int b = a + 1; b < values.length; b++) {
        for (int c = b + 1; c < values.length; c++) {
          for (int d = c + 1; d < values.length; d++) {
            if ((long) values[a] + values[b] + values[c] + values[d] == target) {
              int[] q = {values[a], values[b], values[c], values[d]};
              Arrays.sort(q);
              answer.add(new Quadruple(q[0], q[1], q[2], q[3]));
            }
          }
        }
      }
    }
    return List.copyOf(answer);
  }

  /** Sorts a copy; two anchors leave an ordered pair frontier. Input stays unchanged. */
  public static List<Quadruple> bySortingAndPointers(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    if (values.length < 4 || outsideFourIntSums(target)) return List.of();
    int[] sorted = values.clone();
    Arrays.sort(sorted);
    List<Quadruple> answer = new ArrayList<>();
    for (int a = 0; a < sorted.length - 3; a++) {
      if (a > 0 && sorted[a] == sorted[a - 1]) continue;
      for (int b = a + 1; b < sorted.length - 2; b++) {
        if (b > a + 1 && sorted[b] == sorted[b - 1]) continue;
        int left = b + 1;
        int right = sorted.length - 1;
        while (left < right) {
          long sum = (long) sorted[a] + sorted[b] + sorted[left] + sorted[right];
          if (sum < target) {
            left++;
          } else if (sum > target) {
            right--;
          } else {
            answer.add(new Quadruple(sorted[a], sorted[b], sorted[left], sorted[right]));
            int usedLeft = sorted[left];
            int usedRight = sorted[right];
            while (left < right && sorted[left] == usedLeft) left++;
            while (left < right && sorted[right] == usedRight) right--;
          }
        }
      }
    }
    return List.copyOf(answer);
  }

  /** Expected quadratic lookup for ANY witness. Never an all-unique-quadruplets method. */
  public static Optional<Indices> anyIndicesByEarlierPairs(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    if (values.length < 4 || outsideFourIntSums(target)) return Optional.empty();
    Map<Long, Pair> earlier = new HashMap<>();
    for (int third = 1; third < values.length - 1; third++) {
      // Query before insertion: every stored pair ends strictly before third.
      for (int fourth = third + 1; fourth < values.length; fourth++) {
        long needed = target - (long) values[third] - values[fourth];
        Pair pair = earlier.get(needed);
        if (pair != null) {
          return Optional.of(new Indices(pair.first(), pair.second(), third, fourth));
        }
      }
      for (int first = 0; first < third; first++) {
        earlier.putIfAbsent((long) values[first] + values[third], new Pair(first, third));
      }
    }
    return Optional.empty();
  }

  /**
   * Four independent arrays. Counts position tuples, including repeated equal values. Arbitrary
   * lengths are allowed; throws ArithmeticException if the exact count exceeds long.
   */
  public static long countAcrossFourArrays(int[] a, int[] b, int[] c, int[] d, long target) {
    Objects.requireNonNull(a, "a");
    Objects.requireNonNull(b, "b");
    Objects.requireNonNull(c, "c");
    Objects.requireNonNull(d, "d");
    if (outsideFourIntSums(target)) return 0;
    Map<Long, Long> frequency = new HashMap<>();
    for (int first : a) {
      for (int second : b) {
        frequency.merge((long) first + second, 1L, Math::addExact);
      }
    }
    long count = 0;
    for (int third : c) {
      for (int fourth : d) {
        long needed = target - (long) third - fourth;
        count = Math.addExact(count, frequency.getOrDefault(needed, 0L));
      }
    }
    return count;
  }

  private static boolean outsideFourIntSums(long target) {
    return target < 4L * Integer.MIN_VALUE || target > 4L * Integer.MAX_VALUE;
  }
}
