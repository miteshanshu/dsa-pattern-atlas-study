package atlas.math;

/** Signed-long operands with a positive int modulus. No unchecked long-modulus promise. */
public final class ModularArithmetic {
  private ModularArithmetic() {}

  public static int normalize(long value, int modulus) {
    if (modulus <= 0) throw new IllegalArgumentException("positive modulus required");
    long remainder = value % modulus;
    return (int) (remainder < 0 ? remainder + modulus : remainder);
  }

  public static int add(long first, long second, int modulus) {
    int a = normalize(first, modulus), b = normalize(second, modulus);
    return (int) (((long) a + b) % modulus);
  }

  public static int multiply(long first, long second, int modulus) {
    int a = normalize(first, modulus), b = normalize(second, modulus);
    return (int) (((long) a * b) % modulus);
  }
}
