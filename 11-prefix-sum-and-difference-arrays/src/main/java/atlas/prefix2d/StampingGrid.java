package atlas.prefix2d;

/** Standalone solution: two passes of inclusion-exclusion, one for clear stamp positions and one for coverage. */
public final class StampingGrid {
    public boolean possibleToStamp(int[][] grid, int stampHeight, int stampWidth) {
        int rows = grid.length, cols = grid[0].length;
        long[][] p = new long[rows + 1][cols + 1];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                p[r + 1][c + 1] = grid[r][c] + p[r][c + 1] + p[r + 1][c] - p[r][c];
            }
        }
        if (stampHeight > rows || stampWidth > cols) return p[rows][cols] == rows * (long) cols;
        int[][] can = new int[rows][cols];
        for (int r = 0; r + stampHeight <= rows; r++) {
            for (int c = 0; c + stampWidth <= cols; c++) {
                long sum = p[r + stampHeight][c + stampWidth] - p[r][c + stampWidth]
                        - p[r + stampHeight][c] + p[r][c];
                if (sum == 0) can[r][c] = 1;
            }
        }
        long[][] q = new long[rows + 1][cols + 1];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                q[r + 1][c + 1] = can[r][c] + q[r][c + 1] + q[r + 1][c] - q[r][c];
            }
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) continue;
                int r1 = Math.max(0, r - stampHeight + 1), r2 = Math.min(r, rows - stampHeight);
                int c1 = Math.max(0, c - stampWidth + 1), c2 = Math.min(c, cols - stampWidth);
                long cover = q[r2 + 1][c2 + 1] - q[r1][c2 + 1] - q[r2 + 1][c1] + q[r1][c1];
                if (cover == 0) return false;
            }
        }
        return true;
    }
}
