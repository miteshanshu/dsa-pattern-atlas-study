package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RectanglePatternsTest {
  @Test
  void everySmallBinaryRectangleAndTargetMatchesIndependentScans() {
    for (int rows = 1; rows <= 3; rows++)
      for (int columns = 1; columns <= 3; columns++) {
        int cells = rows * columns;
        for (int bits = 0; bits < (1 << cells); bits++) {
          int[][] a = new int[rows][columns];
          for (int i = 0; i < cells; i++)
            a[i / columns][i % columns] = ((bits >>> i) & 1) == 0 ? -1 : 1;
          checkRegions(a);
          for (long target = -3; target <= 3; target++)
            assertEquals(bruteCount(a, target), TargetRectangles.count(a, target));
        }
      }
  }

  @Test
  void everySmallTernaryMatrixCountsZerosAndNegatives() {
    for (int rows = 1; rows <= 2; rows++)
      for (int columns = 1; columns <= 3; columns++) {
        int total = 1;
        for (int i = 0; i < rows * columns; i++) total *= 3;
        for (int code = 0; code < total; code++) {
          int[][] a = new int[rows][columns];
          int next = code;
          for (int i = 0; i < rows * columns; i++) {
            a[i / columns][i % columns] = next % 3 - 1;
            next /= 3;
          }
          for (long target = -2; target <= 2; target++)
            assertEquals(bruteCount(a, target), TargetRectangles.count(a, target));
        }
      }
  }

  @Test
  void seededFullIntsUseBigIntegerCellOracleAndPreserveInput() {
    Random random = new Random(4302026);
    for (int trial = 0; trial < 500; trial++) {
      int[][] a = new int[1 + random.nextInt(4)][1 + random.nextInt(5)];
      for (int[] row : a) for (int c = 0; c < row.length; c++) row[c] = random.nextInt();
      int[][] before = copy(a);
      checkRegions(a);
      long target =
          trial % 2 == 0
              ? a[random.nextInt(a.length)][random.nextInt(a[0].length)]
              : random.nextInt();
      assertEquals(bruteCount(a, target), TargetRectangles.count(a, target));
      assertTrue(Arrays.deepEquals(before, a));
    }
  }

  @Test
  void transposeAndBothBandOrientationsHaveIdenticalCounts() {
    Random random = new Random(1074304);
    for (int trial = 0; trial < 400; trial++) {
      int[][] a = new int[1 + random.nextInt(5)][1 + random.nextInt(8)];
      for (int[] row : a) for (int c = 0; c < row.length; c++) row[c] = random.nextInt(7) - 3;
      int[][] transpose = new int[a[0].length][a.length];
      for (int r = 0; r < a.length; r++)
        for (int c = 0; c < a[0].length; c++) transpose[c][r] = a[r][c];
      long target = random.nextInt(13) - 6;
      assertEquals(bruteCount(a, target), TargetRectangles.count(a, target));
      assertEquals(TargetRectangles.count(a, target), TargetRectangles.count(transpose, target));
    }
  }

  @Test
  void emptyShapesAllowOnlyValidEmptyQueries() {
    for (int[][] a : new int[][][] {new int[0][0], new int[3][0]}) {
      RectangleSums p = new RectangleSums(a);
      assertEquals(a.length, p.rows());
      assertEquals(0, p.columns());
      assertEquals(0, p.sum(0, 0, a.length, 0));
      assertEquals(0, TargetRectangles.count(a, 0));
    }
    RectangleSums p = new RectangleSums(new int[][] {{1, 2}, {3, 4}});
    assertEquals(0, p.sum(1, 0, 1, 2));
    assertEquals(0, p.sum(0, 2, 2, 2));
    assertThrows(IndexOutOfBoundsException.class, () -> p.sum(1, 0, 0, 1));
    assertThrows(IndexOutOfBoundsException.class, () -> p.sum(0, 1, 1, 0));
    assertThrows(IndexOutOfBoundsException.class, () -> p.sum(-1, 0, 1, 1));
    assertThrows(IndexOutOfBoundsException.class, () -> p.sum(0, 0, 3, 1));
    assertThrows(IndexOutOfBoundsException.class, () -> p.sum(0, 0, 1, 3));
  }

  @Test
  void nullAndRaggedRowsAreRejectedBeforeCounting() {
    assertThrows(NullPointerException.class, () -> new RectangleSums(null));
    assertThrows(NullPointerException.class, () -> TargetRectangles.count(null, 0));
    for (int[][] a : new int[][][] {{null}, {{1}, null}, {{}, null}}) {
      assertThrows(NullPointerException.class, () -> new RectangleSums(a));
      assertThrows(NullPointerException.class, () -> TargetRectangles.count(a, 0));
    }
    for (int[][] a : new int[][][] {{{1}, {}}, {{}, {1}}, {{1, 2}, {3}}}) {
      assertThrows(IllegalArgumentException.class, () -> new RectangleSums(a));
      assertThrows(IllegalArgumentException.class, () -> TargetRectangles.count(a, 0));
    }
  }

  @Test
  void tableOwnsItsStateAndReturnsLongNotWrappedInt() {
    int[][] a = {{Integer.MAX_VALUE, Integer.MAX_VALUE}, {Integer.MIN_VALUE, 17}};
    RectangleSums p = new RectangleSums(a);
    assertEquals(4294967294L, p.sum(0, 0, 1, 2));
    a[0][0] = 0;
    a[1] = null;
    a[0] = null;
    assertEquals(4294967294L, p.sum(0, 0, 1, 2));
    assertEquals(2147483663L, p.sum(0, 0, 2, 2));
  }

  @Test
  void extremeTargetsCannotWrapIntoValidStoredPrefixes() {
    for (int[][] a :
        new int[][][] {{{-1, 0, 1}}, {{Integer.MAX_VALUE, Integer.MIN_VALUE}}, {{1}, {-1}}}) {
      for (long target :
          new long[] {
            Long.MIN_VALUE, Long.MAX_VALUE, Long.MIN_VALUE + 1, Long.MAX_VALUE - 1, 0, -1, 1
          }) assertEquals(bruteCount(a, target), TargetRectangles.count(a, target));
    }
    assertEquals(
        0, TargetRectangles.count(new int[][] {{Integer.MAX_VALUE, 1}}, Integer.MIN_VALUE));
    assertEquals(1, TargetRectangles.count(new int[][] {{Integer.MAX_VALUE, 1}}, 2147483648L));
  }

  @Test
  void zerosCountOccurrencesRatherThanDistinctSumsAndCanExceedInt() {
    assertEquals(9, TargetRectangles.count(new int[2][2], 0));
    assertEquals(0, TargetRectangles.count(new int[2][2], 1));
    // Pair the one-row side. A square of this cell count would do too much work.
    int columns = 65536;
    assertEquals(
        (long) columns * (columns + 1) / 2, TargetRectangles.count(new int[1][columns], 0));
  }

  @Test
  void currentOfficialExamplesAndOrdinaryInterfacesPass() {
    int[][] a = {
      {3, 0, 1, 4, 2}, {5, 6, 3, 2, 1}, {1, 2, 0, 1, 5}, {4, 1, 0, 1, 7}, {1, 0, 3, 0, 5}
    };
    var matrix = new atlas.arrays.adapters.region.NumMatrix(a);
    assertEquals(8, matrix.sumRegion(2, 1, 4, 3));
    assertEquals(11, matrix.sumRegion(1, 1, 2, 2));
    assertEquals(12, matrix.sumRegion(1, 2, 2, 4));
    var count = new atlas.arrays.adapters.targetrectangles.Solution();
    assertEquals(4, count.numSubmatrixSumTarget(new int[][] {{0, 1, 0}, {1, 1, 1}, {0, 1, 0}}, 0));
    assertEquals(5, count.numSubmatrixSumTarget(new int[][] {{1, -1}, {-1, 1}}, 0));
    assertEquals(0, count.numSubmatrixSumTarget(new int[][] {{904}}, 0));
  }

  @Test
  void adapterChecksNarrowingRatherThanSilentlyWrapping() {
    var matrix = new atlas.arrays.adapters.region.NumMatrix(new int[][] {{Integer.MAX_VALUE, 1}});
    assertThrows(ArithmeticException.class, () -> matrix.sumRegion(0, 0, 0, 1));
    var count = new atlas.arrays.adapters.targetrectangles.Solution();
    assertThrows(
        ArithmeticException.class, () -> count.numSubmatrixSumTarget(new int[1][65536], 0));
  }

  private static void checkRegions(int[][] a) {
    RectangleSums p = new RectangleSums(a);
    for (int top = 0; top <= a.length; top++)
      for (int bottom = top; bottom <= a.length; bottom++)
        for (int left = 0; left <= a[0].length; left++)
          for (int right = left; right <= a[0].length; right++)
            assertEquals(
                scan(a, top, left, bottom, right).longValueExact(),
                p.sum(top, left, bottom, right));
  }

  private static BigInteger scan(int[][] a, int top, int left, int bottom, int right) {
    BigInteger sum = BigInteger.ZERO;
    for (int r = top; r < bottom; r++)
      for (int c = left; c < right; c++) sum = sum.add(BigInteger.valueOf(a[r][c]));
    return sum;
  }

  private static long bruteCount(int[][] a, long target) {
    long count = 0;
    BigInteger desired = BigInteger.valueOf(target);
    for (int top = 0; top < a.length; top++)
      for (int bottom = top + 1; bottom <= a.length; bottom++)
        for (int left = 0; left < a[0].length; left++)
          for (int right = left + 1; right <= a[0].length; right++)
            if (scan(a, top, left, bottom, right).equals(desired)) count++;
    return count;
  }

  private static int[][] copy(int[][] a) {
    return Arrays.stream(a).map(int[]::clone).toArray(int[][]::new);
  }
}
