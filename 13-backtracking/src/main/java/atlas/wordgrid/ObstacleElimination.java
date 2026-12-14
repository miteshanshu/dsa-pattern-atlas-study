package atlas.wordgrid;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Shortest Path in a Grid with Obstacles Elimination (LeetCode 1293): the fewest steps from the top
 * left cell to the bottom right cell when at most k walls may be walked through. The search carries
 * the walls left in the state, and a cell is kept with the most walls still available that reached it.
 */
public final class ObstacleElimination {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private ObstacleElimination() { }

    public static int shortestPath(int[][] grid, int k) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            throw new IllegalArgumentException("grid must not be empty");
        }
        if (k < 0) {
            throw new IllegalArgumentException("k must not be negative");
        }
        int rows = grid.length;
        int columns = grid[0].length;
        int[][] best = new int[rows][columns];
        for (int[] row : best) {
            java.util.Arrays.fill(row, -1);
        }
        Deque<int[]> open = new ArrayDeque<>();
        open.add(new int[] {0, 0, k, 0});
        best[0][0] = k;
        while (!open.isEmpty()) {
            int[] state = open.poll();
            int row = state[0];
            int column = state[1];
            int left = state[2];
            int steps = state[3];
            if (row == rows - 1 && column == columns - 1) {
                return steps;
            }
            for (int[] move : STEPS) {
                int nextRow = row + move[0];
                int nextColumn = column + move[1];
                if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns) {
                    continue;
                }
                int remaining = left - grid[nextRow][nextColumn];
                if (remaining < 0 || remaining <= best[nextRow][nextColumn]) {
                    continue;
                }
                best[nextRow][nextColumn] = remaining;
                open.add(new int[] {nextRow, nextColumn, remaining, steps + 1});
            }
        }
        return -1;
    }
}
