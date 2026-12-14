package atlas.gridpaths;

/** Standalone solution: a call for a cell returns 1 when the cell is water or outside the grid, because that is one edge of the island. It returns 0 for a land cell already seen. Otherwise it marks the cell and adds the results of its four neighbours. */
public final class IslandPerimeter {
    public int islandPerimeter(int[][] grid) {
        boolean[][] seen = new boolean[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++)
            for (int j = 0; j < grid[0].length; j++)
                if (grid[i][j] == 1) return edges(grid, i, j, seen);
        return 0;
    }

    private int edges(int[][] grid, int r, int c, boolean[][] seen) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] == 0) return 1;
        if (seen[r][c]) return 0;
        seen[r][c] = true;
        return edges(grid, r - 1, c, seen) + edges(grid, r, c + 1, seen) + edges(grid, r + 1, c, seen) + edges(grid, r, c - 1, seen);
    }
}
