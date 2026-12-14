package atlas.arrays;

/** Matrix practice helpers. Inputs are read only. */
public final class MatrixPractice {
  private MatrixPractice() {}

  /** A fresh rectangular transpose. With no output rows, Java retains no width metadata. */
  public static int[][] transpose(int[][] matrix) {
    int columns = GridWalks.rectangularColumns(matrix);
    int[][] result = new int[columns][matrix.length];
    for (int row = 0; row < matrix.length; row++) {
      for (int column = 0; column < columns; column++) {
        result[column][row] = matrix[row][column];
      }
    }
    return result;
  }

  /** Square input; count the shared center only once. Empty square has sum zero. */
  public static long diagonalSum(int[][] matrix) {
    int columns = GridWalks.rectangularColumns(matrix);
    if (columns != matrix.length) throw new IllegalArgumentException("square matrix required");
    long sum = 0;
    for (int row = 0; row < matrix.length; row++) {
      sum += matrix[row][row];
      int other = matrix.length - 1 - row;
      if (other != row) sum += matrix[row][other];
    }
    return sum;
  }
}
