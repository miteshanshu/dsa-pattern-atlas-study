/** Template: recursive depth-first search on a grid. A call is given one cell. It returns at once when the cell is outside the grid, is blocked or has been seen. Otherwise it marks the cell as seen and makes one call for each of its four neighbours. The value a call returns is added up by its caller. */
public final class RecursiveDfsTemplate {
    private RecursiveDfsTemplate() { }

    /** The number of open cells (value 1) connected to the cell (row, col) by moves up, right, down and left. It is 0 when the cell is blocked. */
    public static int regionSize(int[][] grid, int row, int col) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) throw new IllegalArgumentException("empty grid");
        if (row < 0 || col < 0 || row >= grid.length || col >= grid[0].length) throw new IllegalArgumentException("cell outside the grid");
        return explore(grid, row, col, new boolean[grid.length][grid[0].length]);
    }

    private static int explore(int[][] grid, int r, int c, boolean[][] seen) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return 0;
        if (grid[r][c] != 1 || seen[r][c]) return 0;
        seen[r][c] = true;
        return 1 + explore(grid, r - 1, c, seen) + explore(grid, r, c + 1, seen) + explore(grid, r + 1, c, seen) + explore(grid, r, c - 1, seen);
    }
}
