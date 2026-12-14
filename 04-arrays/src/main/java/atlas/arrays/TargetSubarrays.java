package atlas.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Counts nonempty contiguous ranges without changing the input. */
public final class TargetSubarrays {
  private TargetSubarrays() {}

  public static long byRescanning(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    long count = 0;
    for (int start = 0; start < values.length; start++) {
      for (int end = start; end < values.length; end++) {
        long sum = 0;
        for (int i = start; i <= end; i++) sum += values[i];
        if (sum == target) count++;
      }
    }
    return count;
  }

  public static long byRunningSums(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    long count = 0;
    for (int start = 0; start < values.length; start++) {
      long sum = 0;
      for (int end = start; end < values.length; end++) {
        sum += values[end];
        if (sum == target) count++;
      }
    }
    return count;
  }

  public static long byPrefixPairs(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    long[] prefix = new long[Math.addExact(values.length, 1)];
    for (int i = 0; i < values.length; i++) prefix[i + 1] = prefix[i] + values[i];
    long count = 0;
    for (int end = 1; end < prefix.length; end++) {
      for (int start = 0; start < end; start++) {
        if (prefix[end] - prefix[start] == target) count++;
      }
    }
    return count;
  }

  public static long byPrefixFrequencies(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    // Besides rejecting impossible targets, this bound makes prefix - target safe.
    long minimum = (long) values.length * Integer.MIN_VALUE;
    long maximum = (long) values.length * Integer.MAX_VALUE;
    if (target < minimum || target > maximum) return 0;
    Map<Long, Long> earlier = new HashMap<>();
    earlier.put(0L, 1L);
    long prefix = 0;
    long count = 0;
    for (int value : values) {
      prefix += value;
      // Query first: the current boundary cannot start a nonempty range ending here.
      count += earlier.getOrDefault(prefix - target, 0L);
      earlier.put(prefix, earlier.getOrDefault(prefix, 0L) + 1);
    }
    return count;
  }
}
