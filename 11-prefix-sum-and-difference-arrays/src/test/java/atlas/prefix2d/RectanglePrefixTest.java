package atlas.prefix2d;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RectanglePrefixTest {
    @Test
    void ledgerExampleMatchesHand() {
        int[][] g = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        RectanglePrefix rp = new RectanglePrefix(g);
        assertEquals(28, rp.sum(1, 1, 3, 3));
        assertEquals(12, rp.sum(0, 0, 2, 2));
        assertEquals(33, rp.sum(0, 1, 3, 3));
        assertEquals(9, rp.sum(2, 2, 3, 3));
        assertEquals(0, rp.sum(1, 1, 1, 1));
        assertEquals(45, rp.sum(0, 0, 3, 3));
    }

    @Test
    void sumsMatchDirectWalksOnRandomGrids() {
        Random rnd = new Random(3201);
        for (int round = 0; round < 3000; round++) {
            int rows = 1 + rnd.nextInt(8), cols = 1 + rnd.nextInt(8);
            int[][] g = new int[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) g[r][c] = rnd.nextInt(21) - 10;
            }
            RectanglePrefix rp = new RectanglePrefix(g);
            for (int q = 0; q < 20; q++) {
                int r1 = rnd.nextInt(rows + 1), r2 = r1 + rnd.nextInt(rows - r1 + 1);
                int c1 = rnd.nextInt(cols + 1), c2 = c1 + rnd.nextInt(cols - c1 + 1);
                assertEquals(RectanglePrefixOracle.sum(g, r1, c1, r2, c2), rp.sum(r1, c1, r2, c2));
            }
        }
    }

    @Test
    void validationRejectsNullAndRaggedGrids() {
        assertThrows(NullPointerException.class, () -> new RectanglePrefix(null));
        assertThrows(NullPointerException.class, () -> new RectanglePrefix(new int[][] {{1}, null}));
        assertThrows(IllegalArgumentException.class, () -> new RectanglePrefix(new int[][] {{1, 2}, {3}}));
    }

    @Test
    void boundsRejectBadRectangles() {
        RectanglePrefix rp = new RectanglePrefix(new int[][] {{1, 2}, {3, 4}});
        assertThrows(IllegalArgumentException.class, () -> rp.sum(-1, 0, 1, 1));
        assertThrows(IllegalArgumentException.class, () -> rp.sum(0, 0, 3, 1));
        assertThrows(IllegalArgumentException.class, () -> rp.sum(1, 1, 0, 2));
        assertThrows(IllegalArgumentException.class, () -> rp.sum(0, 2, 1, 1));
    }

    @Test
    void countOriginAtMostMatchesOracle() {
        Random rnd = new Random(3202);
        for (int round = 0; round < 2000; round++) {
            int rows = 1 + rnd.nextInt(6), cols = 1 + rnd.nextInt(6);
            int[][] g = new int[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) g[r][c] = rnd.nextInt(15);
            }
            long k = rnd.nextInt(200);
            assertEquals(RectanglePrefixOracle.countOriginAtMost(g, k), RectanglePrefix.countOriginAtMost(g, k));
        }
    }

    @Test
    void maxSquareSideMatchesOracle() {
        Random rnd = new Random(3203);
        for (int round = 0; round < 2000; round++) {
            int rows = 1 + rnd.nextInt(6), cols = 1 + rnd.nextInt(6);
            int[][] g = new int[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) g[r][c] = rnd.nextInt(10);
            }
            int threshold = rnd.nextInt(150);
            assertEquals(RectanglePrefixOracle.maxSquareSide(g, threshold), RectanglePrefix.maxSquareSide(g, threshold));
        }
    }

    @Test
    void canStampMatchesOracleAndLargeInputsRun() {
        Random rnd = new Random(3204);
        for (int round = 0; round < 2000; round++) {
            int rows = 1 + rnd.nextInt(6), cols = 1 + rnd.nextInt(6);
            int[][] g = new int[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) g[r][c] = rnd.nextInt(4) == 0 ? 1 : 0;
            }
            int h = 1 + rnd.nextInt(rows + 1), w = 1 + rnd.nextInt(cols + 1);
            assertEquals(RectanglePrefixOracle.canStamp(g, h, w), RectanglePrefix.canStamp(g, h, w));
        }
        int[][] wide = new int[1][200000];
        Random rnd2 = new Random(32041);
        for (int c = 0; c < 200000; c++) wide[0][c] = rnd2.nextInt(50) == 0 ? 1 : 0;
        assertEquals(RectanglePrefixOracle.canStamp(wide, 1, 7), RectanglePrefix.canStamp(wide, 1, 7));
    }
}
