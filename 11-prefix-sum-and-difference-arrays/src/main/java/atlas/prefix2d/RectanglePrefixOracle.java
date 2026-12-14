package atlas.prefix2d;

/** Direct walks that check the row: every rectangle summed cell by cell, every stamp position tried by hand. */
public final class RectanglePrefixOracle {
    private RectanglePrefixOracle() { }

    /** The sum of the half-open rectangle [r1, r2) x [c1, c2), by walking its cells. */
    public static long sum(int[][] grid, int r1, int c1, int r2, int c2) {
        long total = 0;
        for (int r = r1; r < r2; r++) {
            for (int c = c1; c < c2; c++) total += grid[r][c];
        }
        return total;
    }

    /** Problem 3070 by summing every origin-anchored submatrix cell by cell. */
    public static int countOriginAtMost(int[][] grid, long k) {
        int count = 0;
        for (int r = 1; r <= grid.length; r++) {
            for (int c = 1; c <= grid[0].length; c++) {
                if (sum(grid, 0, 0, r, c) <= k) count++;
            }
        }
        return count;
    }

    /** Problem 1292 by summing every square cell by cell, largest side first. */
    public static int maxSquareSide(int[][] mat, int threshold) {
        for (int side = Math.min(mat.length, mat[0].length); side >= 1; side--) {
            for (int r = 0; r + side <= mat.length; r++) {
                for (int c = 0; c + side <= mat[0].length; c++) {
                    if (sum(mat, r, c, r + side, c + side) <= threshold) return side;
                }
            }
        }
        return 0;
    }

    /** Problem 2132 by placing a stamp on every clear position, marking the covered cells directly. */
    public static boolean canStamp(int[][] grid, int h, int w) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] covered = new boolean[rows][cols];
        for (int r = 0; r + h <= rows; r++) {
            for (int c = 0; c + w <= cols; c++) {
                if (sum(grid, r, c, r + h, c + w) == 0) {
                    for (int i = r; i < r + h; i++) {
                        for (int j = c; j < c + w; j++) covered[i][j] = true;
                    }
                }
            }
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 0 && !covered[r][c]) return false;
            }
        }
        return true;
    }
}
