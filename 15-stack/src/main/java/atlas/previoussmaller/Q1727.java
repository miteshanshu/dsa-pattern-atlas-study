package atlas.previoussmaller;

import java.util.Arrays;

/**
 * Problem 1727, Largest Submatrix With Rearrangements.
 * Each row adds to the height of every column that is still one, and the columns may be reordered freely, so the best
 * band ending at this row is found by sorting the heights from the largest down: the first k columns give a band of
 * height heights[k] and width k plus one. The previous smaller spans are not needed here because the order is free.
 */
public final class Q1727 {
    private Q1727() {
    }

    public static int largestSubmatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int best = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                heights[j] = matrix[i][j] == 1 ? heights[j] + 1 : 0;
            }
            int[] sorted = Arrays.copyOf(heights, cols);
            Arrays.sort(sorted);
            for (int k = 0; k < cols; k++) {
                best = Math.max(best, sorted[cols - 1 - k] * (k + 1));
            }
        }
        return best;
    }
}
