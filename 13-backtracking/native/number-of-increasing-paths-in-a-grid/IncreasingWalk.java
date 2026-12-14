/** Number of Increasing Paths in a Grid (LeetCode 2328), standalone: a walk that keeps the answer per cell. */
public final class IncreasingWalk {
    private static final int MODULO = 1_000_000_007;
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public static int countPaths(int[][] grid) {
        long[][] kept = new long[grid.length][grid[0].length];
        long total = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                total = (total + count(grid, row, column, kept)) % MODULO;
            }
        }
        return (int) total;
    }

    private static long count(int[][] grid, int row, int column, long[][] kept) {
        if (kept[row][column] != 0) return kept[row][column];
        long total = 1;
        for (int[] step : STEPS) {
            int nextRow = row + step[0];
            int nextColumn = column + step[1];
            if (nextRow < 0 || nextRow >= grid.length || nextColumn < 0 || nextColumn >= grid[0].length) continue;
            if (grid[nextRow][nextColumn] > grid[row][column]) total = (total + count(grid, nextRow, nextColumn, kept)) % MODULO;
        }
        kept[row][column] = total;
        return total;
    }

    public static void main(String[] args) {
        System.out.println("2328 -> " + countPaths(new int[][] {{1, 1}, {3, 4}}));
    }
}
