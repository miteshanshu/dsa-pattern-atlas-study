package atlas.gridpaths;

import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a call visits the connected cells of the starting colour and keeps the cells that are on the border in a list. The colouring happens after the walk, because a cell coloured early would look like a different colour to its neighbours. */
public final class ColoringBorder {
    public int[][] colorBorder(int[][] grid, int row, int col, int color) {
        int m = grid.length, n = grid[0].length;
        boolean[][] seen = new boolean[m][n];
        List<int[]> border = new ArrayList<>();
        visit(grid, row, col, grid[row][col], seen, border);
        for (int[] cell : border) grid[cell[0]][cell[1]] = color;
        return grid;
    }

    private void visit(int[][] grid, int r, int c, int old, boolean[][] seen, List<int[]> border) {
        seen[r][c] = true;
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        boolean edge = false;
        for (int d = 0; d < 4; d++) {
            int a = r + dr[d], b = c + dc[d];
            if (a < 0 || b < 0 || a >= grid.length || b >= grid[0].length || grid[a][b] != old) {
                edge = true;
            } else if (!seen[a][b]) {
                visit(grid, a, b, old, seen, border);
            }
        }
        if (edge) border.add(new int[] {r, c});
    }
}
