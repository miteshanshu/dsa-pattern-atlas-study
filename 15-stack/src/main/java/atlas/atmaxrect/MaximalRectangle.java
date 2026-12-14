package atlas.atmaxrect;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The largest rectangle of ones in a matrix, two ways: the scan that checks every pair of rows cell by cell, and one
 * histogram pass per row over the run of ones above each column.
 */
public final class MaximalRectangle {
    private MaximalRectangle() {
    }

    /**
     * The histogram pass: bars increase from the bottom to the top, a shorter bar closes every taller one, and the gap
     * to the bar below gives the width. A zero bar at the end closes whatever is left.
     */
    public static MaxRectResult histogram(int[] heights) {
        int n = heights.length;
        Deque<Integer> open = new ArrayDeque<>();
        long largest = 0;
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i <= n; i++) {
            int height = i == n ? 0 : heights[i];
            reads++;
            while (!open.isEmpty() && heights[open.peek()] >= height) {
                int bar = open.pop();
                pops++;
                int left = open.isEmpty() ? 0 : open.peek() + 1;
                largest = Math.max(largest, (long) heights[bar] * (i - left));
            }
            if (i < n) {
                open.push(i);
                pushes++;
            }
        }
        return new MaxRectResult(largest, reads, pushes, pops, 1);
    }

    /** The matrix pass: the run of ones above each column is the bar, a zero cell resets it, and every row is a histogram. */
    public static MaxRectResult stack(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        long largest = 0;
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                heights[c] = matrix[r][c] == 0 ? 0 : heights[c] + 1;
            }
            MaxRectResult row = histogram(heights);
            largest = Math.max(largest, row.largest());
            reads += row.reads();
            pushes += row.pushes();
            pops += row.pops();
        }
        return new MaxRectResult(largest, reads, pushes, pops, rows);
    }

    /** The direct scan: every pair of rows, every column checked through the rows between them, the widest run wins. */
    public static MaxRectResult brute(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        long largest = 0;
        int reads = 0;
        for (int top = 0; top < rows; top++) {
            for (int bottom = top; bottom < rows; bottom++) {
                int run = 0;
                for (int c = 0; c < cols; c++) {
                    boolean full = true;
                    for (int r = top; r <= bottom; r++) {
                        reads++;
                        if (matrix[r][c] == 0) {
                            full = false;
                            break;
                        }
                    }
                    run = full ? run + 1 : 0;
                    largest = Math.max(largest, (long) run * (bottom - top + 1));
                }
            }
        }
        return new MaxRectResult(largest, reads, 0, 0, rows);
    }
}
