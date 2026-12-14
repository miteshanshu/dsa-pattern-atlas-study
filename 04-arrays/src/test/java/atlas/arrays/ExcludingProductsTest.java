package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ExcludingProductsTest {
  @Test
  void everySmallArrayMatchesIndependentQuadraticOracle() {
    for (int n = 0; n <= 6; n++) {
      int count = (int) Math.pow(5, n);
      for (int code = 0; code < count; code++) {
        int[] a = new int[n];
        int x = code;
        for (int i = 0; i < n; i++) {
          a[i] = x % 5 - 2;
          x /= 5;
        }
        BigInteger[] expected = independentOracle(a);
        assertArrayEquals(expected, ExcludingProducts.quadratic(a));
        assertArrayEquals(expected, ExcludingProducts.withBuffers(a));
        assertArrayEquals(expected, ExcludingProducts.exact(a));
        assertArrayEquals(toInts(expected), ExcludingProducts.checkedInt(a));
      }
    }
  }

  @Test
  void seededFullIntArraysAreExactWithoutLongAssumptions() {
    Random random = new Random(4182026);
    for (int t = 0; t < 1500; t++) {
      int[] a = new int[random.nextInt(20)];
      for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
      if (a.length > 0 && t % 3 == 0) a[random.nextInt(a.length)] = 0;
      var expected = independentOracle(a);
      assertArrayEquals(expected, ExcludingProducts.exact(a));
      assertArrayEquals(expected, ExcludingProducts.withBuffers(a));
    }
  }

  @Test
  void twoOfficial238ExamplesUseExactAdapter() {
    var a = new atlas.arrays.adapters.productexceptself.Solution();
    assertArrayEquals(new int[] {24, 12, 8, 6}, a.productExceptSelf(new int[] {1, 2, 3, 4}));
    assertArrayEquals(new int[] {0, 0, 9, 0, 0}, a.productExceptSelf(new int[] {-1, 1, 0, -3, 3}));
  }

  @Test
  void twoOfficial2906ExamplesUseExactAdapter() {
    var a = new atlas.arrays.adapters.productmatrix.Solution();
    assertMatrix(
        new int[][] {{24, 12}, {8, 6}}, a.constructProductMatrix(new int[][] {{1, 2}, {3, 4}}));
    assertMatrix(
        new int[][] {{2}, {0}, {0}}, a.constructProductMatrix(new int[][] {{12345}, {2}, {1}}));
  }

  @Test
  void zeroCountsAndPositionsExcludeByIndex() {
    for (int[] a :
        new int[][] {{0, 3, 4}, {3, 0, 4}, {3, 4, 0}, {0, 0, 4}, {0, 0, 0}, {-2, -2, -2}}) {
      assertArrayEquals(independentOracle(a), ExcludingProducts.exact(a));
      assertArrayEquals(toInts(independentOracle(a)), ExcludingProducts.checkedInt(a));
    }
  }

  @Test
  void exactProductsGoBeyondLongAndRetainSigns() {
    int[] a = {Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE};
    var expected = independentOracle(a);
    assertTrue(expected[0].abs().bitLength() > 63);
    assertArrayEquals(expected, ExcludingProducts.exact(a));
  }

  @Test
  void noUnusedTotalProductOrElementValidationChangesContract() {
    assertArrayEquals(
        new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE},
        ExcludingProducts.checkedInt(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}));
    assertArrayEquals(
        new int[] {-1, Integer.MIN_VALUE},
        ExcludingProducts.checkedInt(new int[] {Integer.MIN_VALUE, -1}));
    assertArrayEquals(new int[] {1}, ExcludingProducts.checkedInt(new int[] {Integer.MIN_VALUE}));
  }

  @Test
  void checkedIntermediateAndOutputOverflowAreExplicit() {
    assertThrows(
        ArithmeticException.class,
        () -> ExcludingProducts.checkedInt(new int[] {50000, 50000, 50000}));
    int[] masked = {Integer.MAX_VALUE, Integer.MAX_VALUE, 0, 0};
    assertArrayEquals(
        new BigInteger[] {BigInteger.ZERO, BigInteger.ZERO, BigInteger.ZERO, BigInteger.ZERO},
        ExcludingProducts.exact(masked));
    assertThrows(ArithmeticException.class, () -> ExcludingProducts.checkedInt(masked));
    assertThrows(
        ArithmeticException.class,
        () -> ExcludingProducts.checkedInt(new int[] {0, 0, Integer.MAX_VALUE, Integer.MAX_VALUE}));
    assertThrows(
        ArithmeticException.class, () -> ExcludingProducts.checkedInt(new int[] {50000, 0, 50000}));
  }

  @Test
  void emptySingletonNullAndFreshOwnership() {
    assertArrayEquals(new BigInteger[0], ExcludingProducts.exact(new int[0]));
    assertArrayEquals(new BigInteger[] {BigInteger.ONE}, ExcludingProducts.exact(new int[] {0}));
    assertArrayEquals(new int[0], ExcludingProducts.checkedInt(new int[0]));
    assertThrows(NullPointerException.class, () -> ExcludingProducts.exact(null));
    assertThrows(NullPointerException.class, () -> ExcludingProducts.withBuffers(null));
    assertThrows(NullPointerException.class, () -> ExcludingProducts.quadratic(null));
    assertThrows(NullPointerException.class, () -> ExcludingProducts.checkedInt(null));
    int[] a = {2, 3, 4};
    int[] before = a.clone();
    BigInteger[] first = ExcludingProducts.exact(a);
    first[0] = BigInteger.TEN;
    assertArrayEquals(independentOracle(a), ExcludingProducts.exact(a));
    int[] fixed = ExcludingProducts.checkedInt(a);
    fixed[0] = -1;
    ExcludingProducts.withBuffers(a);
    ExcludingProducts.quadratic(a);
    assertArrayEquals(before, a);
  }

  @Test
  void maximumOfficialArrayLengthIsLinearAndZeroSafe() {
    int[] a = new int[100000];
    Arrays.fill(a, 1);
    assertArrayEquals(a, ExcludingProducts.checkedInt(a));
    a[50000] = 0;
    int[] expected = new int[a.length];
    expected[50000] = 1;
    assertArrayEquals(expected, ExcludingProducts.checkedInt(a));
    a[99999] = 0;
    assertArrayEquals(new int[a.length], ExcludingProducts.checkedInt(a));
  }

  @Test
  void seededMatricesMatchBigIntegerExclusionModulo() {
    Random random = new Random(2906238);
    for (int t = 0; t < 700; t++) {
      int rows = 1 + random.nextInt(4), cols = 1 + random.nextInt(5);
      int[][] grid = new int[rows][cols];
      for (int[] row : grid)
        for (int c = 0; c < cols; c++) row[c] = 1 + random.nextInt(Integer.MAX_VALUE);
      if (t % 4 == 0) grid[0][0] = 12345;
      assertMatrix(matrixOracle(grid), ExcludingProducts.matrixModulo12345(grid));
    }
  }

  @Test
  void compositeModulusAndLargeReducedProductsDoNotUseDivision() {
    for (int[][] a :
        new int[][][] {
          {{3, 5}, {823, 7}},
          {{12345, 12345}},
          {{Integer.MAX_VALUE, Integer.MAX_VALUE, 2}},
          {{12344, 12344}, {12344, 12344}}
        }) assertMatrix(matrixOracle(a), ExcludingProducts.matrixModulo12345(a));
  }

  @Test
  void matrixValidationAndOwnershipPrecedeComputation() {
    assertThrows(NullPointerException.class, () -> ExcludingProducts.matrixModulo12345(null));
    assertThrows(
        NullPointerException.class, () -> ExcludingProducts.matrixModulo12345(new int[][] {null}));
    assertThrows(
        IllegalArgumentException.class,
        () -> ExcludingProducts.matrixModulo12345(new int[][] {{1}, {2, 3}}));
    assertThrows(
        IllegalArgumentException.class,
        () -> ExcludingProducts.matrixModulo12345(new int[][] {{1, 2}, {3, 0}}));
    assertThrows(
        IllegalArgumentException.class,
        () -> ExcludingProducts.matrixModulo12345(new int[][] {{-1}}));
    assertEquals(0, ExcludingProducts.matrixModulo12345(new int[0][]).length);
    assertMatrix(new int[][] {{}, {}}, ExcludingProducts.matrixModulo12345(new int[][] {{}, {}}));
    assertMatrix(new int[][] {{1}}, ExcludingProducts.matrixModulo12345(new int[][] {{9}}));
    int[][] a = {{1, 2}, {3, 4}};
    int[][] expected = {{1, 2}, {3, 4}};
    int[][] out = ExcludingProducts.matrixModulo12345(a);
    out[0][0] = -1;
    assertNotSame(out[0], out[1]);
    assertNotSame(out[0], a[0]);
    assertMatrix(expected, a);
  }

  @Test
  void maximumOfficialMatrixCellCountAndOrientation() {
    int[][] a = new int[1][100000];
    Arrays.fill(a[0], 1);
    assertMatrix(a, ExcludingProducts.matrixModulo12345(a));
    int[][] b = new int[100000][1];
    for (int[] row : b) row[0] = 1;
    assertMatrix(b, ExcludingProducts.matrixModulo12345(b));
  }

  private static BigInteger[] independentOracle(int[] a) {
    BigInteger[] out = new BigInteger[a.length];
    for (int skip = 0; skip < a.length; skip++) {
      BigInteger x = BigInteger.ONE;
      for (int j = a.length - 1; j >= 0; j--)
        if (j != skip) x = BigInteger.valueOf(a[j]).multiply(x);
      out[skip] = x;
    }
    return out;
  }

  private static int[] toInts(BigInteger[] a) {
    int[] out = new int[a.length];
    for (int i = 0; i < a.length; i++) out[i] = a[i].intValueExact();
    return out;
  }

  private static int[][] matrixOracle(int[][] a) {
    int rows = a.length, cols = a[0].length;
    int[] flat = new int[rows * cols];
    for (int r = 0; r < rows; r++) System.arraycopy(a[r], 0, flat, r * cols, cols);
    BigInteger[] exact = independentOracle(flat);
    int[][] out = new int[rows][cols];
    for (int i = 0; i < exact.length; i++)
      out[i / cols][i % cols] = exact[i].mod(BigInteger.valueOf(12345)).intValueExact();
    return out;
  }

  private static void assertMatrix(int[][] expected, int[][] actual) {
    assertEquals(expected.length, actual.length);
    for (int r = 0; r < expected.length; r++) assertArrayEquals(expected[r], actual[r]);
  }
}
