package atlas.math;

/** Binary powers with separate floating and exact modular contracts. */
public final class PowerPatterns {
  private PowerPatterns() {}

  public static double powIterative(double base, int exponent) {
    requireDoubleDomain(base, exponent);
    long remaining = exponent; // Widen before negating Integer.MIN_VALUE.
    if (remaining < 0) {
      base = 1.0 / base;
      remaining = -remaining;
    }
    double result = 1.0, factor = base;
    while (remaining != 0) {
      if ((remaining & 1) != 0) result *= factor;
      remaining /= 2;
      if (remaining != 0) factor *= factor;
    }
    return result;
  }

  public static double powRecursive(double base, int exponent) {
    requireDoubleDomain(base, exponent);
    long remaining = exponent;
    if (remaining < 0) {
      base = 1.0 / base;
      remaining = -remaining;
    }
    return doubleNonnegative(base, remaining);
  }

  private static double doubleNonnegative(double base, long exponent) {
    if (exponent == 0) return 1.0;
    double half = doubleNonnegative(base, exponent / 2);
    double square = half * half;
    return (exponent & 1) == 0 ? square : square * base;
  }

  public static int modIterative(long base, long exponent, int modulus) {
    if (exponent < 0) throw new IllegalArgumentException("nonnegative exponent required");
    int factor = ModularArithmetic.normalize(base, modulus);
    int result = 1 % modulus;
    long remaining = exponent;
    while (remaining != 0) {
      if ((remaining & 1) != 0) result = ModularArithmetic.multiply(result, factor, modulus);
      remaining /= 2;
      if (remaining != 0) factor = ModularArithmetic.multiply(factor, factor, modulus);
    }
    return result;
  }

  public static int modRecursive(long base, long exponent, int modulus) {
    if (exponent < 0) throw new IllegalArgumentException("nonnegative exponent required");
    int factor = ModularArithmetic.normalize(base, modulus);
    return modNonnegative(factor, exponent, modulus);
  }

  private static int modNonnegative(int base, long exponent, int modulus) {
    if (exponent == 0) return 1 % modulus;
    int half = modNonnegative(base, exponent / 2, modulus);
    int square = ModularArithmetic.multiply(half, half, modulus);
    return (exponent & 1) == 0 ? square : ModularArithmetic.multiply(square, base, modulus);
  }

  private static void requireDoubleDomain(double base, int exponent) {
    if (!Double.isFinite(base) || (base == 0.0 && exponent <= 0))
      throw new IllegalArgumentException("finite base; zero requires a positive exponent");
  }
}
