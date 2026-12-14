package atlas.diffarray2d;

/** Standalone solution: the matrix after every query, from a 2D difference array rebuilt by one prefix sum. */
public final class IncrementSubmatrices {
    public int[][] rangeAddQueries(int n, int[][] queries) {
        int[][] diff = new int[n + 1][n + 1];
        for (int[] q : queries) {
            diff[q[0]][q[1]]++;
            diff[q[0]][q[3] + 1]--;
            diff[q[2] + 1][q[1]]--;
            diff[q[2] + 1][q[3] + 1]++;
        }
        int[][] mat = new int[n][n];
        for (int r = 0; r < n; r++) {
            int run = 0;
            for (int c = 0; c < n; c++) {
                run += diff[r][c];
                mat[r][c] = run + (r > 0 ? mat[r - 1][c] : 0);
            }
        }
        return mat;
    }
}
