/** Template: build the 2D prefix table of a grid, then answer any rectangle sum in O(1). */
public final class RectanglePrefixTemplate {
    private final long[][] p;

    public RectanglePrefixTemplate(int[][] grid) {
        int rows = grid.length, cols = rows == 0 ? 0 : grid[0].length;
        p = new long[rows + 1][cols + 1];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                p[r + 1][c + 1] = grid[r][c] + p[r][c + 1] + p[r + 1][c] - p[r][c];
            }
        }
    }

    /** The sum of the half-open rectangle [r1, r2) x [c1, c2). An empty rectangle returns zero. */
    public long sum(int r1, int c1, int r2, int c2) {
        return p[r2][c2] - p[r1][c2] - p[r2][c1] + p[r1][c1];
    }
}
