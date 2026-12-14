package atlas.atmaxrect;

/**
 * 1895. Largest Magic Square.
 *
 * <p>Every row sum and every column sum of a square comes from a prefix sum in one subtraction, so the square is
 * checked in time proportional to its side and the largest side is found by trying the biggest first.
 */
public final class Q1895 {
    private Q1895() {
    }

    public static int largestMagicSquare(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] rowSum = new int[rows][cols + 1];
        int[][] colSum = new int[rows + 1][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                rowSum[r][c + 1] = rowSum[r][c] + grid[r][c];
            }
        }
        for (int c = 0; c < cols; c++) {
            for (int r = 0; r < rows; r++) {
                colSum[r + 1][c] = colSum[r][c] + grid[r][c];
            }
        }
        for (int side = Math.min(rows, cols); side > 1; side--) {
            for (int r = 0; r + side <= rows; r++) {
                for (int c = 0; c + side <= cols; c++) {
                    int target = rowSum[r][c + side] - rowSum[r][c];
                    boolean magic = true;
                    for (int i = 0; i < side && magic; i++) {
                        if (rowSum[r + i][c + side] - rowSum[r + i][c] != target) {
                            magic = false;
                        } else if (colSum[r + side][c + i] - colSum[r][c + i] != target) {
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
        return 1;
    }
}
