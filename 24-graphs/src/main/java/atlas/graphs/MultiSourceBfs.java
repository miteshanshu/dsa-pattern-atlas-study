package atlas.graphs;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * The multi-source spread: every source is seeded into the queue before the first cell is read, so
 * one walk answers a question about all of them at once.
 *
 * <p>A single-source walk answers what one cell can reach. Seeding the queue with every source
 * answers a different question, the shortest distance from any source, and the level counter is
 * then the answer rather than a detail: a cell is read in the ring that matches its distance.
 */
public final class MultiSourceBfs {
    private static final int[][] STEPS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    private MultiSourceBfs() {
    }

    /**
     * Minutes until no fresh cell is left, or -1 when a fresh cell cannot be reached.
     *
     * <p>Zero is empty, one is fresh and two is rotten. Every rotten cell is seeded before the
     * first ring is read, and each ring is one minute. The grid is written as it is read, which the
     * statement allows.
     */
    public static int minutesToRot(int[][] grid) {
        require(grid, 2);
        int rows = grid.length;
        int columns = grid[0].length;
        Deque<int[]> queue = new ArrayDeque<>();
        int fresh = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == 2) {
                    queue.addLast(new int[] {row, column});
                } else if (grid[row][column] == 1) {
                    fresh++;
                }
            }
        }
        int minutes = 0;
        while (!queue.isEmpty() && fresh > 0) {
            minutes++;
            int ring = queue.size();
            for (int at = 0; at < ring; at++) {
                int[] cell = queue.pollFirst();
                for (int[] step : STEPS) {
                    int nextRow = cell[0] + step[0];
                    int nextColumn = cell[1] + step[1];
                    if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns) {
                        continue;
                    }
                    if (grid[nextRow][nextColumn] != 1) {
                        continue;
                    }
                    grid[nextRow][nextColumn] = 2;
                    fresh--;
                    queue.addLast(new int[] {nextRow, nextColumn});
                }
            }
        }
        return fresh == 0 ? minutes : -1;
    }

    /**
     * The distance of every cell from the nearest zero, or -1 for a cell no zero can reach.
     *
     * <p>Every zero is a source, so the queue starts with all of them and the level a cell is read
     * in is its distance. A one that is never read has no zero beside it by any path, and is left
     * at -1 rather than guessed.
     */
    public static int[][] nearestZeroDistance(int[][] grid) {
        require(grid, 1);
        int rows = grid.length;
        int columns = grid[0].length;
        int[][] distance = new int[rows][columns];
        Deque<int[]> queue = new ArrayDeque<>();
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == 0) {
                    queue.addLast(new int[] {row, column});
                } else {
                    distance[row][column] = -1;
                }
            }
        }
        while (!queue.isEmpty()) {
            int[] cell = queue.pollFirst();
            for (int[] step : STEPS) {
                int nextRow = cell[0] + step[0];
                int nextColumn = cell[1] + step[1];
                if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns) {
                    continue;
                }
                if (distance[nextRow][nextColumn] != -1) {
                    continue;
                }
                distance[nextRow][nextColumn] = distance[cell[0]][cell[1]] + 1;
                queue.addLast(new int[] {nextRow, nextColumn});
            }
        }
        return distance;
    }

    /** The number of cells carrying the source value, which is the seed count of the walk. */
    public static int countSources(int[][] grid, int source) {
        require(grid, 2);
        int count = 0;
        for (int[] row : grid) {
            for (int value : row) {
                if (value == source) {
                    count++;
                }
            }
        }
        return count;
    }

    private static void require(int[][] grid, int highest) {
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
                if (value < 0 || value > highest) {
                    throw new IllegalArgumentException("the grid holds a value it cannot hold: " + value);
                }
            }
        }
    }
}
