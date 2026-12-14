package atlas.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Nonempty exact-sum ranges; (0,0) means none. Equal lengths prefer earlier starts. */
public final class LongestTargetRanges {
  private LongestTargetRanges() {}

  public record Range(int startInclusive, int endExclusive) {
    public int length() {
      return endExclusive - startInclusive;
    }
  }

  private static Range better(Range best, int start, int end) {
    int length = end - start;
    if (length > best.length() || (length == best.length() && start < best.startInclusive())) {
      return new Range(start, end);
    }
    return best;
  }

  public static Range byRunningSums(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    Range best = new Range(0, 0);
    for (int start = 0; start < values.length; start++) {
      long sum = 0;
      for (int end = start; end < values.length; end++) {
        sum += values[end];
        if (sum == target) best = better(best, start, end + 1);
      }
    }
    return best;
  }

  public static Range byPrefixPairs(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    long[] prefix = new long[Math.addExact(values.length, 1)];
    for (int i = 0; i < values.length; i++) prefix[i + 1] = prefix[i] + values[i];
    Range best = new Range(0, 0);
    for (int end = 1; end < prefix.length; end++) {
      for (int start = 0; start < end; start++) {
        if (prefix[end] - prefix[start] == target) best = better(best, start, end);
      }
    }
    return best;
  }

  public static Range byEarliestPrefix(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    Range best = new Range(0, 0);
    // Every int-array subarray sum lies in this bound. It also makes subtraction safe.
    long minimum = (long) values.length * Integer.MIN_VALUE;
    long maximum = (long) values.length * Integer.MAX_VALUE;
    if (target < minimum || target > maximum) return best;
    Map<Long, Integer> earliest = new HashMap<>();
    earliest.put(0L, 0);
    long prefix = 0;
    for (int i = 0; i < values.length; i++) {
      prefix += values[i];
      Integer start = earliest.get(prefix - target);
      if (start != null) best = better(best, start, i + 1);
      // Boundary indices, not element indices. A later equal prefix cannot improve length.
      earliest.putIfAbsent(prefix, i + 1);
    }
    return best;
  }

  public static Range byNonnegativeWindow(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    for (int value : values) {
      if (value < 0) throw new IllegalArgumentException("nonnegative values required");
    }
    Range best = new Range(0, 0);
    if (target < 0) return best;
    int left = 0;
    long sum = 0;
    for (int right = 0; right < values.length; right++) {
      sum += values[right];
      while (left <= right && sum > target) sum -= values[left++];
      // Keep leading zeros on equality: removing them would lose the longest candidate.
      if (sum == target && left <= right) best = better(best, left, right + 1);
    }
    return best;
  }
}
