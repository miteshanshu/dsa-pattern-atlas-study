package atlas.maze;

/**
 * Island Perimeter (LeetCode 463): walk the one island and add four sides for every land cell, taking
 * two away for every land neighbour the walk meets, so a shared edge is counted once.
 */
public final class IslandPerimeter {
    private static final int[][] STEPS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private IslandPerimeter() { }

    public static int islandPerimeter(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0] == null) {
            throw new IllegalArgumentException("a grid is needed");
        }
        boolean[][] seen = new boolean[grid.length][grid[0].length];
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (grid[row][column] == 1) {
                    return walk(grid, row, column, seen);
                }
            }
        }
        return 0;
    }

    private static int walk(int[][] grid, int row, int column, boolean[][] seen) {
        if (row < 0 || row >= grid.length || column < 0 || column >= grid[0].length) {
            return 0;
        }
        if (grid[row][column] != 1 || seen[row][column]) {
            return 0;
        }
        seen[row][column] = true;
        int sides = 4;
        for (int[] step : STEPS) {
            int nextRow = row + step[0];
            int nextColumn = column + step[1];
            if (nextRow >= 0 && nextRow < grid.length && nextColumn >= 0 && nextColumn < grid[0].length
                    && grid[nextRow][nextColumn] == 1) {
                sides--;
            }
            sides += walk(grid, nextRow, nextColumn, seen);
        }
        return sides;
    }
}
