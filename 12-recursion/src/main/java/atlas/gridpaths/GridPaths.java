package atlas.gridpaths;

import java.util.ArrayList;
import java.util.List;

/** Recursive depth-first exploration of a grid. A cell with the value 1 is land (open) and 0 is water (blocked). A call is given one cell. It returns at once when the cell is outside the grid, is water or has been seen. Otherwise it marks the cell as seen and makes one call for each of its four neighbours, in the order up, right, down, left. */
public final class GridPaths {
    private GridPaths() { }

    private static final int[] DR = {-1, 0, 1, 0};
    private static final int[] DC = {0, 1, 0, -1};

    /** The number of land cells connected to the cell (r, c) by moves up, right, down and left. It is 0 for water, and for a cell outside the grid. */
    public static int regionSize(int[][] grid, int r, int c) {
        return explore(grid, r, c, new boolean[grid.length][grid[0].length]);
    }

    private static int explore(int[][] grid, int r, int c, boolean[][] seen) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return 0;
        if (grid[r][c] == 0 || seen[r][c]) return 0;
        seen[r][c] = true;
        int size = 1;
        for (int d = 0; d < 4; d++) size += explore(grid, r + DR[d], c + DC[d], seen);
        return size;
    }

    /** The calls made by regionSize, counted by running it. A call that returns at once is a call too. */
    public static long callsByRunning(int[][] grid, int r, int c) {
        long[] calls = new long[1];
        count(grid, r, c, new boolean[grid.length][grid[0].length], calls);
        return calls[0];
    }

    private static void count(int[][] grid, int r, int c, boolean[][] seen, long[] calls) {
        calls[0]++;
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return;
        if (grid[r][c] == 0 || seen[r][c]) return;
        seen[r][c] = true;
        for (int d = 0; d < 4; d++) count(grid, r + DR[d], c + DC[d], seen, calls);
    }

    /** One path of cells from (sr, sc) to (tr, tc) over land, as the texts "r,c", or an empty list when there is none. The path is the one the search finds first, so it is not the shortest. A cell that led nowhere stays seen, and is taken off the path again. */
    public static List<String> findPath(int[][] grid, int sr, int sc, int tr, int tc) {
        List<String> path = new ArrayList<>();
        boolean[][] seen = new boolean[grid.length][grid[0].length];
        if (!walk(grid, sr, sc, tr, tc, seen, path)) path.clear();
        return path;
    }

    private static boolean walk(int[][] grid, int r, int c, int tr, int tc, boolean[][] seen, List<String> path) {
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return false;
        if (grid[r][c] == 0 || seen[r][c]) return false;
        seen[r][c] = true;
        path.add(r + "," + c);
        if (r == tr && c == tc) return true;
        for (int d = 0; d < 4; d++) if (walk(grid, r + DR[d], c + DC[d], tr, tc, seen, path)) return true;
        path.remove(path.size() - 1);
        return false;
    }
}
