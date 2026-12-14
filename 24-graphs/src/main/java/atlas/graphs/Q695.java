package atlas.graphs;

/**
 * 695. Max Area of Island.
 *
 * <p>The grid arrives as rows of ones and zeros, and an island is a set of land cells joined by
 * shared sides, so its area is the size of one flood-filled region. The scan counts the cells of
 * each region as it sinks it, and the answer is the largest of those counts, which is zero when
 * the grid holds no land at all.
 */
public final class Q695 {
    private Q695() {
    }

    public static int maxAreaOfIsland(int[][] grid) {
        require(grid);
        int best = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == 1) {
                    int area = sink(grid, row, column);
                    if (area > best) {
                        best = area;
                    }
                }
            }
        }
        return best;
    }

    private static int sink(int[][] grid, int row, int column) {
        if (row < 0 || row >= grid.length || column < 0 || column >= grid[row].length) {
            return 0;
        }
        if (grid[row][column] != 1) {
            return 0;
        }
        grid[row][column] = 0;
        int area = 1;
        area += sink(grid, row - 1, column);
        area += sink(grid, row + 1, column);
        area += sink(grid, row, column - 1);
        area += sink(grid, row, column + 1);
        return area;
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
            for (int cell : row) {
                if (cell != 0 && cell != 1) {
                    throw new IllegalArgumentException("a cell is neither zero nor one");
                }
            }
        }
    }
}
