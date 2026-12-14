package atlas.math;

import java.math.BigInteger;

/** Counts for distinct items without replacement. BigInteger-returning methods cap n at 1000. */
public final class CombinatoricsCounts {
  private CombinatoricsCounts() {}

  public static BigInteger factorial(int n) {
    requireN(n);
    BigInteger result = BigInteger.ONE;
    for (int i = 2; i <= n; i++) result = result.multiply(BigInteger.valueOf(i));
    return result;
  }

  public static long factorialLongChecked(int n) {
    if (n < 0) throw new IllegalArgumentException("negative n");
    if (n > 20) throw new ArithmeticException("factorial does not fit signed long");
    long result = 1;
    for (int i = 2; i <= n; i++) result = Math.multiplyExact(result, i);
    return result;
  }

  public static BigInteger permutations(int n, int k) {
    requireSelection(n, k);
    BigInteger result = BigInteger.ONE;
    for (int i = 0; i < k; i++) result = result.multiply(BigInteger.valueOf(n - i));
    return result;
  }

  public static BigInteger combinations(int n, int k) {
    requireSelection(n, k);
    int selected = Math.min(k, n - k);
    BigInteger result = BigInteger.ONE;
    for (int i = 1; i <= selected; i++) {
      result = result.multiply(BigInteger.valueOf(n - selected + i)).divide(BigInteger.valueOf(i));
    }
    return result;
  }

  static void requireN(int n) {
    if (n < 0 || n > 1000) throw new IllegalArgumentException("n must be from 0 through 1000");
  }

  static void requireSelection(int n, int k) {
    requireN(n);
    if (k < 0 || k > n) throw new IllegalArgumentException("k must be from 0 through n");
  }
}
