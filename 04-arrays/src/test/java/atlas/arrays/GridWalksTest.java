package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class GridWalksTest {
  @Test
  void rectangularOrdersAreDifferentButVisitTheSameCells() {
    int[][] grid = {{1, 2, 3}, {4, 5, 6}};
    assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6}, GridWalks.rowMajor(grid));
    assertArrayEquals(new int[] {1, 4, 2, 5, 3, 6}, GridWalks.columnMajor(grid));
    assertArrayEquals(new int[] {1, 2, 3, 6, 5, 4}, GridWalks.boundarySpiral(grid));
    assertArrayEquals(GridWalks.boundarySpiral(grid), GridWalks.visitedSpiral(grid));
  }

  @Test
  void emptySingleRowSingleColumnAndCenterDoNotRepeatCells() {
    for (int[][] grid :
        new int[][][] {
          {},
          {{}, {}, {}},
          {{9}},
          {{1, 2, 3, 4}},
          {{1}, {2}, {3}, {4}},
          {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}
        }) {
      assertArrayEquals(ringRankOracle(grid), GridWalks.boundarySpiral(grid));
      assertArrayEquals(ringRankOracle(grid), GridWalks.visitedSpiral(grid));
    }
    assertArrayEquals(
        new int[] {1, 2, 3, 6, 9, 8, 7, 4, 5},
        GridWalks.boundarySpiral(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
  }

  @Test
  void exhaustiveShapesMatchIndependentLayerAndPerimeterRank() {
    for (int rows = 0; rows <= 35; rows++) {
      for (int columns = 0; columns <= 35; columns++) {
        int[][] grid = new int[rows][columns];
        for (int r = 0; r < rows; r++) {
          for (int c = 0; c < columns; c++) grid[r][c] = r * columns + c;
        }
        assertArrayEquals(ringRankOracle(grid), GridWalks.boundarySpiral(grid));
        assertArrayEquals(ringRankOracle(grid), GridWalks.visitedSpiral(grid));
        assertArrayEquals(flatOracle(grid, false), GridWalks.rowMajor(grid));
        assertArrayEquals(flatOracle(grid, true), GridWalks.columnMajor(grid));
      }
    }
  }

  @Test
  void randomValuesAndAliasesRemainReadOnly() {
    Random random = new Random(4260426);
    for (int trial = 0; trial < 1600; trial++) {
      int rows = random.nextInt(18);
      int columns = random.nextInt(18);
      int[][] grid = new int[rows][columns];
      for (int[] row : grid) for (int c = 0; c < columns; c++) row[c] = random.nextInt();
      int[][] before = deepCopy(grid);
      int[][] references = grid.clone();
      assertArrayEquals(ringRankOracle(grid), GridWalks.boundarySpiral(grid));
      assertArrayEquals(ringRankOracle(grid), GridWalks.visitedSpiral(grid));
      int[] result = GridWalks.rowMajor(grid);
      if (result.length > 0) result[0] ^= 1;
      GridWalks.columnMajor(grid);
      assertTrue(Arrays.deepEquals(before, grid));
      for (int r = 0; r < rows; r++) assertSame(references[r], grid[r]);
    }
    int[] row = {4, 4};
    int[][] repeated = {row, row, row};
    assertArrayEquals(new int[] {4, 4, 4, 4, 4, 4}, GridWalks.boundarySpiral(repeated));
    assertSame(repeated[0], repeated[2]);
  }

  @Test
  void raggedRowScanAllowsDifferentLengthsButRectangularWalksRejectThem() {
    int[][] ragged = {{}, {1, 2}, {}, {3}, {4, 5, 6}};
    assertArrayEquals(new int[] {1, 2, 3, 4, 5, 6}, GridWalks.rowMajor(ragged));
    assertThrows(IllegalArgumentException.class, () -> GridWalks.columnMajor(ragged));
    assertThrows(IllegalArgumentException.class, () -> GridWalks.boundarySpiral(ragged));
    assertThrows(IllegalArgumentException.class, () -> GridWalks.visitedSpiral(ragged));
    assertThrows(IllegalArgumentException.class, () -> MatrixPractice.transpose(ragged));
  }

  @Test
  void nullGridAndRowsAreRejectedEvenAfterEmptyFirstRow() {
    for (int[][] grid : new int[][][] {null, {null}, {{}, null}}) {
      assertThrows(NullPointerException.class, () -> GridWalks.rowMajor(grid));
      assertThrows(NullPointerException.class, () -> GridWalks.columnMajor(grid));
      assertThrows(NullPointerException.class, () -> GridWalks.boundarySpiral(grid));
      assertThrows(NullPointerException.class, () -> GridWalks.visitedSpiral(grid));
      assertThrows(NullPointerException.class, () -> MatrixPractice.transpose(grid));
      assertThrows(NullPointerException.class, () -> MatrixPractice.diagonalSum(grid));
    }
  }

  @Test
  void oversizedFlatOutputRejectsSharedRowsBeforeTryingAllocation() {
    int[] row = new int[50000];
    int[][] grid = new int[50000][];
    Arrays.fill(grid, row);
    assertThrows(IllegalArgumentException.class, () -> GridWalks.rowMajor(grid));
    assertThrows(IllegalArgumentException.class, () -> GridWalks.columnMajor(grid));
    assertThrows(IllegalArgumentException.class, () -> GridWalks.boundarySpiral(grid));
    assertThrows(IllegalArgumentException.class, () -> GridWalks.visitedSpiral(grid));
    assertSame(row, grid[49999]);
  }

  @Test
  void longThinAndLargeSquareShapesDoNotNeedRecursion() {
    for (int[][] grid : new int[][][] {new int[1][100000], new int[100000][1], new int[400][400]}) {
      assertEquals((long) grid.length * grid[0].length, GridWalks.boundarySpiral(grid).length);
      assertArrayEquals(GridWalks.boundarySpiral(grid), GridWalks.visitedSpiral(grid));
    }
  }

  @Test
  void transposeMatchesMappingHasFreshRowsAndRoundTripsNonemptyShapes() {
    for (int rows = 1; rows <= 25; rows++) {
      for (int columns = 1; columns <= 25; columns++) {
        int[][] matrix = new int[rows][columns];
        for (int r = 0; r < rows; r++) for (int c = 0; c < columns; c++) matrix[r][c] = r * 100 + c;
        int[][] result = MatrixPractice.transpose(matrix);
        assertEquals(columns, result.length);
        for (int c = 0; c < columns; c++) {
          assertEquals(rows, result[c].length);
          for (int r = 0; r < rows; r++) assertEquals(matrix[r][c], result[c][r]);
          for (int[] inputRow : matrix) assertNotSame(inputRow, result[c]);
          if (c > 0) assertNotSame(result[c - 1], result[c]);
        }
        assertTrue(Arrays.deepEquals(matrix, MatrixPractice.transpose(result)));
        result[0][0] = -1;
        assertEquals(0, matrix[0][0]);
      }
    }
  }

  @Test
  void zeroColumnTransposeCannotRetainAnUnrepresentedDimension() {
    assertEquals(0, MatrixPractice.transpose(new int[4][0]).length);
    assertEquals(0, MatrixPractice.transpose(new int[0][]).length);
  }

  @Test
  void diagonalSumMatchesFullScanAndCountsOddCenterOnce() {
    Random random = new Random(15721572);
    for (int n = 0; n <= 100; n++) {
      int[][] matrix = new int[n][n];
      long expected = 0;
      for (int r = 0; r < n; r++) {
        for (int c = 0; c < n; c++) {
          matrix[r][c] = random.nextInt();
          if (r == c || r + c == n - 1) expected += matrix[r][c];
        }
      }
      assertEquals(expected, MatrixPractice.diagonalSum(matrix));
    }
    assertEquals(5, MatrixPractice.diagonalSum(new int[][] {{5}}));
    assertEquals(25, MatrixPractice.diagonalSum(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
  }

  @Test
  void diagonalSumUsesLongForExtremeValuesAndRejectsNonsquare() {
    int m = Integer.MAX_VALUE;
    assertEquals(4L * m, MatrixPractice.diagonalSum(new int[][] {{m, m}, {m, m}}));
    int low = Integer.MIN_VALUE;
    assertEquals(4L * low, MatrixPractice.diagonalSum(new int[][] {{low, low}, {low, low}}));
    assertThrows(IllegalArgumentException.class, () -> MatrixPractice.diagonalSum(new int[2][3]));
    assertThrows(IllegalArgumentException.class, () -> MatrixPractice.diagonalSum(new int[2][0]));
  }

  private static int[][] deepCopy(int[][] grid) {
    return Arrays.stream(grid).map(int[]::clone).toArray(int[][]::new);
  }

  private static int[] flatOracle(int[][] grid, boolean columnsFirst) {
    int rows = grid.length;
    int columns = rows == 0 ? 0 : grid[0].length;
    int[] result = new int[rows * columns];
    for (int i = 0; i < result.length; i++) {
      result[i] = columnsFirst ? grid[i % rows][i / rows] : grid[i / columns][i % columns];
    }
    return result;
  }

  // Rank every coordinate independently by layer and distance around that layer.
  // This does not reuse shrinking-boundary loops or a direction/visited walk.
  private static int[] ringRankOracle(int[][] grid) {
    int rows = grid.length;
    int columns = rows == 0 ? 0 : grid[0].length;
    List<long[]> cells = new ArrayList<>();
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < columns; c++) {
        int layer = Math.min(Math.min(r, c), Math.min(rows - 1 - r, columns - 1 - c));
        int bottom = rows - 1 - layer;
        int right = columns - 1 - layer;
        int width = right - layer + 1;
        int height = bottom - layer + 1;
        long distance;
        if (r == layer) distance = c - layer;
        else if (c == right) distance = width - 1L + r - layer;
        else if (r == bottom) distance = width - 1L + height - 1L + right - c;
        else distance = 2L * (width - 1) + height - 1L + bottom - r;
        cells.add(new long[] {layer, distance, grid[r][c]});
      }
    }
    cells.sort(Comparator.<long[]>comparingLong(x -> x[0]).thenComparingLong(x -> x[1]));
    return cells.stream().mapToInt(x -> (int) x[2]).toArray();
  }
}
