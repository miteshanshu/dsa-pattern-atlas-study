package atlas.arrays;

import java.util.Objects;

/** Fresh clockwise layouts. Every allocated output row is independent. */
public final class SpiralLayouts {
  private SpiralLayouts() {}

  /** Fill a rectangular result with 1..rows*columns in outside-in spiral order. */
  public static int[][] numbered(int rows, int columns) {
    checkedCount(rows, columns);
    int[][] result = new int[rows][columns];
    fill(result, columns, null);
    return result;
  }

  /** Place values in spiral order; input length must exactly match the rectangle. */
  public static int[][] fromOrder(int[] values, int rows, int columns) {
    Objects.requireNonNull(values, "values");
    int count = checkedCount(rows, columns);
    if (values.length != count) throw new IllegalArgumentException("exact cell count required");
    int[][] result = new int[rows][columns];
    fill(result, columns, values);
    return result;
  }

  private static void fill(int[][] result, int columns, int[] values) {
    int top = 0;
    int bottom = result.length - 1;
    int left = 0;
    int right = columns - 1;
    int next = 0;
    while (top <= bottom && left <= right) {
      for (int column = left; column <= right; column++) {
        result[top][column] = values == null ? next + 1 : values[next];
        next++;
      }
      top++;
      for (int row = top; row <= bottom; row++) {
        result[row][right] = values == null ? next + 1 : values[next];
        next++;
      }
      right--;
      // These guards use the updated bounds, after the first two edges.
      if (top <= bottom) {
        for (int column = right; column >= left; column--) {
          result[bottom][column] = values == null ? next + 1 : values[next];
          next++;
        }
        bottom--;
      }
      if (left <= right) {
        for (int row = bottom; row >= top; row--) {
          result[row][left] = values == null ? next + 1 : values[next];
          next++;
        }
        left++;
      }
    }
  }

  static int checkedCount(int rows, int columns) {
    if (rows < 0 || columns < 0)
      throw new IllegalArgumentException("nonnegative dimensions required");
    long count = (long) rows * columns;
    if (count > Integer.MAX_VALUE)
      throw new IllegalArgumentException("cell count exceeds int range");
    return (int) count;
  }
}
