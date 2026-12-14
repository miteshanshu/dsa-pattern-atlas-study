package atlas.diffarray2d;

/** Direct cell walks that check the row: every update walked cell by cell. */
public final class Difference2DOracle {
    private Difference2DOracle() { }

    /** The grid after each inclusive update [r1, c1, r2, c2, delta], by adding delta to every covered cell. */
    public static long[][] applyUpdates(int rows, int cols, int[][] updates) {
        long[][] grid = new long[rows][cols];
        for (int[] u : updates) {
            for (int r = u[0]; r <= u[2]; r++) {
                for (int c = u[1]; c <= u[3]; c++) grid[r][c] += u[4];
            }
        }
        return grid;
    }

    /** The coverage of each cell, by walking every rectangle. */
    public static long[][] coverage(int rows, int cols, int[][] rects) {
        long[][] grid = new long[rows][cols];
        for (int[] rect : rects) {
            for (int r = rect[0]; r <= rect[2]; r++) {
                for (int c = rect[1]; c <= rect[3]; c++) grid[r][c]++;
            }
        }
        return grid;
    }

    /** Problem 2536 by direct coverage walks. */
    public static int[][] rangeAddQueries(int n, int[][] queries) {
        long[][] grid = coverage(n, n, queries);
        int[][] result = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) result[r][c] = (int) grid[r][c];
        }
        return result;
    }

    /** Problem 598 by building the grid cell by cell, then scanning for the maximum and its count. */
    public static long maxCount(int m, int n, int[][] ops) {
        long[][] grid = new long[m][n];
        for (int[] op : ops) {
            for (int r = 0; r < op[0]; r++) {
                for (int c = 0; c < op[1]; c++) grid[r][c]++;
            }
        }
        long best = 0, count = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] > best) { best = grid[r][c]; count = 1; }
                else if (grid[r][c] == best) count++;
            }
        }
        return count;
    }
}
