package atlas.atzerone;

/** 1368. Minimum Cost to Make at Least One Valid Path in a Grid. */
public final class Q1368 {

    private static final int UNKNOWN = Integer.MAX_VALUE;

    private Q1368() {
    }

    /** The fewest signs to change so that a path follows the arrows from the top left to the bottom right. */
    public static int minCost(int[][] grid) {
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
            for (int sign : row) {
                if (sign < 1 || sign > 4) {
                    throw new IllegalArgumentException("a sign points one of four ways");
                }
            }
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
            for (int sign = 1; sign <= 4; sign++) {
                int nextRow = row + (sign == 3 ? 1 : sign == 4 ? -1 : 0);
                int nextCol = col + (sign == 1 ? 1 : sign == 2 ? -1 : 0);
                if (nextRow < 0 || nextRow >= rows || nextCol < 0 || nextCol >= cols) {
                    continue;
                }
                int next = nextRow * cols + nextCol;
                if (settled[next]) {
                    continue;
                }
                int cost = grid[row][col] == sign ? 0 : 1;
                int candidate = distance[cell] + cost;
                if (candidate >= distance[next]) {
                    continue;
                }
                distance[next] = candidate;
                if (cost == 0) {
                    frontier.pushFront(next);
                } else {
                    frontier.pushBack(next);
                }
            }
        }
        return distance[rows * cols - 1];
    }
}
