package atlas.arrays;

import java.util.Objects;

/** A detached padded prefix table. Query endpoints are half-open. */
public final class RectangleSums {
  private final int rows;
  private final int columns;
  private final long[][] prefix;

  public RectangleSums(int[][] matrix) {
    columns = columnsOf(matrix);
    rows = matrix.length;
    prefix = new long[Math.addExact(rows, 1)][Math.addExact(columns, 1)];
    for (int row = 0; row < rows; row++) {
      long rowSum = 0;
      for (int column = 0; column < columns; column++) {
        rowSum = Math.addExact(rowSum, matrix[row][column]);
        prefix[row + 1][column + 1] = Math.addExact(prefix[row][column + 1], rowSum);
      }
    }
  }

  /** Empty rectangles are allowed. Invalid or reversed endpoints are rejected. */
  public long sum(int top, int left, int bottom, int right) {
    if (top < 0 || left < 0 || bottom < top || right < left || bottom > rows || right > columns) {
      throw new IndexOutOfBoundsException("Expected ordered half-open rectangle endpoints");
    }
    // Subtract vertical strips first. Checked intermediates may throw even if a
    // mathematically rearranged final expression would fit in a long.
    long throughRight = Math.subtractExact(prefix[bottom][right], prefix[top][right]);
    long beforeLeft = Math.subtractExact(prefix[bottom][left], prefix[top][left]);
    return Math.subtractExact(throughRight, beforeLeft);
  }

  public int rows() {
    return rows;
  }

  public int columns() {
    return columns;
  }

  static int columnsOf(int[][] matrix) {
    Objects.requireNonNull(matrix, "matrix");
    if (matrix.length == 0) return 0;
    int columns = Objects.requireNonNull(matrix[0], "row").length;
    for (int[] row : matrix) {
      Objects.requireNonNull(row, "row");
      if (row.length != columns) throw new IllegalArgumentException("Ragged matrix");
    }
    return columns;
  }
}
