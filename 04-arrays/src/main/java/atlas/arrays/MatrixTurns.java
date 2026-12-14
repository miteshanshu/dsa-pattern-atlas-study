package atlas.arrays;

import java.util.Objects;

/** Quarter turns. In-place methods preserve outer and individual row identities. */
public final class MatrixTurns {
  private MatrixTurns() {}

  /** Clockwise square turn: transpose one triangle, then reverse each row. */
  public static void transposeReverseClockwise(int[][] matrix) {
    int n = independentSquare(matrix);
    for (int row = 0; row < n; row++) {
      for (int column = row + 1; column < n; column++) {
        int saved = matrix[row][column];
        matrix[row][column] = matrix[column][row];
        matrix[column][row] = saved;
      }
    }
    for (int[] row : matrix) {
      for (int left = 0, right = n - 1; left < right; left++, right--) {
        int saved = row[left];
        row[left] = row[right];
        row[right] = saved;
      }
    }
  }

  /** Clockwise square turn: disjoint four-cell cycles, outside layer first. */
  public static void layersClockwise(int[][] matrix) {
    int n = independentSquare(matrix);
    for (int first = 0; first < n / 2; first++) {
      int last = n - 1 - first;
      for (int column = first; column < last; column++) {
        int offset = column - first;
        int savedTop = matrix[first][column];
        matrix[first][column] = matrix[last - offset][first];
        matrix[last - offset][first] = matrix[last][last - offset];
        matrix[last][last - offset] = matrix[column][last];
        matrix[column][last] = savedTop;
      }
    }
  }

  /** Read-only rectangular baseline. Fresh output, not an in-place solution to 48. */
  public static int[][] clockwiseCopy(int[][] matrix) {
    int columns = rectangularColumns(matrix);
    int[][] result = new int[columns][matrix.length];
    for (int row = 0; row < matrix.length; row++) {
      for (int column = 0; column < columns; column++) {
        result[column][matrix.length - 1 - row] = matrix[row][column];
      }
    }
    return result;
  }

  /** Signed clockwise quarter-turn count. A fresh square result even for zero turns. */
  public static int[][] turnedCopy(int[][] matrix, int clockwiseTurns) {
    int n = squareSize(matrix);
    int turns = Math.floorMod(clockwiseTurns, 4);
    int[][] result = new int[n][n];
    for (int row = 0; row < n; row++) {
      for (int column = 0; column < n; column++) {
        switch (turns) {
          case 0 -> result[row][column] = matrix[row][column];
          case 1 -> result[column][n - 1 - row] = matrix[row][column];
          case 2 -> result[n - 1 - row][n - 1 - column] = matrix[row][column];
          case 3 -> result[n - 1 - column][row] = matrix[row][column];
          default -> throw new AssertionError("unreachable turn");
        }
      }
    }
    return result;
  }

  /** Every shape and alias check finishes before an in-place method writes. */
  private static int independentSquare(int[][] matrix) {
    int n = squareSize(matrix);
    // Pairwise identity checks keep O(1) space and O(n^2) total validation time.
    for (int row = 0; row < n; row++) {
      for (int previous = 0; previous < row; previous++) {
        if (matrix[row] == matrix[previous]) {
          throw new IllegalArgumentException("in-place rows must be independent");
        }
      }
    }
    return n;
  }

  static int squareSize(int[][] matrix) {
    int columns = rectangularColumns(matrix);
    if (columns != matrix.length) throw new IllegalArgumentException("square matrix required");
    return columns;
  }

  private static int rectangularColumns(int[][] matrix) {
    Objects.requireNonNull(matrix, "matrix");
    if (matrix.length == 0) return 0;
    Objects.requireNonNull(matrix[0], "row");
    int columns = matrix[0].length;
    for (int[] row : matrix) {
      Objects.requireNonNull(row, "row");
      if (row.length != columns) throw new IllegalArgumentException("rectangular matrix required");
    }
    return columns;
  }
}
