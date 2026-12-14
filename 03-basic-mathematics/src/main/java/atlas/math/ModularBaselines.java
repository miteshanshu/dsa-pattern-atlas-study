package atlas.math;

import java.math.BigInteger;

/** Form the exact full result before reducing. Useful as an allocation-heavy baseline. */
public final class ModularBaselines {
  private ModularBaselines() {}

  public static int normalize(long value, int modulus) {
    requirePositive(modulus);
    return BigInteger.valueOf(value).mod(BigInteger.valueOf(modulus)).intValueExact();
  }

  public static int add(long first, long second, int modulus) {
    requirePositive(modulus);
    return BigInteger.valueOf(first)
        .add(BigInteger.valueOf(second))
        .mod(BigInteger.valueOf(modulus))
        .intValueExact();
  }

  public static int multiply(long first, long second, int modulus) {
    requirePositive(modulus);
    return BigInteger.valueOf(first)
        .multiply(BigInteger.valueOf(second))
        .mod(BigInteger.valueOf(modulus))
        .intValueExact();
  }

  private static void requirePositive(int modulus) {
    if (modulus <= 0) throw new IllegalArgumentException("positive modulus required");
  }
}
