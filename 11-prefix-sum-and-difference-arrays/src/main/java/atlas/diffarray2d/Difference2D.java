package atlas.diffarray2d;

import java.util.Arrays;
import java.util.Objects;

/** 2D difference array: every rectangle update lands in four cells, and one 2D prefix sum rebuilds the whole grid. */
public final class Difference2D {
    private Difference2D() { }

    /** The grid after applying each inclusive update [r1, c1, r2, c2, delta] to a zero grid of rows x cols. */
    public static long[][] applyUpdates(int rows, int cols, int[][] updates) {
        Objects.requireNonNull(updates, "updates");
        if (rows < 0 || cols < 0) throw new IllegalArgumentException("negative dimension");
        long[][] diff = new long[rows + 1][cols + 1];
        for (int[] u : updates) {
            Objects.requireNonNull(u, "update");
            if (u.length != 5) throw new IllegalArgumentException("update must be [r1, c1, r2, c2, delta]");
            int r1 = u[0], c1 = u[1], r2 = u[2], c2 = u[3];
            if (r1 < 0 || c1 < 0 || r2 < r1 || c2 < c1 || r2 >= rows || c2 >= cols) {
                throw new IllegalArgumentException("update outside the grid");
            }
            diff[r1][c1] += u[4];
            diff[r1][c2 + 1] -= u[4];
            diff[r2 + 1][c1] -= u[4];
            diff[r2 + 1][c2 + 1] += u[4];
        }
        long[][] grid = new long[rows][cols];
        for (int r = 0; r < rows; r++) {
            long run = 0;
            for (int c = 0; c < cols; c++) {
                run += diff[r][c];
                grid[r][c] = run + (r > 0 ? grid[r - 1][c] : 0);
            }
        }
        return grid;
    }

    /** The number of inclusive rectangles that cover each cell of a rows x cols grid. */
    public static long[][] coverage(int rows, int cols, int[][] rects) {
        Objects.requireNonNull(rects, "rects");
        int[][] updates = new int[rects.length][5];
        for (int i = 0; i < rects.length; i++) {
            int[] rect = Objects.requireNonNull(rects[i], "rect");
            if (rect.length != 4) throw new IllegalArgumentException("rect must be [r1, c1, r2, c2]");
            updates[i][0] = rect[0];
            updates[i][1] = rect[1];
            updates[i][2] = rect[2];
            updates[i][3] = rect[3];
            updates[i][4] = 1;
        }
        return applyUpdates(rows, cols, updates);
    }

    /** Problem 2536: the n x n matrix after each query adds 1 to its inclusive submatrix. */
    public static int[][] rangeAddQueries(int n, int[][] queries) {
        long[][] grid = coverage(n, n, queries);
        int[][] result = new int[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) result[r][c] = (int) grid[r][c];
        }
        return result;
    }

    /** Problem 598: the count of maximum integers after each op increments the origin-anchored rectangle [0, a) x [0, b). */
    public static long maxCount(int m, int n, int[][] ops) {
        if (m < 1 || n < 1) throw new IllegalArgumentException("non-positive dimension");
        Objects.requireNonNull(ops, "ops");
        long a = m, b = n;
        for (int[] op : ops) {
            Objects.requireNonNull(op, "op");
            if (op.length != 2) throw new IllegalArgumentException("op must be [a, b]");
            if (op[0] < 1 || op[0] > m || op[1] < 1 || op[1] > n) throw new IllegalArgumentException("op outside the grid");
            a = Math.min(a, op[0]);
            b = Math.min(b, op[1]);
        }
        return a * b;
    }
}
