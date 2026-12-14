package atlas.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Exact pair sums. Inputs remain unchanged; returned positions are zero-based and distinct. */
public final class PairSums {
  private PairSums() {}

  /** Constructor rejects invalid or reversed positions. Absence uses Optional.empty(). */
  public record IndexPair(int first, int second) {
    public IndexPair {
      if (first < 0 || second <= first) {
        throw new IllegalArgumentException("expected 0 <= first < second");
      }
    }
  }

  private record IndexedValue(int value, int originalIndex) {}

  /** First valid pair in increasing first-index, then increasing second-index order. */
  public static Optional<IndexPair> byNestedPairs(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    for (int first = 0; first < values.length; first++) {
      for (int second = first + 1; second < values.length; second++) {
        if ((long) values[first] + values[second] == target) {
          return Optional.of(new IndexPair(first, second));
        }
      }
    }
    return Optional.empty();
  }

  /** First successful second index, then earliest matching first index. */
  public static Optional<IndexPair> byEarlierValue(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    // Every possible sum of two int values fits this much smaller interval.
    // Rejecting outside it also makes target - current safe in long arithmetic.
    if (target < 2L * Integer.MIN_VALUE || target > 2L * Integer.MAX_VALUE) {
      return Optional.empty();
    }
    Map<Integer, Integer> earliestIndex = new HashMap<>();
    for (int second = 0; second < values.length; second++) {
      long complement = target - values[second];
      if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE) {
        Integer first = earliestIndex.get((int) complement);
        if (first != null) return Optional.of(new IndexPair(first, second));
      }
      // Query first, then store. One input position cannot supply both endpoints.
      earliestIndex.putIfAbsent(values[second], second);
    }
    return Optional.empty();
  }

  /**
   * Checked nondecreasing input. Returns the first match on the inward endpoint walk, not a promise
   * to return the same pair as either unsorted method.
   */
  public static Optional<IndexPair> inSorted(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    for (int i = 1; i < values.length; i++) {
      if (values[i - 1] > values[i]) {
        throw new IllegalArgumentException("values must be nondecreasing");
      }
    }
    int left = 0;
    int right = values.length - 1;
    while (left < right) {
      long sum = (long) values[left] + values[right];
      if (sum == target) return Optional.of(new IndexPair(left, right));
      if (sum < target) left++;
      else right--;
    }
    return Optional.empty();
  }

  /** Sorts a decorated copy, then returns original positions in increasing order. */
  public static Optional<IndexPair> bySortedCopy(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    IndexedValue[] ordered = new IndexedValue[values.length];
    for (int i = 0; i < values.length; i++) ordered[i] = new IndexedValue(values[i], i);
    Arrays.sort(
        ordered,
        Comparator.comparingInt(IndexedValue::value).thenComparingInt(IndexedValue::originalIndex));
    int left = 0;
    int right = ordered.length - 1;
    while (left < right) {
      long sum = (long) ordered[left].value() + ordered[right].value();
      if (sum == target) {
        int a = ordered[left].originalIndex();
        int b = ordered[right].originalIndex();
        return Optional.of(new IndexPair(Math.min(a, b), Math.max(a, b)));
      }
      if (sum < target) left++;
      else right--;
    }
    return Optional.empty();
  }
}
