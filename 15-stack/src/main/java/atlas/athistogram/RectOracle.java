package atlas.athistogram;

/** The references: plain loops and searches that share no code with any of the compiled routes. */
public final class RectOracle {
    private RectOracle() {
    }

    public static long largest(int[] heights) {
        long largest = 0;
        for (int i = 0; i < heights.length; i++) {
            int width = 0;
            for (int j = 0; j < heights.length; j++) {
                if (heights[j] >= heights[i]) {
                    width++;
                    largest = Math.max(largest, (long) heights[i] * width);
                } else {
                    width = 0;
                }
            }
        }
        return largest;
    }

    /** Every square of every size, checked cell by cell. */
    public static int countSquares(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int total = 0;
        for (int size = 1; size <= Math.min(rows, cols); size++) {
            for (int r = 0; r + size <= rows; r++) {
                for (int c = 0; c + size <= cols; c++) {
                    boolean all = true;
                    for (int i = r; i < r + size && all; i++) {
                        for (int j = c; j < c + size; j++) {
                            if (matrix[i][j] == 0) {
                                all = false;
                                break;
                            }
                        }
                    }
                    if (all) {
                        total++;
                    }
                }
            }
        }
        return total;
    }

    /** Every centre with every arm length, checked cell by cell. */
    public static int orderOfLargestPlusSign(int n, int[][] mines) {
        boolean[][] grid = new boolean[n][n];
        for (boolean[] row : grid) {
            java.util.Arrays.fill(row, true);
        }
        for (int[] mine : mines) {
            grid[mine[0]][mine[1]] = false;
        }
        int best = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (!grid[r][c]) {
                    continue;
                }
                int order = 1;
                while (true) {
                    int arm = order;
                    if (r - arm < 0 || r + arm >= n || c - arm < 0 || c + arm >= n) {
                        break;
                    }
                    if (!grid[r - arm][c] || !grid[r + arm][c] || !grid[r][c - arm] || !grid[r][c + arm]) {
                        break;
                    }
                    order++;
                }
                best = Math.max(best, order);
            }
        }
        return best;
    }
}
