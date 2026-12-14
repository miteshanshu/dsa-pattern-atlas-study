package atlas.basics;

import java.util.Objects;

public final class TraversalPatterns {
  private TraversalPatterns() {}

  /** Read every element once; no mutation. */
  public static long sum(int[] values) {
    Objects.requireNonNull(values, "values");
    long total = 0;
    for (int v : values) total += v;
    return total;
  }

  /** Return a new array of checked increments rather than partly mutate on failure. */
  public static int[] incremented(int[] values) {
    Objects.requireNonNull(values, "values");
    int[] result = new int[values.length];
    for (int i = 0; i < values.length; i++) result[i] = Math.addExact(values[i], 1);
    return result;
  }

  /** Square output with diagonal stars. */
  public static String diagonalPattern(int n) {
    if (n < 0 || n > 1000) throw new IllegalArgumentException("Expected size 0..1000");
    StringBuilder out = new StringBuilder();
    for (int row = 0; row < n; row++) {
      for (int column = 0; column < n; column++) out.append(row == column ? '*' : '.');
      out.append('\n');
    }
    return out.toString();
  }

  /** Count index pairs i < j, not distinct value pairs. */
  public static long pairCount(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    long count = 0;
    for (int i = 0; i < values.length; i++)
      for (int j = i + 1; j < values.length; j++)
        if ((long) values[i] + values[j] == target) count++;
    return count;
  }

  /** Assumes nondecreasing input. Does not reorder the caller's data. */
  public static boolean sortedPairExists(int[] values, int target) {
    Objects.requireNonNull(values, "values");
    int left = 0, right = values.length - 1;
    while (left < right) {
      long total = (long) values[left] + values[right];
      if (total == target) return true;
      if (total < target) left++;
      else right--;
    }
    return false;
  }

  /** Accept rectangular matrices, including zero rows/columns; reject ragged input. */
  public static long matrixSum(int[][] matrix) {
    Objects.requireNonNull(matrix, "matrix");
    int columns = matrix.length == 0 ? 0 : Objects.requireNonNull(matrix[0], "row").length;
    long total = 0;
    for (int[] row : matrix) {
      if (row == null || row.length != columns)
        throw new IllegalArgumentException("Expected rectangular matrix");
      for (int value : row) total = Math.addExact(total, value);
    }
    return total;
  }
}
