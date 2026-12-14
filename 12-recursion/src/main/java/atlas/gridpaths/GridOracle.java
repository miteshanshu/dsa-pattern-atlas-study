package atlas.gridpaths;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/** Oracles that do not use recursion: a loop with a stack of cells for the size of a region, a breadth-first search for whether a path exists, a check that a path is legal, and for problem 329 a loop over the cells in order of value. */
public final class GridOracle {
    private GridOracle() { }

    private static final int[] DR = {-1, 0, 1, 0};
    private static final int[] DC = {0, 1, 0, -1};

    public static int regionByStack(int[][] g, int r, int c) {
        int m = g.length, n = g[0].length;
        if (r < 0 || c < 0 || r >= m || c >= n || g[r][c] == 0) return 0;
        boolean[][] seen = new boolean[m][n];
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[] {r, c});
        seen[r][c] = true;
        int size = 0;
        while (!stack.isEmpty()) {
            int[] p = stack.pop();
            size++;
            for (int d = 0; d < 4; d++) {
                int a = p[0] + DR[d], b = p[1] + DC[d];
                if (a < 0 || b < 0 || a >= m || b >= n || g[a][b] == 0 || seen[a][b]) continue;
                seen[a][b] = true;
                stack.push(new int[] {a, b});
            }
        }
        return size;
    }

    /** Whether a path of land cells joins the two cells, by breadth-first search. */
    public static boolean reachable(int[][] g, int sr, int sc, int tr, int tc) {
        int m = g.length, n = g[0].length;
        if (g[sr][sc] == 0 || g[tr][tc] == 0) return false;
        boolean[][] seen = new boolean[m][n];
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {sr, sc});
        seen[sr][sc] = true;
        while (!queue.isEmpty()) {
            int[] p = queue.poll();
            if (p[0] == tr && p[1] == tc) return true;
            for (int d = 0; d < 4; d++) {
                int a = p[0] + DR[d], b = p[1] + DC[d];
                if (a < 0 || b < 0 || a >= m || b >= n || g[a][b] == 0 || seen[a][b]) continue;
                seen[a][b] = true;
                queue.add(new int[] {a, b});
            }
        }
        return false;
    }

    /** Whether the path starts and ends where it should, only uses land, repeats no cell and always moves to a neighbour. */
    public static boolean legalPath(int[][] g, int sr, int sc, int tr, int tc, List<String> path) {
        if (path.isEmpty()) return false;
        List<String> seen = new ArrayList<>();
        int pr = -1, pc = -1;
        for (int i = 0; i < path.size(); i++) {
            String[] parts = path.get(i).split(",");
            int r = Integer.parseInt(parts[0]), c = Integer.parseInt(parts[1]);
            if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] == 0) return false;
            if (seen.contains(path.get(i))) return false;
            seen.add(path.get(i));
            if (i == 0 && (r != sr || c != sc)) return false;
            if (i > 0 && Math.abs(r - pr) + Math.abs(c - pc) != 1) return false;
            pr = r;
            pc = c;
        }
        return pr == tr && pc == tc;
    }

    /** The perimeter of the land, as four sides for every land cell minus two for every pair of neighbouring land cells. */
    public static int perimeterByPairs(int[][] g) {
        int land = 0, pairs = 0;
        for (int i = 0; i < g.length; i++) {
            for (int j = 0; j < g[0].length; j++) {
                if (g[i][j] == 0) continue;
                land++;
                if (i > 0 && g[i - 1][j] == 1) pairs++;
                if (j > 0 && g[i][j - 1] == 1) pairs++;
            }
        }
        return 4 * land - 2 * pairs;
    }

    /** Problem 1034 by a breadth-first search that fills a copy of the grid. */
    public static int[][] borderByQueue(int[][] g, int row, int col, int color) {
        int m = g.length, n = g[0].length, old = g[row][col];
        int[][] out = new int[m][];
        for (int i = 0; i < m; i++) out[i] = g[i].clone();
        boolean[][] seen = new boolean[m][n];
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {row, col});
        seen[row][col] = true;
        while (!queue.isEmpty()) {
            int[] p = queue.poll();
            boolean border = false;
            for (int d = 0; d < 4; d++) {
                int a = p[0] + DR[d], b = p[1] + DC[d];
                if (a < 0 || b < 0 || a >= m || b >= n || g[a][b] != old) {
                    border = true;
                    continue;
                }
                if (!seen[a][b]) {
                    seen[a][b] = true;
                    queue.add(new int[] {a, b});
                }
            }
            if (border) out[p[0]][p[1]] = color;
        }
        return out;
    }

    /** Problem 329 with no recursion: take the cells from the largest value to the smallest, and give each cell one more than the best larger neighbour. Equal values are never neighbours on a path, so ties are safe. */
    public static int longestByValueOrder(int[][] a) {
        int m = a.length, n = a[0].length;
        Integer[] order = new Integer[m * n];
        for (int i = 0; i < m * n; i++) order[i] = i;
        Arrays.sort(order, (x, y) -> Integer.compare(a[y / n][y % n], a[x / n][x % n]));
        int[][] best = new int[m][n];
        int answer = 0;
        for (int id : order) {
            int r = id / n, c = id % n, b = 1;
            for (int d = 0; d < 4; d++) {
                int x = r + DR[d], y = c + DC[d];
                if (x >= 0 && y >= 0 && x < m && y < n && a[x][y] > a[r][c]) b = Math.max(b, best[x][y] + 1);
            }
            best[r][c] = b;
            answer = Math.max(answer, b);
        }
        return answer;
    }
}
