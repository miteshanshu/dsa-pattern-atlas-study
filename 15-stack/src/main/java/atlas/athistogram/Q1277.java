package atlas.athistogram;

/**
 * 1277. Count Square Submatrices with All Ones.
 *
 * <p>Every cell is the bottom right corner of as many squares as the smallest of its three neighbours allows, plus one
 * for itself, so one pass over the grid counts every square without checking any of them cell by cell.
 */
public final class Q1277 {
    private Q1277() {
    }

    public static int countSquares(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] side = new int[rows + 1][cols + 1];
        int total = 0;
        for (int r = 1; r <= rows; r++) {
            for (int c = 1; c <= cols; c++) {
                if (matrix[r - 1][c - 1] == 1) {
                    side[r][c] = 1 + Math.min(side[r - 1][c], Math.min(side[r][c - 1], side[r - 1][c - 1]));
                    total += side[r][c];
                }
            }
        }
        return total;
    }
}
