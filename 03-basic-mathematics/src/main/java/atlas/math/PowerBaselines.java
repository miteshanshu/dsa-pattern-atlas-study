package atlas.math;

/** One multiplication per exponent unit, restricted to small comparisons. */
public final class PowerBaselines {
  public static final int MAX_LINEAR_EXPONENT = 100_000;

  private PowerBaselines() {}

  public static double repeatedDouble(double base, int exponent) {
    if (!Double.isFinite(base) || (base == 0.0 && exponent <= 0))
      throw new IllegalArgumentException("finite base; zero requires a positive exponent");
    long count = exponent < 0 ? -(long) exponent : exponent;
    if (count > MAX_LINEAR_EXPONENT)
      throw new IllegalArgumentException("linear baseline cap exceeded");
    double factor = exponent < 0 ? 1.0 / base : base, result = 1.0;
    for (long i = 0; i < count; i++) result *= factor;
    return result;
  }

  public static int countGoodLinear(int length) {
    if (length < 1 || length > MAX_LINEAR_EXPONENT)
      throw new IllegalArgumentException("linear baseline length outside cap");
    int result = 1;
    for (int index = 0; index < length; index++)
      result = ModularArithmetic.multiply(result, (index & 1) == 0 ? 5 : 4, PowerPractice.MODULUS);
    return result;
  }

  public static int repeatedMod(long base, int exponent, int modulus) {
    if (exponent < 0 || exponent > MAX_LINEAR_EXPONENT)
      throw new IllegalArgumentException("linear baseline exponent outside cap");
    int factor = ModularArithmetic.normalize(base, modulus), result = 1 % modulus;
    for (int i = 0; i < exponent; i++) result = ModularArithmetic.multiply(result, factor, modulus);
    return result;
  }
}
