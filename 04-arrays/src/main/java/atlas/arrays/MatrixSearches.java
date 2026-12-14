package atlas.arrays;

import java.util.Objects;

/** Read-only membership searches. Ordering is a caller precondition, not validated. */
public final class MatrixSearches {
  private MatrixSearches() {}

  /** No ordering needed. Shape validation O(rows), scan O(rows * columns). */
  public static boolean scan(int[][] matrix, int target) {
    int columns = rectangularColumns(matrix);
    for (int[] row : matrix) {
      for (int column = 0; column < columns; column++) {
        if (row[column] == target) return true;
      }
    }
    return false;
  }

  /** Sorted rows only. O(rows + rows * log(columns + 1)), O(1) extra state. */
  public static boolean eachRowBinary(int[][] matrix, int target) {
    int columns = rectangularColumns(matrix);
    for (int[] row : matrix) {
      int low = 0, high = columns;
      while (low < high) {
        int middle = low + (high - low) / 2;
        if (row[middle] == target) return true;
        if (row[middle] < target) low = middle + 1;
        else high = middle;
      }
    }
    return false;
  }

  /** Reading order must be nondecreasing, including every row boundary. */
  public static boolean flattenedBinary(int[][] matrix, int target) {
    int columns = rectangularColumns(matrix);
    // Shape checks add O(rows); only the search loop is logarithmic.
    long low = 0, high = (long) matrix.length * columns;
    while (low < high) {
      long middle = low + (high - low) / 2;
      int value = matrix[(int) (middle / columns)][(int) (middle % columns)];
      if (value == target) return true;
      if (value < target) low = middle + 1;
      else high = middle;
    }
    return false;
  }

  /** Both rows and columns must be nondecreasing. O(rows + columns), O(1) space. */
  public static boolean staircase(int[][] matrix, int target) {
    int columns = rectangularColumns(matrix);
    int row = 0, column = columns - 1;
    while (row < matrix.length && column >= 0) {
      int value = matrix[row][column];
      if (value == target) return true;
      if (value > target) column--;
      else row++;
    }
    return false;
  }

  private static int rectangularColumns(int[][] matrix) {
    Objects.requireNonNull(matrix, "matrix");
    if (matrix.length == 0) return 0;
    int columns = Objects.requireNonNull(matrix[0], "row").length;
    for (int[] row : matrix) {
      Objects.requireNonNull(row, "row");
      if (row.length != columns) throw new IllegalArgumentException("rectangular matrix required");
    }
    return columns;
  }
}
