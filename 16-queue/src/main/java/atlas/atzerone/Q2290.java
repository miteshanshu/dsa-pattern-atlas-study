package atlas.atzerone;

/** 2290. Minimum Obstacle Removal to Reach Corner. */
public final class Q2290 {

    private static final int UNKNOWN = Integer.MAX_VALUE;

    private Q2290() {
    }

    /** How many obstacles have to be removed to walk from the top left corner to the bottom right one. */
    public static int minimumObstacles(int[][] grid) {
        if (grid == null || grid.length == 0) {
            throw new IllegalArgumentException("a grid has at least one row");
        }
        int rows = grid.length;
        int cols = grid[0] == null ? 0 : grid[0].length;
        if (cols == 0) {
            throw new IllegalArgumentException("a row has at least one cell");
        }
        for (int[] row : grid) {
            if (row == null || row.length != cols) {
                throw new IllegalArgumentException("every row has the same length");
            }
            for (int cell : row) {
                if (cell != 0 && cell != 1) {
                    throw new IllegalArgumentException("a cell is empty or an obstacle");
                }
            }
        }
        if (grid[0][0] != 0 || grid[rows - 1][cols - 1] != 0) {
            throw new IllegalArgumentException("both corners are empty cells");
        }
        int[] distance = new int[rows * cols];
        java.util.Arrays.fill(distance, UNKNOWN);
        boolean[] settled = new boolean[rows * cols];
        ZeroOneDeque frontier = new ZeroOneDeque();
        distance[0] = 0;
        frontier.pushFront(0);
        while (!frontier.isEmpty()) {
            int cell = frontier.popFront();
            if (settled[cell]) {
                continue;
            }
            settled[cell] = true;
            int row = cell / cols;
            int col = cell % cols;
            if (row > 0) {
                relax(distance, settled, frontier, grid, cell, cell - cols, row - 1, col, cols);
            }
            if (row + 1 < rows) {
                relax(distance, settled, frontier, grid, cell, cell + cols, row + 1, col, cols);
            }
            if (col > 0) {
                relax(distance, settled, frontier, grid, cell, cell - 1, row, col - 1, cols);
            }
            if (col + 1 < cols) {
                relax(distance, settled, frontier, grid, cell, cell + 1, row, col + 1, cols);
            }
        }
        return distance[rows * cols - 1];
    }

    private static void relax(int[] distance, boolean[] settled, ZeroOneDeque frontier, int[][] grid,
            int cell, int next, int nextRow, int nextCol, int cols) {
        if (settled[next]) {
            return;
        }
        int cost = grid[nextRow][nextCol];
        int candidate = distance[cell] + cost;
        if (candidate >= distance[next]) {
            return;
        }
        distance[next] = candidate;
        if (cost == 0) {
            frontier.pushFront(next);
        } else {
            frontier.pushBack(next);
        }
    }
}
