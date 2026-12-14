package atlas.math;

/** Independent repeated trial tests for small-input comparison. */
public final class PrimeTableBaselines {
  private PrimeTableBaselines() {}

  public static boolean[] flagsByTrial(int bound) {
    if (bound < 0 || bound > PrimeTable.MAX_BOUND)
      throw new IllegalArgumentException("bound must be in [0,5000000]");
    boolean[] prime = new boolean[bound + 1];
    for (int value = 2; value <= bound; value++)
      prime[value] = NumberTheoryPatterns.isPrimeTrial(value);
    return prime;
  }
}
