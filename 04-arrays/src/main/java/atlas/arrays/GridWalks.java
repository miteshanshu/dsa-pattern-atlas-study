package atlas.arrays;

import java.util.Objects;

/** Read-only walks. Returned value arrays are new and do not share matrix storage. */
public final class GridWalks {
  private GridWalks() {}

  /** Ragged rows are allowed, but null rows are not. Time is O(rows + cells). */
  public static int[] rowMajor(int[][] grid) {
    int size = cellCount(grid);
    int[] result = new int[size];
    int next = 0;
    for (int[] row : grid) {
      for (int value : row) result[next++] = value;
    }
    return result;
  }

  /** Requires a rectangular shape, including zero rows or zero columns. */
  public static int[] columnMajor(int[][] grid) {
    int columns = rectangularColumns(grid);
    int[] result = new int[cellCount(grid)];
    int next = 0;
    for (int column = 0; column < columns; column++) {
      for (int row = 0; row < grid.length; row++) result[next++] = grid[row][column];
    }
    return result;
  }

  /** Clockwise outside-in traversal. Four bounds replace a visited table. */
  public static int[] boundarySpiral(int[][] grid) {
    int columns = rectangularColumns(grid);
    int[] result = new int[cellCount(grid)];
    int next = 0;
    int top = 0;
    int bottom = grid.length - 1;
    int left = 0;
    int right = columns - 1;
    while (top <= bottom && left <= right) {
      for (int column = left; column <= right; column++) result[next++] = grid[top][column];
      top++;
      for (int row = top; row <= bottom; row++) result[next++] = grid[row][right];
      right--;
      // A single remaining row or column must not be visited twice.
      if (top <= bottom) {
        for (int column = right; column >= left; column--) result[next++] = grid[bottom][column];
        bottom--;
      }
      if (left <= right) {
        for (int row = bottom; row >= top; row--) result[next++] = grid[row][left];
        left++;
      }
    }
    return result;
  }

  /** Direct simulation baseline. Extra visited storage is O(rows + cells). */
  public static int[] visitedSpiral(int[][] grid) {
    int columns = rectangularColumns(grid);
    int size = cellCount(grid);
    int[] result = new int[size];
    if (size == 0) return result;
    boolean[][] seen = new boolean[grid.length][columns];
    int[] dr = {0, 1, 0, -1};
    int[] dc = {1, 0, -1, 0};
    int row = 0;
    int column = 0;
    int direction = 0;
    for (int next = 0; next < size; next++) {
      result[next] = grid[row][column];
      seen[row][column] = true;
      // There is no next cell after the final emission.
      if (next == size - 1) break;
      int nr = row + dr[direction];
      int nc = column + dc[direction];
      if (nr < 0 || nr >= grid.length || nc < 0 || nc >= columns || seen[nr][nc]) {
        direction = (direction + 1) % 4;
        nr = row + dr[direction];
        nc = column + dc[direction];
      }
      row = nr;
      column = nc;
    }
    return result;
  }

  /** Validates all rows before any output allocation. */
  static int rectangularColumns(int[][] grid) {
    Objects.requireNonNull(grid, "grid");
    int columns = grid.length == 0 ? 0 : Objects.requireNonNull(grid[0], "row").length;
    for (int[] row : grid) {
      Objects.requireNonNull(row, "row");
      if (row.length != columns) throw new IllegalArgumentException("rectangular grid required");
    }
    return columns;
  }

  static int cellCount(int[][] grid) {
    Objects.requireNonNull(grid, "grid");
    long count = 0;
    for (int[] row : grid) count += Objects.requireNonNull(row, "row").length;
    if (count > Integer.MAX_VALUE) throw new IllegalArgumentException("flat output is too large");
    return (int) count;
  }
}
