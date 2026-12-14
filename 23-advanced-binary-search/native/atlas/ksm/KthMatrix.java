package atlas.ksm;

/** Kth smallest in a row-and-column sorted matrix: search a value, count what sits at or below it. */
public final class KthMatrix {

    private KthMatrix() {
    }

    /** The k-th smallest value of the matrix, counting repeats, from one. */
    public static int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int m = matrix[0].length;
        if (k < 1 || k > n * m) {
            throw new IllegalArgumentException("k is outside the matrix");
        }
        int low = matrix[0][0];
        int high = matrix[n - 1][m - 1];
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (countAtMost(matrix, mid) >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    /** How many values are at or below the candidate, walking up from the bottom left. */
    static int countAtMost(int[][] matrix, int candidate) {
        int n = matrix.length;
        int m = matrix[0].length;
        int row = n - 1;
        int col = 0;
        int count = 0;
        while (row >= 0 && col < m) {
            if (matrix[row][col] <= candidate) {
                count += row + 1;
                col++;
            } else {
                row--;
            }
        }
        return count;
    }
}
