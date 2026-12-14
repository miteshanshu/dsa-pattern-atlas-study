package atlas.previoussmaller;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 1504, Count Submatrices With All Ones.
 * Each row adds to the height of every column that is still one, and the number of all ones submatrices whose bottom
 * edge is this row is the sum of the smallest height over every subarray. Two previous smaller passes give each column
 * the span in which it is that smallest height, so each column is charged once.
 */
public final class Q1504 {
    private Q1504() {
    }

    public static int numSubmat(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[] heights = new int[cols];
        int total = 0;
        Deque<Integer> waiting = new ArrayDeque<>();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                heights[j] = mat[i][j] == 1 ? heights[j] + 1 : 0;
            }
            int[] left = new int[cols];
            int[] right = new int[cols];
            waiting.clear();
            for (int j = 0; j < cols; j++) {
                while (!waiting.isEmpty() && heights[waiting.peek()] >= heights[j]) {
                    waiting.pop();
                }
                left[j] = waiting.isEmpty() ? -1 : waiting.peek();
                waiting.push(j);
            }
            waiting.clear();
            for (int j = cols - 1; j >= 0; j--) {
                while (!waiting.isEmpty() && heights[waiting.peek()] > heights[j]) {
                    waiting.pop();
                }
                right[j] = waiting.isEmpty() ? cols : waiting.peek();
                waiting.push(j);
            }
            for (int j = 0; j < cols; j++) {
                total += heights[j] * (j - left[j]) * (right[j] - j);
            }
        }
        return total;
    }
}
