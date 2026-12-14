package atlas.diffarray2d;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class Difference2DTest {
    static void assertGrid(long[][] a, long[][] b) {
        assertEquals(a.length, b.length);
        for (int r = 0; r < a.length; r++) assertArrayEquals(a[r], b[r], "row " + r);
    }

    @Test
    void ledgerExampleMatchesHand() {
        int[][] updates = {{0, 0, 1, 1, 2}, {1, 2, 3, 3, 1}, {2, 1, 2, 2, 3}};
        long[][] want = {{2, 2, 0, 0}, {2, 2, 1, 1}, {0, 3, 4, 1}, {0, 0, 1, 1}};
        assertGrid(want, Difference2D.applyUpdates(4, 4, updates));
        assertEquals(0, Difference2D.applyUpdates(0, 0, new int[0][]).length);
        assertGrid(new long[2][3], Difference2D.applyUpdates(2, 3, new int[0][]));
    }

    @Test
    void updatesMatchDirectCellsOnRandomBatches() {
        Random rnd = new Random(3401);
        for (int round = 0; round < 3000; round++) {
            int rows = 1 + rnd.nextInt(8), cols = 1 + rnd.nextInt(8);
            int m = rnd.nextInt(10);
            int[][] updates = new int[m][5];
            for (int i = 0; i < m; i++) {
                int r1 = rnd.nextInt(rows), r2 = r1 + rnd.nextInt(rows - r1);
                int c1 = rnd.nextInt(cols), c2 = c1 + rnd.nextInt(cols - c1);
                updates[i][0] = r1; updates[i][1] = c1; updates[i][2] = r2; updates[i][3] = c2;
                updates[i][4] = rnd.nextInt(21) - 10;
            }
            assertGrid(Difference2DOracle.applyUpdates(rows, cols, updates), Difference2D.applyUpdates(rows, cols, updates));
        }
    }

    @Test
    void validationRejectsBadInput() {
        assertThrows(NullPointerException.class, () -> Difference2D.applyUpdates(2, 2, null));
        assertThrows(IllegalArgumentException.class, () -> Difference2D.applyUpdates(-1, 2, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> Difference2D.applyUpdates(2, 2, new int[][] {{0, 0, 1, 1}}));
        assertThrows(IllegalArgumentException.class, () -> Difference2D.applyUpdates(2, 2, new int[][] {{1, 0, 0, 1, 5}}));
        assertThrows(IllegalArgumentException.class, () -> Difference2D.applyUpdates(2, 2, new int[][] {{0, 0, 2, 1, 5}}));
        assertThrows(IllegalArgumentException.class, () -> Difference2D.applyUpdates(2, 2, new int[][] {{0, 0, 1, 2, 5}}));
        assertThrows(IllegalArgumentException.class, () -> Difference2D.coverage(2, 2, new int[][] {{0, 0, 1}}));
        assertThrows(IllegalArgumentException.class, () -> Difference2D.maxCount(0, 2, new int[0][]));
        assertThrows(IllegalArgumentException.class, () -> Difference2D.maxCount(2, 2, new int[][] {{3, 2}}));
    }

    @Test
    void coverageMatchesDirectWalks() {
        Random rnd = new Random(3402);
        for (int round = 0; round < 2000; round++) {
            int rows = 1 + rnd.nextInt(7), cols = 1 + rnd.nextInt(7);
            int m = rnd.nextInt(9);
            int[][] rects = new int[m][4];
            for (int i = 0; i < m; i++) {
                int r1 = rnd.nextInt(rows), c1 = rnd.nextInt(cols);
                rects[i][0] = r1; rects[i][1] = c1;
                rects[i][2] = r1 + rnd.nextInt(rows - r1);
                rects[i][3] = c1 + rnd.nextInt(cols - c1);
            }
            assertGrid(Difference2DOracle.coverage(rows, cols, rects), Difference2D.coverage(rows, cols, rects));
        }
    }

    @Test
    void rangeAddMatchesOracle() {
        Random rnd = new Random(3403);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(8);
            int m = rnd.nextInt(9);
            int[][] queries = new int[m][4];
            for (int i = 0; i < m; i++) {
                int r1 = rnd.nextInt(n), c1 = rnd.nextInt(n);
                queries[i][0] = r1; queries[i][1] = c1;
                queries[i][2] = r1 + rnd.nextInt(n - r1);
                queries[i][3] = c1 + rnd.nextInt(n - c1);
            }
            assertArrayEquals(Difference2DOracle.rangeAddQueries(n, queries), Difference2D.rangeAddQueries(n, queries));
        }
    }

    @Test
    void maxCountMatchesOracleOnSmallGrids() {
        Random rnd = new Random(3404);
        for (int round = 0; round < 2000; round++) {
            int m = 1 + rnd.nextInt(8), n = 1 + rnd.nextInt(8);
            int k = rnd.nextInt(9);
            int[][] ops = new int[k][2];
            for (int i = 0; i < k; i++) {
                ops[i][0] = 1 + rnd.nextInt(m);
                ops[i][1] = 1 + rnd.nextInt(n);
            }
            assertEquals(Difference2DOracle.maxCount(m, n, ops), Difference2D.maxCount(m, n, ops));
        }
    }

    @Test
    void maxCountLargeRuns() {
        int[][] ops = new int[10000][2];
        for (int i = 0; i < ops.length; i++) { ops[i][0] = 40000; ops[i][1] = 40000; }
        assertEquals(1600000000L, Difference2D.maxCount(40000, 40000, ops));
        ops[9999][0] = 12345; ops[9999][1] = 23456;
        assertEquals(12345L * 23456L, Difference2D.maxCount(40000, 40000, ops));
    }
}
