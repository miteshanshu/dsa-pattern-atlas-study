package atlas.gridpaths;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class GridPracticeTest {
    private static int[][] copy(int[][] g) {
        int[][] c = new int[g.length][];
        for (int i = 0; i < g.length; i++) c[i] = g[i].clone();
        return c;
    }

    /** A random grid that holds exactly one island: the land cells joined to a random land cell. */
    private static int[][] oneIsland(Random r, int m, int n) {
        while (true) {
            int[][] g = GridTest.random(r, m, n, 55);
            int sr = r.nextInt(m), sc = r.nextInt(n);
            if (g[sr][sc] == 0) continue;
            int[][] keep = new int[m][n];
            java.util.Deque<int[]> st = new java.util.ArrayDeque<>();
            st.push(new int[] {sr, sc});
            keep[sr][sc] = 1;
            int[] dr = {-1, 0, 1, 0};
            int[] dc = {0, 1, 0, -1};
            while (!st.isEmpty()) {
                int[] p = st.pop();
                for (int d = 0; d < 4; d++) {
                    int a = p[0] + dr[d], b = p[1] + dc[d];
                    if (a >= 0 && b >= 0 && a < m && b < n && g[a][b] == 1 && keep[a][b] == 0) {
                        keep[a][b] = 1;
                        st.push(new int[] {a, b});
                    }
                }
            }
            return keep;
        }
    }

    @Test
    void islandPerimeterExamplesAndTheCountOfPairs() {
        IslandPerimeter p = new IslandPerimeter();
        assertEquals(16, p.islandPerimeter(GridBuild.of("0100", "1110", "0100", "1100")));
        assertEquals(4, p.islandPerimeter(GridBuild.of("1")));
        assertEquals(4, p.islandPerimeter(GridBuild.of("10")));
        Random r = new Random(463);
        for (int rep = 0; rep < 800; rep++) {
            int[][] g = oneIsland(r, 1 + r.nextInt(9), 1 + r.nextInt(9));
            assertEquals(GridOracle.perimeterByPairs(g), p.islandPerimeter(g), GridBuild.show(g));
        }
    }

    @Test
    void islandPerimeterOfTheLargestGrid() {
        GridTest.withBigStack(() -> {
            IslandPerimeter p = new IslandPerimeter();
            assertEquals(400, p.islandPerimeter(GridBuild.full(100, 100)));
            assertEquals(GridOracle.perimeterByPairs(GridBuild.full(100, 100)), 400);
            assertEquals(202, p.islandPerimeter(GridBuild.full(1, 100)));
        });
    }

    @Test
    void coloringBorderExamplesAndTheQueueOracle() {
        ColoringBorder c = new ColoringBorder();
        assertArrayEquals(new int[][] {{3, 3}, {3, 2}}, c.colorBorder(new int[][] {{1, 1}, {1, 2}}, 0, 0, 3));
        assertArrayEquals(new int[][] {{1, 3, 3}, {2, 3, 3}}, c.colorBorder(new int[][] {{1, 2, 2}, {2, 3, 2}}, 0, 1, 3));
        assertArrayEquals(new int[][] {{2, 2, 2}, {2, 1, 2}, {2, 2, 2}}, c.colorBorder(new int[][] {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}}, 1, 1, 2));
        Random r = new Random(1034);
        for (int rep = 0; rep < 800; rep++) {
            int m = 1 + r.nextInt(8), n = 1 + r.nextInt(8);
            int[][] g = new int[m][n];
            for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) g[i][j] = 1 + r.nextInt(3);
            int row = r.nextInt(m), col = r.nextInt(n), color = 1 + r.nextInt(4);
            int[][] want = GridOracle.borderByQueue(g, row, col, color);
            assertArrayEquals(want, c.colorBorder(copy(g), row, col, color), GridBuild.show(g));
        }
    }

    @Test
    void coloringBorderOfTheLargestGrid() {
        GridTest.withBigStack(() -> {
            int[][] g = new int[50][50];
            for (int[] row : g) java.util.Arrays.fill(row, 7);
            int[][] want = GridOracle.borderByQueue(g, 25, 25, 9);
            int[][] got = new ColoringBorder().colorBorder(copy(g), 25, 25, 9);
            assertArrayEquals(want, got);
            int nines = 0;
            for (int[] row : got) for (int v : row) if (v == 9) nines++;
            assertEquals(196, nines);
        });
    }

    @Test
    void longestIncreasingPathExamplesTiesAndTheLongestSnake() {
        LongestIncreasingPath l = new LongestIncreasingPath();
        assertEquals(4, l.longestIncreasingPath(new int[][] {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}));
        assertEquals(4, l.longestIncreasingPath(new int[][] {{3, 4, 5}, {3, 2, 6}, {2, 2, 1}}));
        assertEquals(1, l.longestIncreasingPath(new int[][] {{1}}));
        assertEquals(1, l.longestIncreasingPath(new int[][] {{5, 5}, {5, 5}}));
        assertEquals(2, l.longestIncreasingPath(new int[][] {{0, Integer.MAX_VALUE}}));
        Random r = new Random(329);
        for (int rep = 0; rep < 800; rep++) {
            int m = 1 + r.nextInt(8), n = 1 + r.nextInt(8), range = 1 + r.nextInt(20);
            int[][] g = new int[m][n];
            for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) g[i][j] = r.nextInt(range);
            assertEquals(GridOracle.longestByValueOrder(g), l.longestIncreasingPath(g), GridBuild.show(g));
        }
        GridTest.withBigStack(() -> {
            int[][] s = GridBuild.snake(200, 200);
            assertEquals(40000, new LongestIncreasingPath().longestIncreasingPath(s));
            assertEquals(40000, GridOracle.longestByValueOrder(s));
        });
    }
}
