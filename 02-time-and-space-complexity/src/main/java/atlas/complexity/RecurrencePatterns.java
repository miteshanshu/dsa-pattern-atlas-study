package atlas.complexity;

import java.util.Objects;

public final class RecurrencePatterns {
  private RecurrencePatterns() {}

  /** Nonnegative exponent. IEEE-754 rounding, infinity and NaN follow Java double rules. */
  public static double powerBySquaring(double base, int exponent) {
    if (exponent < 0) throw new IllegalArgumentException("negative exponent");
    if (exponent == 0) return 1.0;
    double half = powerBySquaring(base, exponent / 2);
    double square = half * half;
    return exponent % 2 == 0 ? square : square * base;
  }

  /** Splits the array by indices, without allocating subarrays. */
  public static long divideSum(int[] values) {
    Objects.requireNonNull(values, "values");
    return sumRange(values, 0, values.length);
  }

  private static long sumRange(int[] values, int from, int to) {
    if (from == to) return 0;
    if (to - from == 1) return values[from];
    int middle = from + (to - from) / 2;
    return sumRange(values, from, middle) + sumRange(values, middle, to);
  }

  /** A deliberate linear-depth example. Java does not guarantee tail-call elimination. */
  public static long linearRecursiveSum(int[] values) {
    Objects.requireNonNull(values, "values");
    return suffixSum(values, 0);
  }

  private static long suffixSum(int[] values, int index) {
    if (index == values.length) return 0;
    return values[index] + suffixSum(values, index + 1);
  }
}
