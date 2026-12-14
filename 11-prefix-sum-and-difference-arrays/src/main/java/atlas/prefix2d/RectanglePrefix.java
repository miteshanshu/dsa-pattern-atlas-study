package atlas.prefix2d;

import java.util.Objects;

/** Two-dimensional prefix sums: rectangle sums by inclusion-exclusion and the row's three problems. */
public final class RectanglePrefix {
    private final int rows;
    private final int cols;
    private final long[][] p;

    /** A table over grid. Rejects null and ragged rows instead of assuming every Java 2D array is rectangular. */
    public RectanglePrefix(int[][] grid) {
        Objects.requireNonNull(grid, "grid");
        rows = grid.length;
        cols = rows == 0 ? 0 : Objects.requireNonNull(grid[0], "grid[0]").length;
        p = new long[rows + 1][cols + 1];
        for (int r = 0; r < rows; r++) {
            int[] row = Objects.requireNonNull(grid[r], "grid row");
            if (row.length != cols) throw new IllegalArgumentException("ragged grid");
            for (int c = 0; c < cols; c++) {
                p[r + 1][c + 1] = row[c] + p[r][c + 1] + p[r + 1][c] - p[r][c];
            }
        }
    }

    /** The sum of the half-open rectangle [r1, r2) x [c1, c2). An empty rectangle returns zero. */
    public long sum(int r1, int c1, int r2, int c2) {
        if (r1 < 0 || c1 < 0 || r1 > r2 || c1 > c2 || r2 > rows || c2 > cols) {
            throw new IllegalArgumentException("rectangle outside the grid");
        }
        return p[r2][c2] - p[r1][c2] - p[r2][c1] + p[r1][c1];
    }

    /** Problem 3070: the number of origin-anchored submatrices of grid whose sum is at most k. */
    public static int countOriginAtMost(int[][] grid, long k) {
        RectanglePrefix rp = new RectanglePrefix(grid);
        int count = 0;
        for (int r = 1; r <= rp.rows; r++) {
            for (int c = 1; c <= rp.cols; c++) {
                if (rp.sum(0, 0, r, c) <= k) count++;
            }
        }
        return count;
    }

    /** Problem 1292: the side of the largest square of mat whose sum is at most threshold, or 0. */
    public static int maxSquareSide(int[][] mat, int threshold) {
        RectanglePrefix rp = new RectanglePrefix(mat);
        for (int side = Math.min(rp.rows, rp.cols); side >= 1; side--) {
            for (int r = 0; r + side <= rp.rows; r++) {
                for (int c = 0; c + side <= rp.cols; c++) {
                    if (rp.sum(r, c, r + side, c + side) <= threshold) return side;
                }
            }
        }
        return 0;
    }

    /** Problem 2132: whether stamps of h x w can cover every empty cell without covering an occupied one. */
    public static boolean canStamp(int[][] grid, int h, int w) {
        RectanglePrefix occupied = new RectanglePrefix(grid);
        int rows = occupied.rows;
        int cols = occupied.cols;
        if (h > rows || w > cols) return occupied.sum(0, 0, rows, cols) == rows * (long) cols;
        int[][] can = new int[rows][cols];
        for (int r = 0; r + h <= rows; r++) {
            for (int c = 0; c + w <= cols; c++) {
                if (occupied.sum(r, c, r + h, c + w) == 0) can[r][c] = 1;
            }
        }
        RectanglePrefix starts = new RectanglePrefix(can);
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) continue;
                int r1 = Math.max(0, r - h + 1), r2 = Math.min(r, rows - h);
                int c1 = Math.max(0, c - w + 1), c2 = Math.min(c, cols - w);
                if (starts.sum(r1, c1, r2 + 1, c2 + 1) == 0) return false;
            }
        }
        return true;
    }
}
