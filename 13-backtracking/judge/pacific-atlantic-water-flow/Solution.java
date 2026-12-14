import java.util.ArrayList;
import java.util.List;

class Solution {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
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

    private void flow(int[][] heights, int row, int column, boolean[][] seen) {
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
