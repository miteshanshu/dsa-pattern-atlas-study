package atlas.prefix2d;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class Prefix2dPracticeTest {
    @Test
    void officialExamples() {
        int[][] mat1 = {{1, 1, 3, 2, 4, 3, 2}, {1, 1, 3, 2, 4, 3, 2}, {1, 1, 3, 2, 4, 3, 2}};
        assertEquals(2, new SquareUnderThreshold().maxSideLength(mat1, 4));
        int[][] mat2 = {{2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}, {2, 2, 2, 2, 2}};
        assertEquals(0, new SquareUnderThreshold().maxSideLength(mat2, 1));
        assertEquals(4, new OriginSubmatrixCount().countSubmatrices(new int[][] {{7, 6, 3}, {6, 6, 1}}, 18));
        assertEquals(6, new OriginSubmatrixCount().countSubmatrices(new int[][] {{7, 2, 9}, {1, 5, 0}, {2, 6, 6}}, 20));
        int[][] stamp1 = {{1, 0, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}, {1, 0, 0, 0}};
        assertTrue(new StampingGrid().possibleToStamp(stamp1, 4, 3));
        int[][] stamp2 = {{1, 0, 0, 0}, {0, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}};
        assertFalse(new StampingGrid().possibleToStamp(stamp2, 2, 2));
    }

    @Test
    void squareMatchesTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(3205);
        for (int round = 0; round < 2000; round++) {
            int rows = 1 + rnd.nextInt(6), cols = 1 + rnd.nextInt(6);
            int[][] g = new int[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) g[r][c] = rnd.nextInt(10);
            }
            int threshold = rnd.nextInt(150);
            int want = RectanglePrefixOracle.maxSquareSide(g, threshold);
            assertEquals(want, RectanglePrefix.maxSquareSide(g, threshold));
            assertEquals(want, new SquareUnderThreshold().maxSideLength(g, threshold));
        }
        int rows = 300, cols = 300;
        int[][] big = new int[rows][cols];
        Random rnd2 = new Random(32051);
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) big[r][c] = rnd2.nextInt(10001);
        }
        assertEquals(RectanglePrefix.maxSquareSide(big, 100000), new SquareUnderThreshold().maxSideLength(big, 100000));
    }

    @Test
    void originCountMatchesTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(3206);
        for (int round = 0; round < 2000; round++) {
            int rows = 1 + rnd.nextInt(6), cols = 1 + rnd.nextInt(6);
            int[][] g = new int[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) g[r][c] = rnd.nextInt(15);
            }
            int k = rnd.nextInt(200);
            int want = RectanglePrefixOracle.countOriginAtMost(g, k);
            assertEquals(want, RectanglePrefix.countOriginAtMost(g, k));
            assertEquals(want, new OriginSubmatrixCount().countSubmatrices(g, k));
        }
        int rows = 1000, cols = 1000;
        int[][] big = new int[rows][cols];
        Random rnd2 = new Random(32061);
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) big[r][c] = rnd2.nextInt(1001);
        }
        assertEquals(RectanglePrefix.countOriginAtMost(big, 1000000000), new OriginSubmatrixCount().countSubmatrices(big, 1000000000));
    }

    @Test
    void stampingMatchesTheMainClassAndLargeInputsRun() {
        Random rnd = new Random(3207);
        for (int round = 0; round < 2000; round++) {
            int rows = 1 + rnd.nextInt(6), cols = 1 + rnd.nextInt(6);
            int[][] g = new int[rows][cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) g[r][c] = rnd.nextInt(4) == 0 ? 1 : 0;
            }
            int h = 1 + rnd.nextInt(rows + 1), w = 1 + rnd.nextInt(cols + 1);
            boolean want = RectanglePrefixOracle.canStamp(g, h, w);
            assertEquals(want, RectanglePrefix.canStamp(g, h, w));
            assertEquals(want, new StampingGrid().possibleToStamp(g, h, w));
        }
        int[][] tall = new int[200000][1];
        Random rnd2 = new Random(32071);
        for (int r = 0; r < 200000; r++) tall[r][0] = rnd2.nextInt(50) == 0 ? 1 : 0;
        assertEquals(RectanglePrefix.canStamp(tall, 3, 1), new StampingGrid().possibleToStamp(tall, 3, 1));
    }
}
