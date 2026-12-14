package atlas.atmaxrect;

/** The references: plain loops that share no code with any of the compiled routes. */
public final class MaxRectOracle {
    private MaxRectOracle() {
    }

    /** Every rectangle, checked cell by cell. */
    public static long largest(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        long best = 0;
        for (int top = 0; top < rows; top++) {
            for (int bottom = top; bottom < rows; bottom++) {
                for (int left = 0; left < cols; left++) {
                    for (int right = left; right < cols; right++) {
                        boolean all = true;
                        for (int r = top; r <= bottom && all; r++) {
                            for (int c = left; c <= right; c++) {
                                if (matrix[r][c] == 0) {
                                    all = false;
                                    break;
                                }
                            }
                        }
                        if (all) {
                            best = Math.max(best, (long) (bottom - top + 1) * (right - left + 1));
                        }
                    }
                }
            }
        }
        return best;
    }

    /** Every square of every size, border cells only. */
    public static int largestBorderedSquare(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        for (int side = Math.min(rows, cols); side > 0; side--) {
            for (int r = 0; r + side <= rows; r++) {
                for (int c = 0; c + side <= cols; c++) {
                    boolean border = true;
                    for (int i = 0; i < side && border; i++) {
                        if (grid[r][c + i] == 0 || grid[r + side - 1][c + i] == 0
                                || grid[r + i][c] == 0 || grid[r + i][c + side - 1] == 0) {
                            border = false;
                        }
                    }
                    if (border) {
                        return side * side;
                    }
                }
            }
        }
        return 0;
    }

    /** Every square of every size, every row, column and both diagonals summed plainly. */
    public static int largestMagicSquare(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        for (int side = Math.min(rows, cols); side > 0; side--) {
            for (int r = 0; r + side <= rows; r++) {
                for (int c = 0; c + side <= cols; c++) {
                    int target = 0;
                    for (int i = 0; i < side; i++) {
                        target += grid[r][c + i];
                    }
                    boolean magic = true;
                    for (int i = 0; i < side && magic; i++) {
                        int rowSum = 0;
                        int colSum = 0;
                        for (int j = 0; j < side; j++) {
                            rowSum += grid[r + i][c + j];
                            colSum += grid[r + j][c + i];
                        }
                        if (rowSum != target || colSum != target) {
                            magic = false;
                        }
                    }
                    int down = 0;
                    int up = 0;
                    for (int i = 0; i < side; i++) {
                        down += grid[r + i][c + i];
                        up += grid[r + i][c + side - 1 - i];
                    }
                    if (magic && down == target && up == target) {
                        return side;
                    }
                }
            }
        }
        return 0;
    }
}
