package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Grid flood fill: a scan over the cells and one spread per unmarked region.
 *
 * <p>A grid is a graph whose vertices are the cells and whose edges join the cells that share a
 * side, so the component loop of the earlier rows applies unchanged: read the cells in row order,
 * and every land cell that is still unmarked starts a new region and is spread. The mark is the
 * cell itself, turned to water, so no second array is needed and a region cannot be entered
 * twice.
 *
 * <p>The spread comes in two shapes: a queue, which reaches a region one ring at a time, and a
 * recursion, which goes as deep as it can. Both read each cell of a region once, so the cost is
 * the number of cells, and the space is the frontier, which is one ring for the queue and the
 * depth for the recursion.
 */
public final class GridFloodFill {
    private static final char LAND = '1';
    private static final char WATER = '0';
    private static final int[][] STEPS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    private GridFloodFill() {
    }

    /** The number of four-connected land regions, leaving the caller's grid untouched. */
    public static int count(char[][] grid) {
        return countInPlace(copy(grid));
    }

    /** The number of regions, turning every land cell it reads to water. */
    public static int countInPlace(char[][] grid) {
        require(grid);
        int regions = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == LAND) {
                    spread(grid, row, column);
                    regions++;
                }
            }
        }
        return regions;
    }

    /** The size of each region, in the order the scan finds them. */
    public static List<Integer> sizes(char[][] grid) {
        char[][] copy = copy(grid);
        List<Integer> out = new ArrayList<>();
        for (int row = 0; row < copy.length; row++) {
            for (int column = 0; column < copy[row].length; column++) {
                if (copy[row][column] == LAND) {
                    out.add(spread(copy, row, column));
                }
            }
        }
        return out;
    }

    /** The size of the largest region, which is zero when there is no land. */
    public static int largest(char[][] grid) {
        int best = 0;
        for (int size : sizes(grid)) {
            if (size > best) {
                best = size;
            }
        }
        return best;
    }

    /** The same count by a recursion rather than a queue, leaving the caller's grid untouched. */
    public static int countRecursive(char[][] grid) {
        char[][] copy = copy(grid);
        int regions = 0;
        for (int row = 0; row < copy.length; row++) {
            for (int column = 0; column < copy[row].length; column++) {
                if (copy[row][column] == LAND) {
                    sink(copy, row, column);
                    regions++;
                }
            }
        }
        return regions;
    }

    /** One region by a queue: mark the start, then take the land neighbours of each cell read. */
    private static int spread(char[][] grid, int row, int column) {
        Deque<int[]> queue = new ArrayDeque<>();
        grid[row][column] = WATER;
        queue.addLast(new int[] {row, column});
        int size = 0;
        while (!queue.isEmpty()) {
            int[] cell = queue.pollFirst();
            size++;
            for (int[] step : STEPS) {
                int nextRow = cell[0] + step[0];
                int nextColumn = cell[1] + step[1];
                if (inside(grid, nextRow, nextColumn) && grid[nextRow][nextColumn] == LAND) {
                    grid[nextRow][nextColumn] = WATER;
                    queue.addLast(new int[] {nextRow, nextColumn});
                }
            }
        }
        return size;
    }

    /** One region by a recursion, which answers the number of cells it marked. */
    private static int sink(char[][] grid, int row, int column) {
        if (!inside(grid, row, column) || grid[row][column] != LAND) {
            return 0;
        }
        grid[row][column] = WATER;
        int size = 1;
        for (int[] step : STEPS) {
            size += sink(grid, row + step[0], column + step[1]);
        }
        return size;
    }

    private static boolean inside(char[][] grid, int row, int column) {
        return row >= 0 && row < grid.length && column >= 0 && column < grid[row].length;
    }

    private static char[][] copy(char[][] grid) {
        require(grid);
        char[][] out = new char[grid.length][];
        for (int row = 0; row < grid.length; row++) {
            out[row] = grid[row].clone();
        }
        return out;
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
            for (char cell : row) {
                if (cell != LAND && cell != WATER) {
                    throw new IllegalArgumentException("a cell is neither zero nor one");
                }
            }
        }
    }
}
