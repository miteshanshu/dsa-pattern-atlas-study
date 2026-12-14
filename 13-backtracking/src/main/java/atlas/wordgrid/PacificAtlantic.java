package atlas.wordgrid;

import java.util.ArrayList;
import java.util.List;

/**
 * Pacific Atlantic Water Flow (LeetCode 417): report every cell whose water can reach both oceans,
 * with the Pacific on the top and left edges and the Atlantic on the bottom and right edges. The
 * search runs from each coast inward over cells of at least the height it came from, so the mark is
 * set once and never cleared.
 */
public final class PacificAtlantic {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private PacificAtlantic() { }

    public static List<List<Integer>> pacificAtlantic(int[][] heights) {
        if (heights == null || heights.length == 0 || heights[0].length == 0) {
            throw new IllegalArgumentException("heights must not be empty");
        }
        for (int[] row : heights) {
            if (row == null || row.length != heights[0].length) {
                throw new IllegalArgumentException("every row must be the same length");
            }
        }
        int rows = heights.length;
        int columns = heights[0].length;
        boolean[][] pacific = new boolean[rows][columns];
        boolean[][] atlantic = new boolean[rows][columns];
        for (int row = 0; row < rows; row++) {
            flow(heights, row, 0, pacific);
            flow(heights, row, columns - 1, atlantic);
        }
        for (int column = 0; column < columns; column++) {
            flow(heights, 0, column, pacific);
            flow(heights, rows - 1, column, atlantic);
        }
        List<List<Integer>> out = new ArrayList<>();
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (pacific[row][column] && atlantic[row][column]) {
                    out.add(List.of(row, column));
                }
            }
        }
        return out;
    }

    private static void flow(int[][] heights, int row, int column, boolean[][] seen) {
        if (seen[row][column]) {
            return;
        }
        seen[row][column] = true;
        for (int[] move : STEPS) {
            int nextRow = row + move[0];
            int nextColumn = column + move[1];
            if (nextRow < 0 || nextRow >= heights.length || nextColumn < 0 || nextColumn >= heights[0].length) {
                continue;
            }
            if (heights[nextRow][nextColumn] >= heights[row][column]) {
                flow(heights, nextRow, nextColumn, seen);
            }
        }
    }
}
