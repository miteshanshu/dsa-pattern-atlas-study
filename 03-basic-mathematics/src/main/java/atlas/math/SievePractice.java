package atlas.math;

/** LeetCode 204 counts primes strictly below its input. */
public final class SievePractice {
  private SievePractice() {}

  public static int countPrimes(int limit) {
    if (limit < 0 || limit > PrimeTable.MAX_BOUND)
      throw new IllegalArgumentException("limit must be in [0,5000000]");
    if (limit < 3) return 0;
    return new PrimeTable(limit - 1).primeCount();
  }
}
