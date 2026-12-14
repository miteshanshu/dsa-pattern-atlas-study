package atlas.arrays.adapters.region;

import atlas.arrays.RectangleSums;

/** LeetCode304 inclusive endpoint interface; the core table uses half-open bounds. */
public class NumMatrix {
  private final RectangleSums sums;

  public NumMatrix(int[][] matrix) {
    sums = new RectangleSums(matrix);
  }

  public int sumRegion(int row1, int col1, int row2, int col2) {
    return Math.toIntExact(sums.sum(row1, col1, Math.addExact(row2, 1), Math.addExact(col2, 1)));
  }
}
