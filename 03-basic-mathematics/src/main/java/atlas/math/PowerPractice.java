package atlas.math;

/** Count independent digit choices without constructing or enumerating the strings. */
public final class PowerPractice {
  public static final int MODULUS = 1_000_000_007;
  public static final long MAX_LENGTH = 1_000_000_000_000_000L;

  private PowerPractice() {}

  public static int countGoodNumbers(long length) {
    if (length < 1 || length > MAX_LENGTH)
      throw new IllegalArgumentException("length outside published 1922 bounds");
    long evenPositions = length / 2 + length % 2;
    long oddPositions = length / 2;
    int evenChoices = PowerPatterns.modIterative(5, evenPositions, MODULUS);
    int oddChoices = PowerPatterns.modIterative(4, oddPositions, MODULUS);
    return ModularArithmetic.multiply(evenChoices, oddChoices, MODULUS);
  }
}
