package atlas.basics;

public final class NumericPatterns {
  private NumericPatterns() {}

  /** Convert before calculating; the product of any two ints fits a long. */
  public static long widenedProduct(int a, int b) {
    return (long) a * b;
  }

  /** Reject overflow instead of wrapping. */
  public static int checkedProduct(int a, int b) {
    return Math.multiplyExact(a, b);
  }

  /** Signed parity check; zero is even. */
  public static boolean even(int n) {
    return n % 2 == 0;
  }

  /** Update a flag only for valid int bit indices. */
  public static int setFlag(int state, int bit) {
    if (bit < 0 || bit >= 32) throw new IllegalArgumentException("Bit index outside 0..31");
    return state | (1 << bit);
  }

  /** Three-way classification, including the equality boundary. */
  public static int compareToThreshold(int value, int threshold) {
    return Integer.compare(value, threshold);
  }

  /** Repeatedly remove a digit from a nonnegative number. */
  public static int digitSum(int n) {
    if (n < 0) throw new IllegalArgumentException("Expected nonnegative input");
    int sum = 0;
    while (n > 0) {
      sum += n % 10;
      n /= 10;
    }
    return sum;
  }

  /** Demonstrate return-value use and copied primitive parameters. */
  public static int clamped(int value, int lower, int upper) {
    if (lower > upper) throw new IllegalArgumentException("Lower bound exceeds upper bound");
    return Math.max(lower, Math.min(value, upper));
  }
}
