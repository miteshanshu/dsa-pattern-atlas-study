package atlas.arrays;

/** Contrast for Spiral Matrix III. This is not an outside-in four-boundary walk. */
public final class ExpandingSpiral {
  private ExpandingSpiral() {}

  /** Official practice domain: 1..100 rows/columns and an in-grid start. */
  public static int[][] coordinates(int rows, int columns, int startRow, int startColumn) {
    if (rows < 1 || rows > 100 || columns < 1 || columns > 100) {
      throw new IllegalArgumentException("dimensions must be in 1..100");
    }
    if (startRow < 0 || startRow >= rows || startColumn < 0 || startColumn >= columns) {
      throw new IllegalArgumentException("start must be inside grid");
    }
    int[][] result = new int[rows * columns][2];
    int count = 0;
    int row = startRow;
    int column = startColumn;
    result[count][0] = row;
    result[count++][1] = column;
    int[] dr = {0, 1, 0, -1};
    int[] dc = {1, 0, -1, 0};
    int direction = 0;
    int length = 1;
    while (count < result.length) {
      // East/south share a length. West/north share the next length.
      for (int leg = 0; leg < 2 && count < result.length; leg++) {
        for (int step = 0; step < length && count < result.length; step++) {
          row += dr[direction];
          column += dc[direction];
          // Outside steps still advance position and consume the current leg.
          if (row >= 0 && row < rows && column >= 0 && column < columns) {
            result[count][0] = row;
            result[count++][1] = column;
          }
        }
        direction = (direction + 1) % 4;
      }
      length++;
    }
    return result;
  }
}
