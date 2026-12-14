package atlas.arrays;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SpiralLayoutsTest {
  /** Independent closed-form perimeter rank, not a boundary-loop oracle. */
  private static int rank(int row, int column, int rows, int columns) {
    int layer = Math.min(Math.min(row, column), Math.min(rows - 1 - row, columns - 1 - column));
    int height = rows - 2 * layer;
    int width = columns - 2 * layer;
    int before = rows * columns - height * width;
    int r = row - layer;
    int c = column - layer;
    if (height == 1) return before + c;
    if (width == 1) return before + r;
    if (r == 0) return before + c;
    if (c == width - 1) return before + width + r - 1;
    if (r == height - 1) return before + width + height - 1 + width - 2 - c;
    return before + 2 * width + height - 2 + height - 2 - r;
  }

  @Test
  void allRectanglesThroughFortyAgreeWithIndependentRingRank() {
    for (int rows = 0; rows <= 40; rows++)
      for (int cols = 0; cols <= 40; cols++) {
        int[][] result = SpiralLayouts.numbered(rows, cols);
        assertEquals(rows, result.length);
        for (int r = 0; r < rows; r++) {
          assertEquals(cols, result[r].length);
          for (int c = 0; c < cols; c++) assertEquals(rank(r, c, rows, cols) + 1, result[r][c]);
        }
      }
  }

  @Test
  void seededFullIntOrdersUseEveryInputPositionExactlyOnce() {
    Random random = new Random(42759);
    for (int test = 0; test < 1400; test++) {
      int rows = random.nextInt(31), cols = random.nextInt(31);
      int[] values = random.ints(rows * cols).toArray();
      int[] before = values.clone();
      int[][] result = SpiralLayouts.fromOrder(values, rows, cols);
      for (int r = 0; r < rows; r++)
        for (int c = 0; c < cols; c++) {
          assertEquals(values[rank(r, c, rows, cols)], result[r][c]);
        }
      assertArrayEquals(before, values);
      assertArrayEquals(values, GridWalks.boundarySpiral(result));
      assertArrayEquals(values, GridWalks.visitedSpiral(result));
    }
  }

  @Test
  void repeatedValuesExtremaAndFreshOwnership() {
    int[] values = {Integer.MIN_VALUE, 0, 0, Integer.MAX_VALUE, -1, -1};
    int[][] first = SpiralLayouts.fromOrder(values, 3, 2);
    int[][] second = SpiralLayouts.fromOrder(values, 3, 2);
    assertNotSame(first, second);
    for (int r = 0; r < 3; r++) {
      assertNotSame(values, first[r]);
      assertNotSame(first[r], second[r]);
      for (int s = r + 1; s < 3; s++) assertNotSame(first[r], first[s]);
    }
    first[0][0] = 17;
    assertEquals(Integer.MIN_VALUE, values[0]);
    assertEquals(Integer.MIN_VALUE, second[0][0]);
  }

  @Test
  void emptyDimensionsAndFreshEmptyRows() {
    assertEquals(0, SpiralLayouts.numbered(0, 17).length);
    int[][] x = SpiralLayouts.fromOrder(new int[0], 4, 0);
    assertEquals(4, x.length);
    for (int r = 0; r < 4; r++) {
      assertEquals(0, x[r].length);
      if (r > 0) assertNotSame(x[r - 1], x[r]);
    }
    assertNotSame(SpiralLayouts.numbered(0, 0), SpiralLayouts.numbered(0, 0));
  }

  @Test
  void invalidDimensionsLengthsAndOverflowRejectBeforeAllocation() {
    assertThrows(NullPointerException.class, () -> SpiralLayouts.fromOrder(null, 1, 1));
    assertThrows(IllegalArgumentException.class, () -> SpiralLayouts.numbered(-1, 2));
    assertThrows(IllegalArgumentException.class, () -> SpiralLayouts.numbered(2, -1));
    assertThrows(IllegalArgumentException.class, () -> SpiralLayouts.numbered(46341, 46341));
    assertThrows(
        IllegalArgumentException.class, () -> SpiralLayouts.numbered(Integer.MAX_VALUE, 2));
    assertThrows(IllegalArgumentException.class, () -> SpiralLayouts.fromOrder(new int[2], 1, 3));
    assertThrows(IllegalArgumentException.class, () -> SpiralLayouts.fromOrder(new int[4], 1, 3));
    assertEquals(Integer.MAX_VALUE, SpiralLayouts.checkedCount(1, Integer.MAX_VALUE));
    assertEquals(0, SpiralLayouts.checkedCount(0, Integer.MAX_VALUE));
  }

  @Test
  void thinAndLargeShapesHaveNoCornerDuplicates() {
    for (int[] shape : new int[][] {{1, 100000}, {100000, 1}, {320, 400}, {399, 400}}) {
      int[][] x = SpiralLayouts.numbered(shape[0], shape[1]);
      int[] read = GridWalks.boundarySpiral(x);
      assertEquals(shape[0] * shape[1], read.length);
      for (int i = 0; i < read.length; i++) assertEquals(i + 1, read[i]);
    }
  }

  /** Direct rank on the infinite square spiral, east/south/west/north. */
  private static long expansionRank(int row, int col, int sr, int sc) {
    long y = row - sr, x = col - sc;
    long k = Math.max(Math.abs(x), Math.abs(y));
    if (k == 0) return 0;
    long base = (2 * k - 1) * (2 * k - 1);
    if (x == k && y >= -k + 1) return base + y + k - 1;
    if (y == k) return base + 2 * k + k - 1 - x;
    if (x == -k) return base + 4 * k + k - 1 - y;
    return base + 6 * k + x + k - 1;
  }

  private static int[][] rankedExpansion(int rows, int cols, int sr, int sc) {
    int[][] result = new int[rows * cols][2];
    int i = 0;
    for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++) result[i++] = new int[] {r, c};
    Arrays.sort(result, Comparator.comparingLong(p -> expansionRank(p[0], p[1], sr, sc)));
    return result;
  }

  @Test
  void expandingEveryStartInAllSmallRectanglesMatchesClosedForm() {
    for (int rows = 1; rows <= 8; rows++)
      for (int cols = 1; cols <= 8; cols++) {
        for (int sr = 0; sr < rows; sr++)
          for (int sc = 0; sc < cols; sc++) {
            assertTrue(
                Arrays.deepEquals(
                    rankedExpansion(rows, cols, sr, sc),
                    ExpandingSpiral.coordinates(rows, cols, sr, sc)));
          }
      }
  }

  @Test
  void expandingRandomAndExtremeOfficialShapes() {
    Random random = new Random(885427);
    for (int test = 0; test < 300; test++) {
      int rows = 1 + random.nextInt(100), cols = 1 + random.nextInt(100);
      int sr = random.nextInt(rows), sc = random.nextInt(cols);
      assertTrue(
          Arrays.deepEquals(
              rankedExpansion(rows, cols, sr, sc),
              ExpandingSpiral.coordinates(rows, cols, sr, sc)));
    }
    for (int[] shape : new int[][] {{1, 100}, {100, 1}, {100, 100}}) {
      assertTrue(
          Arrays.deepEquals(
              rankedExpansion(shape[0], shape[1], 0, 0),
              ExpandingSpiral.coordinates(shape[0], shape[1], 0, 0)));
    }
  }

  @Test
  void expandingValidationAndCoordinateOwnership() {
    assertThrows(IllegalArgumentException.class, () -> ExpandingSpiral.coordinates(0, 1, 0, 0));
    assertThrows(IllegalArgumentException.class, () -> ExpandingSpiral.coordinates(1, 101, 0, 0));
    assertThrows(IllegalArgumentException.class, () -> ExpandingSpiral.coordinates(2, 2, -1, 0));
    assertThrows(IllegalArgumentException.class, () -> ExpandingSpiral.coordinates(2, 2, 0, 2));
    int[][] x = ExpandingSpiral.coordinates(2, 3, 1, 2);
    assertEquals(6, x.length);
    for (int i = 1; i < x.length; i++) assertNotSame(x[i - 1], x[i]);
    assertTrue(Arrays.deepEquals(new int[][] {{0, 0}}, ExpandingSpiral.coordinates(1, 1, 0, 0)));
  }

  @Test
  void ordinaryAdaptersKeepOfficialInstanceSignatures() {
    assertEquals(
        java.util.List.of(1, 2, 3, 6, 9, 8, 7, 4, 5),
        new atlas.arrays.spiralread.Solution()
            .spiralOrder(new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}));
    assertTrue(
        Arrays.deepEquals(
            new int[][] {{1, 2, 3}, {8, 9, 4}, {7, 6, 5}},
            new atlas.arrays.spiralgenerate.Solution().generateMatrix(3)));
    assertThrows(
        IllegalArgumentException.class,
        () -> new atlas.arrays.spiralgenerate.Solution().generateMatrix(0));
    assertThrows(
        IllegalArgumentException.class,
        () -> new atlas.arrays.spiralgenerate.Solution().generateMatrix(21));
    assertTrue(
        Arrays.deepEquals(
            new int[][] {{0, 0}, {0, 1}, {0, 2}, {0, 3}},
            new atlas.arrays.spiralexpand.Solution().spiralMatrixIII(1, 4, 0, 0)));
  }
}
