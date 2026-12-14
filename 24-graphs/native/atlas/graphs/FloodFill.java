package atlas.graphs;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Flood fill: recolour one region of a grid, and mark what the border can reach.
 *
 * <p>A fill takes a starting cell, notes the colour it has, and spreads to the four sides taking
 * every cell of that colour with it. Each cell is recoloured as it is taken, so it is never taken
 * twice, and the spread stops by itself when it meets a cell of another colour or the edge of the
 * grid.
 *
 * <p>The second operation is the same spread started from every open cell on the border. It
 * answers a different question with the same walk: which cells can reach the outside, and
 * therefore which cells are enclosed.
 */
public final class FloodFill {
    private static final int[][] STEPS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    private FloodFill() {
    }

    /** Recolours the region holding the start cell and answers how many cells changed. */
    public static int fill(char[][] grid, int row, int column, char replacement) {
        require(grid);
        requireInside(grid, row, column);
        char from = grid[row][column];
        if (from == replacement) {
            return 0;
        }
        Deque<int[]> queue = new ArrayDeque<>();
        grid[row][column] = replacement;
        queue.addLast(new int[] {row, column});
        int changed = 0;
        while (!queue.isEmpty()) {
            int[] cell = queue.pollFirst();
            changed++;
            for (int[] step : STEPS) {
                int nextRow = cell[0] + step[0];
                int nextColumn = cell[1] + step[1];
                if (!inside(grid, nextRow, nextColumn)) {
                    continue;
                }
                if (grid[nextRow][nextColumn] != from) {
                    continue;
                }
                grid[nextRow][nextColumn] = replacement;
                queue.addLast(new int[] {nextRow, nextColumn});
            }
        }
        return changed;
    }

    /** The same fill by a recursion, which answers the number of cells it recoloured. */
    public static int fillRecursive(char[][] grid, int row, int column, char replacement) {
        require(grid);
        requireInside(grid, row, column);
        char from = grid[row][column];
        if (from == replacement) {
            return 0;
        }
        return paint(grid, row, column, from, replacement);
    }

    /** Marks every open cell the border can reach and answers how many were marked. */
    public static int markReachableFromBorder(char[][] grid, char open, char mark) {
        require(grid);
        Deque<int[]> queue = new ArrayDeque<>();
        int marked = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (!onBorder(grid, row, column)) {
                    continue;
                }
                if (grid[row][column] != open) {
                    continue;
                }
                grid[row][column] = mark;
                queue.addLast(new int[] {row, column});
                marked++;
            }
        }
        while (!queue.isEmpty()) {
            int[] cell = queue.pollFirst();
            for (int[] step : STEPS) {
                int nextRow = cell[0] + step[0];
                int nextColumn = cell[1] + step[1];
                if (!inside(grid, nextRow, nextColumn)) {
                    continue;
                }
                if (grid[nextRow][nextColumn] != open) {
                    continue;
                }
                grid[nextRow][nextColumn] = mark;
                queue.addLast(new int[] {nextRow, nextColumn});
                marked++;
            }
        }
        return marked;
    }

    /** The same border walk over a grid of numbers, answering how many open cells it marked. */
    public static int markReachableFromBorder(int[][] grid, int open, int mark) {
        requireInt(grid);
        Deque<int[]> queue = new ArrayDeque<>();
        int marked = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (!onBorder(grid.length, grid[row].length, row, column)) {
                    continue;
                }
                if (grid[row][column] != open) {
                    continue;
                }
                grid[row][column] = mark;
                queue.addLast(new int[] {row, column});
                marked++;
            }
        }
        while (!queue.isEmpty()) {
            int[] cell = queue.pollFirst();
            for (int[] step : STEPS) {
                int nextRow = cell[0] + step[0];
                int nextColumn = cell[1] + step[1];
                if (nextRow < 0 || nextRow >= grid.length) {
                    continue;
                }
                if (nextColumn < 0 || nextColumn >= grid[nextRow].length) {
                    continue;
                }
                if (grid[nextRow][nextColumn] != open) {
                    continue;
                }
                grid[nextRow][nextColumn] = mark;
                queue.addLast(new int[] {nextRow, nextColumn});
                marked++;
            }
        }
        return marked;
    }

    private static int paint(char[][] grid, int row, int column, char from, char to) {
        if (!inside(grid, row, column) || grid[row][column] != from) {
            return 0;
        }
        grid[row][column] = to;
        int changed = 1;
        for (int[] step : STEPS) {
            changed += paint(grid, row + step[0], column + step[1], from, to);
        }
        return changed;
    }

    private static boolean onBorder(char[][] grid, int row, int column) {
        return onBorder(grid.length, grid[row].length, row, column);
    }

    private static boolean onBorder(int rows, int columns, int row, int column) {
        return row == 0 || column == 0 || row == rows - 1 || column == columns - 1;
    }

    private static boolean inside(char[][] grid, int row, int column) {
        return row >= 0 && row < grid.length && column >= 0 && column < grid[row].length;
    }

    private static void requireInside(char[][] grid, int row, int column) {
        if (!inside(grid, row, column)) {
            throw new IllegalArgumentException("the start cell is outside the grid");
        }
    }

    private static void require(char[][] grid) {
        if (grid == null || grid.length == 0) {
            throw new IllegalArgumentException("the grid is required");
        }
        if (grid[0] == null || grid[0].length == 0) {
            throw new IllegalArgumentException("a grid row is required");
        }
        int width = grid[0].length;
        for (char[] row : grid) {
            if (row == null || row.length != width) {
                throw new IllegalArgumentException("the grid is not rectangular");
            }
        }
    }

    private static void requireInt(int[][] grid) {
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
        }
    }
}
