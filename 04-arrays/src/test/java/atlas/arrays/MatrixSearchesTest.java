package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MatrixSearchesTest {
  private static boolean oracle(int[][] matrix, int target) {
    for (int[] row : matrix) for (int value : row) if (value == target) return true;
    return false;
  }

  private static boolean orderedRows(int[][] a) {
    for (int[] row : a) for (int c = 1; c < row.length; c++)
      if (row[c - 1] > row[c]) return false;
    return true;
  }

  private static boolean orderedColumns(int[][] a) {
    for (int r = 1; r < a.length; r++) for (int c = 0; c < a[r].length; c++)
      if (a[r - 1][c] > a[r][c]) return false;
    return true;
  }

  private static boolean orderedReading(int[][] a) {
    boolean havePrevious = false;
    int previous = 0;
    for (int[] row : a) for (int value : row) {
      if (havePrevious && previous > value) return false;
      previous = value;
      havePrevious = true;
    }
    return true;
  }

  private static void check(int[][] a, int target) {
    boolean found = oracle(a, target);
    assertEquals(found, MatrixSearches.scan(a, target));
    if (orderedRows(a)) assertEquals(found, MatrixSearches.eachRowBinary(a, target));
    if (orderedReading(a)) assertEquals(found, MatrixSearches.flattenedBinary(a, target));
    if (orderedRows(a) && orderedColumns(a))
      assertEquals(found, MatrixSearches.staircase(a, target));
  }

  @Test
  void exhaustiveTernaryRectanglesThroughTwoByFour() {
    for (int rows = 0; rows <= 2; rows++) for (int columns = 0; columns <= 4; columns++) {
      int possibilities = 1;
      for (int k = 0; k < rows * columns; k++) possibilities *= 3;
      for (int code = 0; code < possibilities; code++) {
        int[][] a = new int[rows][columns];
        int value = code;
        for (int r = 0; r < rows; r++) for (int c = 0; c < columns; c++) {
          a[r][c] = value % 3 - 1;
          value /= 3;
        }
        for (int target = -2; target <= 2; target++) check(a, target);
      }
    }
  }

  @Test
  void seededRowColumnMonotoneRectanglesAndWideTallShapes() {
    Random random = new Random(429240);
    for (int iteration = 0; iteration < 1800; iteration++) {
      int rows = random.nextInt(24), columns = random.nextInt(33);
      int[][] a = new int[rows][columns];
      for (int r = 0; r < rows; r++) for (int c = 0; c < columns; c++) {
        int top = r == 0 ? -500 : a[r - 1][c];
        int left = c == 0 ? -500 : a[r][c - 1];
        a[r][c] = Math.max(top, left) + random.nextInt(4);
      }
      for (int k = 0; k < 20; k++) check(a, random.nextInt(800) - 550);
      if (rows > 0 && columns > 0) check(a, a[random.nextInt(rows)][random.nextInt(columns)]);
    }
    check(new int[][] {{1, 2, 3, 4, 5, 6, 7}}, 6);
    check(new int[][] {{-3}, {-2}, {-2}, {1}, {8}}, -2);
  }

  @Test
  void seededReadingOrderFullIntAndDuplicates() {
    Random random = new Random(42974);
    for (int iteration = 0; iteration < 900; iteration++) {
      int rows = 1 + random.nextInt(18), columns = 1 + random.nextInt(27);
      int[] values = new int[rows * columns];
      for (int i = 0; i < values.length; i++) values[i] = random.nextInt();
      Arrays.sort(values);
      int[][] a = new int[rows][columns];
      for (int r = 0; r < rows; r++) System.arraycopy(values, r * columns, a[r], 0, columns);
      for (int k = 0; k < 16; k++) check(a, random.nextInt());
      check(a, values[random.nextInt(values.length)]);
    }
    for (int target : new int[] {Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE})
      check(new int[][] {{Integer.MIN_VALUE, -1}, {-1, Integer.MAX_VALUE}}, target);
    check(new int[][] {{2, 2}, {2, 2}}, 2);
    check(new int[][] {{2, 2}, {2, 2}}, 1);
  }

  @Test
  void sortedRowsNeedNeitherOrderedColumnsNorSeparatedRanges() {
    int[][] a = {{8, 10, 20}, {-5, -1, 3}, {2, 2, 30}};
    for (int target = -7; target < 33; target++)
      assertEquals(oracle(a, target), MatrixSearches.eachRowBinary(a, target));
  }

  @Test
  void weakerPreconditionsHaveConcreteCounterexamples() {
    int[][] overlapping = {{1, 4, 7}, {2, 5, 8}};
    assertTrue(MatrixSearches.staircase(overlapping, 4));
    // Deliberately outside flattenedBinary's ordering contract.
    assertFalse(MatrixSearches.flattenedBinary(overlapping, 4));
    int[][] rowsOnly = {{10, 20}, {1, 2}};
    assertTrue(MatrixSearches.eachRowBinary(rowsOnly, 1));
    // Deliberately outside staircase's column ordering contract.
    assertFalse(MatrixSearches.staircase(rowsOnly, 1));
  }

  @Test
  void everyCheckedMethodRejectsMalformedShapeBeforeEarlyMatch() {
    for (int method = 0; method < 4; method++) {
      final int choice = method;
      assertThrows(NullPointerException.class, () -> invoke(null, 1, choice));
      assertThrows(NullPointerException.class, () -> invoke(new int[][] {{1}, null}, 1, choice));
      assertThrows(IllegalArgumentException.class,
          () -> invoke(new int[][] {{1}, {2, 3}}, 1, choice));
      assertThrows(IllegalArgumentException.class,
          () -> invoke(new int[][] {{}, {1}}, 1, choice));
      assertThrows(NullPointerException.class, () -> invoke(new int[][] {null}, 1, choice));
    }
  }

  private static boolean invoke(int[][] a, int target, int method) {
    return switch (method) {
      case 0 -> MatrixSearches.scan(a, target);
      case 1 -> MatrixSearches.eachRowBinary(a, target);
      case 2 -> MatrixSearches.flattenedBinary(a, target);
      case 3 -> MatrixSearches.staircase(a, target);
      default -> throw new AssertionError();
    };
  }

  @Test
  void zeroAreaInputsReturnFalseForEveryMethod() {
    for (int method = 0; method < 4; method++) {
      assertFalse(invoke(new int[0][], 0, method));
      assertFalse(invoke(new int[1][0], 0, method));
      assertFalse(invoke(new int[20][0], 0, method));
    }
  }

  @Test
  void readOnlyQueriesPreserveValuesRowsAndSharedReferences() {
    int[] shared = {-1, 0, 4};
    int[][] a = {shared, shared, shared};
    for (int method = 0; method < 4; method++) {
      // Repeated rows are not reading-order sorted, so do not call flattening here.
      if (method == 2) continue;
      for (int target = -2; target < 6; target++) invoke(a, target, method);
      for (int[] row : a) {
        assertSame(shared, row);
        assertArrayEquals(new int[] {-1, 0, 4}, row);
      }
    }
    int[][] reading = {{-9, 0}, {4, 7}};
    int[][] identities = reading.clone();
    for (int target = -10; target < 9; target++) MatrixSearches.flattenedBinary(reading, target);
    assertSame(identities[0], reading[0]);
    assertSame(identities[1], reading[1]);
    assertArrayEquals(new int[] {-9, 0}, reading[0]);
    assertArrayEquals(new int[] {4, 7}, reading[1]);
    int[] equal = {3, 3};
    assertTrue(MatrixSearches.flattenedBinary(new int[][] {equal, equal}, 3));
  }

  @Test
  void flattenedVirtualSizeCanExceedSignedIntWithoutHugeCellAllocation() {
    int[] shared = new int[46341];
    Arrays.fill(shared, 7);
    int[][] matrix = new int[46341][];
    Arrays.fill(matrix, shared);
    assertTrue((long) matrix.length * shared.length > Integer.MAX_VALUE);
    assertTrue(MatrixSearches.flattenedBinary(matrix, 7));
    assertFalse(MatrixSearches.flattenedBinary(matrix, 6));
    assertFalse(MatrixSearches.flattenedBinary(matrix, 8));
  }

  @Test
  void allFourOfficialExamplesPassOrdinaryAdapters() {
    var first = new atlas.arrays.adapters.searchmatrix.Solution();
    int[][] a = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
    assertTrue(first.searchMatrix(a, 3));
    assertFalse(first.searchMatrix(a, 13));
    var second = new atlas.arrays.adapters.searchmatrixii.Solution();
    int[][] b = {{1, 4, 7, 11, 15}, {2, 5, 8, 12, 19}, {3, 6, 9, 16, 22},
        {10, 13, 14, 17, 24}, {18, 21, 23, 26, 30}};
    assertTrue(second.searchMatrix(b, 5));
    assertFalse(second.searchMatrix(b, 20));
  }

  @Test
  void ordinaryAdaptersAgreeWithOraclesOnGuaranteedInputs() {
    var first = new atlas.arrays.adapters.searchmatrix.Solution();
    var second = new atlas.arrays.adapters.searchmatrixii.Solution();
    for (int rows = 1; rows <= 20; rows++) for (int columns = 1; columns <= 20; columns++) {
      int[][] a = new int[rows][columns];
      for (int r = 0; r < rows; r++) for (int c = 0; c < columns; c++)
        a[r][c] = 2 * (r * columns + c) - 500;
      for (int target = -502; target <= 302; target += 7) {
        boolean expected = oracle(a, target);
        assertEquals(expected, first.searchMatrix(a, target));
        assertEquals(expected, second.searchMatrix(a, target));
      }
    }
  }
}
