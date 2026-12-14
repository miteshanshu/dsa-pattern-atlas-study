/** Template: batch every inclusive rectangle update into four cells, then rebuild every value with one 2D prefix walk. */
public final class RectangleUpdatesTemplate {
    private RectangleUpdatesTemplate() { }

    /** The rows x cols grid after each update [r1, c1, r2, c2, delta], applied in O(1) per update and O(rows * cols) once. */
    public static long[][] applyUpdates(int rows, int cols, int[][] updates) {
        long[][] diff = new long[rows + 1][cols + 1];
        for (int[] u : updates) {
            diff[u[0]][u[1]] += u[4];
            diff[u[0]][u[3] + 1] -= u[4];
            diff[u[2] + 1][u[1]] -= u[4];
            diff[u[2] + 1][u[3] + 1] += u[4];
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
}
