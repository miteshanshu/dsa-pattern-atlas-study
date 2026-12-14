package atlas.graphs;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The shortest path over a grid: a breadth-first walk whose level is the number of steps taken, so
 * the level a cell is reached at is its distance from the start.
 *
 * <p>A grid is a graph whose vertices are cells, and the neighbours are the cells that share a side
 * or a corner with it. Nothing has to be built: the neighbours are computed from a row and a
 * column, and the walk's visited mark is the grid itself.
 */
public final class GridBfs {
    private static final int[][] STEPS = {
        {-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};

    private GridBfs() {
    }

    /**
     * The number of cells on the shortest clear path from the top left corner to the bottom right,
     * or -1 when there is none.
     *
     * <p>Zero is open and one is blocked, and a step may go to any of the eight neighbours. The
     * answer counts the cells rather than the steps, so a single open cell answers one, and a start
     * that is blocked answers -1 before the walk begins.
     */
    public static int shortestPath(int[][] grid) {
        require(grid);
        int rows = grid.length;
        int columns = grid[0].length;
        if (grid[0][0] != 0 || grid[rows - 1][columns - 1] != 0) {
            return -1;
        }
        boolean[][] seen = new boolean[rows][columns];
        Deque<int[]> queue = new ArrayDeque<>();
        seen[0][0] = true;
        queue.addLast(new int[] {0, 0});
        int cells = 1;
        while (!queue.isEmpty()) {
            int ring = queue.size();
            for (int at = 0; at < ring; at++) {
                int[] cell = queue.pollFirst();
                if (cell[0] == rows - 1 && cell[1] == columns - 1) {
                    return cells;
                }
                for (int[] step : STEPS) {
                    int nextRow = cell[0] + step[0];
                    int nextColumn = cell[1] + step[1];
                    if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns) {
                        continue;
                    }
                    if (seen[nextRow][nextColumn] || grid[nextRow][nextColumn] != 0) {
                        continue;
                    }
                    seen[nextRow][nextColumn] = true;
                    queue.addLast(new int[] {nextRow, nextColumn});
                }
            }
            cells++;
        }
        return -1;
    }

    /**
     * The number of steps from the top left corner to every cell, or -1 for a cell the walk never
     * reaches.
     *
     * <p>This is the same walk with its levels kept instead of counted once, which is what a caller
     * needs when the question is about more than the destination.
     */
    public static int[][] distances(int[][] grid) {
        require(grid);
        int rows = grid.length;
        int columns = grid[0].length;
        int[][] distance = new int[rows][columns];
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                distance[row][column] = -1;
            }
        }
        if (grid[0][0] != 0) {
            return distance;
        }
        Deque<int[]> queue = new ArrayDeque<>();
        distance[0][0] = 0;
        queue.addLast(new int[] {0, 0});
        while (!queue.isEmpty()) {
            int[] cell = queue.pollFirst();
            for (int[] step : STEPS) {
                int nextRow = cell[0] + step[0];
                int nextColumn = cell[1] + step[1];
                if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns) {
                    continue;
                }
                if (distance[nextRow][nextColumn] != -1 || grid[nextRow][nextColumn] != 0) {
                    continue;
                }
                distance[nextRow][nextColumn] = distance[cell[0]][cell[1]] + 1;
                queue.addLast(new int[] {nextRow, nextColumn});
            }
        }
        return distance;
    }

    private static void require(int[][] grid) {
        if (grid == null || grid.length == 0) {
            throw new IllegalArgumentException("the grid is required");
        }
        if (grid[0] == null || grid[0].length == 0) {
            throw new IllegalArgumentException("a grid row is required");
        }
        int width = grid[0].length;
        for (int[] row : grid) {
            if (row == null || row.length != width) {
                throw new IllegalArgumentException("the grid is not rectangular");
            }
            for (int value : row) {
                if (value != 0 && value != 1) {
                    throw new IllegalArgumentException("the grid holds a value it cannot hold: " + value);
                }
            }
        }
    }
}
