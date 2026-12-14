package atlas.athistogram;

/**
 * 764. Largest Plus Sign.
 *
 * <p>Each arm of a plus is bounded by the nearest mine in its own direction, so four passes give the run of ones in
 * every direction from every cell, and the order of the plus centred there is the smallest of the four.
 */
public final class Q764 {
    private Q764() {
    }

    public static int orderOfLargestPlusSign(int n, int[][] mines) {
        boolean[][] open = new boolean[n][n];
        for (boolean[] row : open) {
            java.util.Arrays.fill(row, true);
        }
        for (int[] mine : mines) {
            open[mine[0]][mine[1]] = false;
        }
        int[][] arm = new int[n][n];
        for (int r = 0; r < n; r++) {
            int run = 0;
            for (int c = 0; c < n; c++) {
                run = open[r][c] ? run + 1 : 0;
                arm[r][c] = run;
            }
            run = 0;
            for (int c = n - 1; c >= 0; c--) {
                run = open[r][c] ? run + 1 : 0;
                arm[r][c] = Math.min(arm[r][c], run);
            }
        }
        int best = 0;
        for (int c = 0; c < n; c++) {
            int run = 0;
            for (int r = 0; r < n; r++) {
                run = open[r][c] ? run + 1 : 0;
                arm[r][c] = Math.min(arm[r][c], run);
            }
            run = 0;
            for (int r = n - 1; r >= 0; r--) {
                run = open[r][c] ? run + 1 : 0;
                arm[r][c] = Math.min(arm[r][c], run);
                best = Math.max(best, arm[r][c]);
            }
        }
        return best;
    }
}
