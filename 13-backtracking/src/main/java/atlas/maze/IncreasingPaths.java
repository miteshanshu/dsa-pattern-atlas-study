package atlas.maze;

/**
 * Number of Increasing Paths in a Grid (LeetCode 2328): every path that moves to a strictly larger
 * neighbour, counted with a depth first walk that keeps the answer per cell instead of walking the
 * same cell again.
 */
public final class IncreasingPaths {
    private static final int MODULO = 1_000_000_007;
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private IncreasingPaths() { }

    public static int countPaths(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0] == null) {
            throw new IllegalArgumentException("a grid is needed");
        }
        int rows = grid.length;
        int columns = grid[0].length;
        long[][] kept = new long[rows][columns];
        long total = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                total = (total + count(grid, row, column, kept)) % MODULO;
            }
        }
        return (int) total;
    }

    private static long count(int[][] grid, int row, int column, long[][] kept) {
        if (kept[row][column] != 0) {
            return kept[row][column];
        }
        long total = 1;
        for (int[] step : STEPS) {
            int nextRow = row + step[0];
            int nextColumn = column + step[1];
            if (nextRow < 0 || nextRow >= grid.length || nextColumn < 0 || nextColumn >= grid[0].length) {
                continue;
            }
            if (grid[nextRow][nextColumn] > grid[row][column]) {
                total = (total + count(grid, nextRow, nextColumn, kept)) % MODULO;
            }
        }
        kept[row][column] = total;
        return total;
    }
}
