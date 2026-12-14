package atlas.peak;

/** 74. Search a 2D Matrix: each row is sorted and each row starts after the last, so the grid is one sorted array. */
public final class Q74 {

    private Q74() {
    }

    /** Whether the target is in the matrix, found by halving the flattened index rather than a column. */
    public static boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            throw new IllegalArgumentException("the matrix must have at least one cell");
        }
        int cols = matrix[0].length;
        for (int[] row : matrix) {
            if (row == null || row.length != cols) {
                throw new IllegalArgumentException("every row must be non-null and the same length");
            }
        }
        int low = 0;
        int high = matrix.length * cols - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int value = matrix[mid / cols][mid % cols];
            if (value == target) {
                return true;
            }
            if (value < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }
}
