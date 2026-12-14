package atlas.prefix2d;

/** Standalone solution: the number of origin-anchored submatrices whose sum is at most k. */
public final class OriginSubmatrixCount {
    public int countSubmatrices(int[][] grid, int k) {
        int rows = grid.length, cols = grid[0].length;
        long[][] p = new long[rows + 1][cols + 1];
        int count = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                p[r + 1][c + 1] = grid[r][c] + p[r][c + 1] + p[r + 1][c] - p[r][c];
                if (p[r + 1][c + 1] <= k) count++;
            }
        }
        return count;
    }
}
