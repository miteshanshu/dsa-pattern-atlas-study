package atlas.arrays;

import java.math.BigInteger;
import java.util.Objects;

/** Position exclusion without division. Exact methods accept every int value. */
public final class ExcludingProducts {
  private ExcludingProducts() {}

  /** Independent quadratic baseline. Empty product is one. Returns a fresh array. */
  public static BigInteger[] quadratic(int[] values) {
    Objects.requireNonNull(values, "values");
    BigInteger[] result = new BigInteger[values.length];
    for (int i = 0; i < values.length; i++) {
      BigInteger product = BigInteger.ONE;
      for (int j = 0; j < values.length; j++) {
        if (i != j) product = product.multiply(BigInteger.valueOf(values[j]));
      }
      result[i] = product;
    }
    return result;
  }

  /** Explicit exclusive prefix and suffix buffers; O(n) arithmetic operations. */
  public static BigInteger[] withBuffers(int[] values) {
    Objects.requireNonNull(values, "values");
    int n = values.length;
    BigInteger[] result = new BigInteger[n];
    if (n == 0) return result;
    BigInteger[] before = new BigInteger[n];
    BigInteger[] after = new BigInteger[n];
    before[0] = BigInteger.ONE;
    for (int i = 1; i < n; i++)
      before[i] = before[i - 1].multiply(BigInteger.valueOf(values[i - 1]));
    after[n - 1] = BigInteger.ONE;
    for (int i = n - 2; i >= 0; i--)
      after[i] = after[i + 1].multiply(BigInteger.valueOf(values[i + 1]));
    for (int i = 0; i < n; i++) result[i] = before[i].multiply(after[i]);
    return result;
  }

  /** Reuses output for exclusive prefixes. BigInteger payload costs are not constant. */
  public static BigInteger[] exact(int[] values) {
    Objects.requireNonNull(values, "values");
    int n = values.length;
    BigInteger[] result = new BigInteger[n];
    if (n == 0) return result;
    result[0] = BigInteger.ONE;
    for (int i = 1; i < n; i++)
      result[i] = result[i - 1].multiply(BigInteger.valueOf(values[i - 1]));
    BigInteger suffix = BigInteger.ONE;
    for (int i = n - 1; i >= 0; i--) {
      result[i] = result[i].multiply(suffix);
      // The update comes after using the exclusive suffix; no unused total product.
      if (i > 0) suffix = suffix.multiply(BigInteger.valueOf(values[i]));
    }
    return result;
  }

  /**
   * Fixed-width variant. Requires every computed proper prefix, proper suffix and output to fit
   * int. Otherwise throws ArithmeticException, even if final outputs alone might fit. Official 238
   * supplies the stronger prefix/suffix promise. O(n) time, O(1) auxiliary words excluding fresh
   * output. Input is unchanged.
   */
  public static int[] checkedInt(int[] values) {
    Objects.requireNonNull(values, "values");
    int n = values.length;
    int[] result = new int[n];
    if (n == 0) return result;
    result[0] = 1;
    for (int i = 1; i < n; i++) result[i] = Math.multiplyExact(result[i - 1], values[i - 1]);
    int suffix = 1;
    for (int i = n - 1; i >= 0; i--) {
      result[i] = Math.multiplyExact(result[i], suffix);
      if (i > 0) suffix = Math.multiplyExact(suffix, values[i]);
    }
    return result;
  }

  /** Rectangular positive matrix; empty matrix is a labeled library extension. */
  public static int[][] matrixModulo12345(int[][] grid) {
    Objects.requireNonNull(grid, "grid");
    int rows = grid.length;
    if (rows == 0) return new int[0][];
    Objects.requireNonNull(grid[0], "row");
    int columns = grid[0].length;
    for (int[] row : grid) {
      Objects.requireNonNull(row, "row");
      if (row.length != columns) throw new IllegalArgumentException("matrix must be rectangular");
      for (int value : row)
        if (value <= 0) throw new IllegalArgumentException("entries must be positive");
    }
    int[][] result = new int[rows][columns];
    long prefix = 1;
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < columns; c++) {
        result[r][c] = (int) prefix;
        prefix = prefix * (grid[r][c] % 12345) % 12345;
      }
    }
    long suffix = 1;
    for (int r = rows - 1; r >= 0; r--) {
      for (int c = columns - 1; c >= 0; c--) {
        result[r][c] = (int) (result[r][c] * suffix % 12345);
        suffix = suffix * (grid[r][c] % 12345) % 12345;
      }
    }
    return result;
  }
}
