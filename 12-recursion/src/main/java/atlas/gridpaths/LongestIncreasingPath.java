package atlas.gridpaths;

/** Standalone solution: a call for a cell returns the length of the longest increasing path that starts there. It is one more than the best result among the neighbours with a larger value, and it is stored, so a cell is worked out once. A path can never return to a cell, because the values only grow, so no seen marks are needed. */
public final class LongestIncreasingPath {
    public int longestIncreasingPath(int[][] matrix) {
        int[][] memo = new int[matrix.length][matrix[0].length];
        int best = 0;
        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[0].length; j++)
                best = Math.max(best, from(matrix, i, j, memo));
        return best;
    }

    private int from(int[][] a, int r, int c, int[][] memo) {
        if (memo[r][c] != 0) return memo[r][c];
        int best = 1;
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        for (int d = 0; d < 4; d++) {
            int x = r + dr[d], y = c + dc[d];
            if (x >= 0 && y >= 0 && x < a.length && y < a[0].length && a[x][y] > a[r][c]) best = Math.max(best, 1 + from(a, x, y, memo));
        }
        memo[r][c] = best;
        return best;
    }
}
