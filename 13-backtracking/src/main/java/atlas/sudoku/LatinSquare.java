package atlas.sudoku;

/**
 * Check if Every Row and Column Contains All Numbers (LeetCode 2133): the grid is valid when every
 * row and every column holds the numbers one to n once.
 */
public final class LatinSquare {
    private LatinSquare() { }

    public static boolean checkValid(int[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("a matrix is needed");
        }
        int n = matrix.length;
        for (int row = 0; row < n; row++) {
            if (matrix[row] == null || matrix[row].length != n) {
                throw new IllegalArgumentException("the matrix must be square");
            }
        }
        for (int row = 0; row < n; row++) {
            boolean[] seen = new boolean[n + 1];
            for (int column = 0; column < n; column++) {
                int value = matrix[row][column];
                if (value < 1 || value > n || seen[value]) {
                    return false;
                }
                seen[value] = true;
            }
        }
        for (int column = 0; column < n; column++) {
            boolean[] seen = new boolean[n + 1];
            for (int row = 0; row < n; row++) {
                int value = matrix[row][column];
                if (value < 1 || value > n || seen[value]) {
                    return false;
                }
                seen[value] = true;
            }
        }
        return true;
    }
}
