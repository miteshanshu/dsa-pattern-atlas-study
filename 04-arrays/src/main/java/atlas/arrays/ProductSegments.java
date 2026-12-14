package atlas.arrays;

import java.math.BigInteger;
import java.util.Objects;

/** Nonempty contiguous products. Input arrays are read only. */
public final class ProductSegments {
  private ProductSegments() {}

  public record Segment(BigInteger product, int from, int toExclusive) {
    public Segment {
      Objects.requireNonNull(product, "product");
      if (from < 0 || toExclusive <= from) throw new IllegalArgumentException("empty range");
    }
  }

  /** Exact arithmetic. Ties use the earliest start, then the earliest end. */
  public static Segment maximum(int[] values) {
    requireNonempty(values);
    Segment high = new Segment(BigInteger.valueOf(values[0]), 0, 1);
    Segment low = high;
    Segment best = high;
    for (int i = 1; i < values.length; i++) {
      BigInteger value = BigInteger.valueOf(values[i]);
      if (values[i] == 0) {
        // Every ending product is zero. Its earliest witness starts at index zero.
        high = new Segment(BigInteger.ZERO, 0, i + 1);
        low = high;
        best = larger(best, high);
        continue;
      }
      Segment alone = new Segment(value, i, i + 1);
      // Both extensions use the previous endpoint's states.
      Segment fromHigh = new Segment(high.product().multiply(value), high.from(), i + 1);
      Segment fromLow = new Segment(low.product().multiply(value), low.from(), i + 1);
      high = larger(alone, larger(fromHigh, fromLow));
      low = smaller(alone, smaller(fromHigh, fromLow));
      best = larger(best, high);
    }
    return best;
  }

  /** Independent quadratic baseline, retaining every start position. */
  public static Segment bruteForce(int[] values) {
    requireNonempty(values);
    Segment best = new Segment(BigInteger.valueOf(values[0]), 0, 1);
    for (int start = 0; start < values.length; start++) {
      BigInteger product = BigInteger.ONE;
      for (int end = start; end < values.length; end++) {
        product = product.multiply(BigInteger.valueOf(values[end]));
        best = larger(best, new Segment(product, start, end + 1));
      }
    }
    return best;
  }

  /** Integer-domain contrast: scan prefixes and suffixes of each zero-free block. */
  public static BigInteger prefixSuffix(int[] values) {
    requireNonempty(values);
    BigInteger prefix = BigInteger.ONE;
    BigInteger suffix = BigInteger.ONE;
    BigInteger best = BigInteger.valueOf(values[0]);
    for (int i = 0; i < values.length; i++) {
      if (prefix.signum() == 0) prefix = BigInteger.ONE;
      if (suffix.signum() == 0) suffix = BigInteger.ONE;
      prefix = prefix.multiply(BigInteger.valueOf(values[i]));
      suffix = suffix.multiply(BigInteger.valueOf(values[values.length - 1 - i]));
      best = best.max(prefix).max(suffix);
    }
    return best;
  }

  /**
   * Fixed-width alternative. Throws if either ending-state extension overflows long, even when the
   * final maximum would fit. This is not an arbitrary-int-array solver.
   */
  public static long maximumCheckedLong(int[] values) {
    requireNonempty(values);
    long high = values[0];
    long low = high;
    long best = high;
    for (int i = 1; i < values.length; i++) {
      long value = values[i];
      long extendHigh = Math.multiplyExact(high, value);
      long extendLow = Math.multiplyExact(low, value);
      high = Math.max(value, Math.max(extendHigh, extendLow));
      low = Math.min(value, Math.min(extendHigh, extendLow));
      best = Math.max(best, high);
    }
    return best;
  }

  private static Segment larger(Segment a, Segment b) {
    int comparison = a.product().compareTo(b.product());
    return comparison > 0 || (comparison == 0 && earlier(a, b)) ? a : b;
  }

  private static Segment smaller(Segment a, Segment b) {
    int comparison = a.product().compareTo(b.product());
    return comparison < 0 || (comparison == 0 && earlier(a, b)) ? a : b;
  }

  private static boolean earlier(Segment a, Segment b) {
    return a.from() < b.from() || (a.from() == b.from() && a.toExclusive() <= b.toExclusive());
  }

  private static void requireNonempty(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) throw new IllegalArgumentException("nonempty array required");
  }
}
