package atlas.complexity;

import java.util.Objects;

/** Fixed-width cost demonstrations. Counts measure specified operations, not nanoseconds. */
public final class BoundPatterns {
  private BoundPatterns() {}

  public record ScanResult(int index, int comparisons) {}

  /** First matching index, or -1. Input is not changed. */
  public static ScanResult findFirst(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    for (int i = 0; i < values.length; i++) {
      if (values[i] == target) return new ScanResult(i, i + 1);
    }
    return new ScanResult(-1, values.length);
  }

  /** Exactly values.length equality tests, including when no value matches. */
  public static int countMatches(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    int matches = 0;
    for (int value : values) if (value == target) matches++;
    return matches;
  }

  /** Direct index access. Java checks null and array bounds. */
  public static int readAt(int[] values, int index) {
    Objects.requireNonNull(values, "values");
    return values[index];
  }

  /** Counts unordered distinct index pairs by actually visiting each pair. */
  public static long pairLoopCount(int n) {
    requireNonnegative(n);
    long visits = 0;
    for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) visits++;
    return visits;
  }

  /** Same count without enumerating pairs. int-domain product fits long. */
  public static long pairCountFormula(int n) {
    requireNonnegative(n);
    return (long) n * (n - 1L) / 2;
  }

  /** Sum 1..n. Promotion happens before adding one or multiplying. */
  public static long consecutiveSum(int n) {
    requireNonnegative(n);
    return (long) n * (n + 1L) / 2;
  }

  /** Number of positive states n, floor(n/2), ... before reaching zero. */
  public static int halvingSteps(int n) {
    requireNonnegative(n);
    int steps = 0;
    while (n > 0) {
      n /= 2;
      steps++;
    }
    return steps;
  }

  private static void requireNonnegative(int n) {
    if (n < 0) throw new IllegalArgumentException("n must be nonnegative");
  }
}
