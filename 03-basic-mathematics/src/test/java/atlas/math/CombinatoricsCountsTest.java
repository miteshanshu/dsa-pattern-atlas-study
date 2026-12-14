package atlas.math;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import org.junit.jupiter.api.Test;

class CombinatoricsCountsTest {
  @Test
  void zeroAndEmptySelectionsHaveOneConstruction() {
    assertEquals(BigInteger.ONE, CombinatoricsCounts.factorial(0));
    assertEquals(1, CombinatoricsCounts.factorialLongChecked(0));
    assertEquals(BigInteger.ONE, CombinatoricsCounts.permutations(0, 0));
    assertEquals(BigInteger.ONE, CombinatoricsCounts.combinations(0, 0));
    for (int n : new int[] {1, 20, 1000}) {
      assertEquals(BigInteger.ONE, CombinatoricsCounts.permutations(n, 0));
      assertEquals(BigInteger.ONE, CombinatoricsCounts.combinations(n, 0));
      assertEquals(BigInteger.ONE, CombinatoricsCounts.combinations(n, n));
    }
  }

  @Test
  void knownCountsDistinguishOrderedAndUnordered() {
    assertEquals(BigInteger.valueOf(120), CombinatoricsCounts.factorial(5));
    assertEquals(BigInteger.valueOf(20), CombinatoricsCounts.permutations(5, 2));
    assertEquals(BigInteger.TEN, CombinatoricsCounts.combinations(5, 2));
    assertEquals(BigInteger.valueOf(6), CombinatoricsCounts.combinations(4, 2));
  }

  @Test
  void balancedProductOracleChecksEveryFactorialThroughOneHundredAndMaximum() {
    for (int n = 0; n <= 100; n++)
      assertEquals(productRange(2, n), CombinatoricsCounts.factorial(n));
    assertEquals(productRange(2, 1000), CombinatoricsCounts.factorial(1000));
  }

  @Test
  void checkedLongHasExactTwentyBoundary() {
    assertEquals(2432902008176640000L, CombinatoricsCounts.factorialLongChecked(20));
    for (int n = 0; n <= 20; n++)
      assertEquals(
          productRange(2, n).longValueExact(), CombinatoricsCounts.factorialLongChecked(n));
    for (int n : new int[] {21, 1000, Integer.MAX_VALUE}) {
      assertThrows(ArithmeticException.class, () -> CombinatoricsCounts.factorialLongChecked(n));
    }
    assertThrows(
        IllegalArgumentException.class, () -> CombinatoricsCounts.factorialLongChecked(-1));
  }

  @Test
  void unusedChoiceSearchChecksAllSmallOrderedSelections() {
    for (int n = 0; n <= 8; n++)
      for (int k = 0; k <= n; k++) {
        assertEquals(
            BigInteger.valueOf(CombinatoricsBaselines.permutationsBySearch(n, k)),
            CombinatoricsCounts.permutations(n, k));
      }
  }

  @Test
  void fullOrderedSelectionMatchesFactorial() {
    for (int n : new int[] {0, 1, 2, 8, 20, 100, 1000}) {
      assertEquals(CombinatoricsCounts.factorial(n), CombinatoricsCounts.permutations(n, n));
      if (n > 0) assertEquals(BigInteger.valueOf(n), CombinatoricsCounts.permutations(n, 1));
    }
  }

  @Test
  void factorialRatiosAgreeAcrossAllSmallSelections() {
    for (int n = 0; n <= 45; n++)
      for (int k = 0; k <= n; k++) {
        assertEquals(
            CombinatoricsBaselines.permutationsByFactorials(n, k),
            CombinatoricsCounts.permutations(n, k));
        assertEquals(
            CombinatoricsBaselines.combinationsByFactorials(n, k),
            CombinatoricsCounts.combinations(n, k));
      }
  }

  @Test
  void additionOnlyPascalOracleChecksRowsAndSymmetry() {
    BigInteger[] row = {BigInteger.ONE};
    for (int n = 0; n <= 100; n++) {
      BigInteger sum = BigInteger.ZERO;
      for (int k = 0; k <= n; k++) {
        assertEquals(row[k], CombinatoricsCounts.combinations(n, k));
        assertEquals(row[k], CombinatoricsCounts.combinations(n, n - k));
        sum = sum.add(row[k]);
      }
      assertEquals(BigInteger.ONE.shiftLeft(n), sum);
      BigInteger[] next = new BigInteger[n + 2];
      next[0] = next[n + 1] = BigInteger.ONE;
      for (int k = 1; k <= n; k++) next[k] = row[k - 1].add(row[k]);
      row = next;
    }
  }

  @Test
  void oneRowPascalBaselinePreservesPreviousRowByDescendingUpdates() {
    for (int n = 0; n <= 35; n++)
      for (int k = 0; k <= n; k++) {
        assertEquals(
            CombinatoricsCounts.combinations(n, k),
            CombinatoricsBaselines.combinationsByPascal(n, k));
      }
    assertEquals(
        CombinatoricsCounts.combinations(1000, 500),
        CombinatoricsBaselines.combinationsByPascal(1000, 500));
  }

  @Test
  void largeExactFixturesMatchIndependentPythonMath() {
    assertEquals(
        new BigInteger("100891344545564193334812497256"),
        CombinatoricsCounts.combinations(100, 50));
    assertEquals(
        new BigInteger(
            "270288240945436569515614693625975275496152008446548287007392875106625428705522193898612483924502370165362606085021546104802209750050679917549894219699518475423665484263751733356162464079737887344364574161119497604571044985756287880514600994219426752366915856603136862602484428109296905863799821216320"),
        CombinatoricsCounts.combinations(1000, 500));
  }

  @Test
  void everyMultiplicativeBinomialStepDividesExactly() {
    for (int n = 0; n <= 80; n++) {
      for (int k = 0; k <= n; k++) {
        int selected = Math.min(k, n - k);
        BigInteger partial = BigInteger.ONE;
        for (int i = 1; i <= selected; i++) {
          BigInteger[] quotient =
              partial
                  .multiply(BigInteger.valueOf(n - selected + i))
                  .divideAndRemainder(BigInteger.valueOf(i));
          assertEquals(BigInteger.ZERO, quotient[1]);
          partial = quotient[0];
        }
        assertEquals(partial, CombinatoricsCounts.combinations(n, k));
      }
    }
  }

  @Test
  void invalidSelectionDimensionsFailInsteadOfInventingAnExtension() {
    for (int[] pair :
        new int[][] {
          {-1, 0}, {1001, 0}, {0, -1}, {3, 4}, {3, Integer.MIN_VALUE}, {Integer.MAX_VALUE, 1}
        }) {
      int n = pair[0], k = pair[1];
      assertThrows(IllegalArgumentException.class, () -> CombinatoricsCounts.permutations(n, k));
      assertThrows(IllegalArgumentException.class, () -> CombinatoricsCounts.combinations(n, k));
      assertThrows(
          IllegalArgumentException.class, () -> CombinatoricsBaselines.combinationsByPascal(n, k));
      assertThrows(
          IllegalArgumentException.class,
          () -> CombinatoricsBaselines.combinationsByFactorials(n, k));
      assertThrows(
          IllegalArgumentException.class,
          () -> CombinatoricsBaselines.permutationsByFactorials(n, k));
      assertThrows(
          IllegalArgumentException.class, () -> CombinatoricsBaselines.permutationsBySearch(n, k));
    }
    assertThrows(IllegalArgumentException.class, () -> CombinatoricsCounts.factorial(-1));
    assertThrows(IllegalArgumentException.class, () -> CombinatoricsCounts.factorial(1001));
    assertThrows(
        IllegalArgumentException.class, () -> CombinatoricsBaselines.permutationsBySearch(9, 0));
  }

  private static BigInteger productRange(int first, int last) {
    if (first > last) return BigInteger.ONE;
    if (first == last) return BigInteger.valueOf(first);
    int middle = (first + last) / 2;
    return productRange(first, middle).multiply(productRange(middle + 1, last));
  }
}
