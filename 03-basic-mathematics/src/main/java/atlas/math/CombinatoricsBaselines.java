package atlas.math;

import java.math.BigInteger;
import java.util.Arrays;

/** Contrasting exact approaches; search has a separate small-input cap. */
public final class CombinatoricsBaselines {
  private CombinatoricsBaselines() {}

  public static BigInteger permutationsByFactorials(int n, int k) {
    CombinatoricsCounts.requireSelection(n, k);
    return CombinatoricsCounts.factorial(n).divide(CombinatoricsCounts.factorial(n - k));
  }

  public static BigInteger combinationsByFactorials(int n, int k) {
    CombinatoricsCounts.requireSelection(n, k);
    BigInteger denominator =
        CombinatoricsCounts.factorial(k).multiply(CombinatoricsCounts.factorial(n - k));
    return CombinatoricsCounts.factorial(n).divide(denominator);
  }

  public static BigInteger combinationsByPascal(int n, int k) {
    CombinatoricsCounts.requireSelection(n, k);
    int selected = Math.min(k, n - k);
    BigInteger[] row = new BigInteger[selected + 1];
    Arrays.fill(row, BigInteger.ZERO);
    row[0] = BigInteger.ONE;
    for (int size = 1; size <= n; size++) {
      for (int j = Math.min(size, selected); j >= 1; j--) row[j] = row[j].add(row[j - 1]);
    }
    return row[selected];
  }

  public static long permutationsBySearch(int n, int k) {
    CombinatoricsCounts.requireSelection(n, k);
    if (n > 8) throw new IllegalArgumentException("search n must be at most 8");
    return countUnused(new boolean[n], k);
  }

  private static long countUnused(boolean[] used, int remaining) {
    if (remaining == 0) return 1;
    long total = 0;
    for (int i = 0; i < used.length; i++) {
      if (used[i]) continue;
      used[i] = true;
      total += countUnused(used, remaining - 1);
      used[i] = false;
    }
    return total;
  }
}
