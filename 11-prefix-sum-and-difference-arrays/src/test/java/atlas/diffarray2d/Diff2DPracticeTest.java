package atlas.diffarray2d;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class Diff2DPracticeTest {
    @Test
    void officialExamples() {
        int[][] want1 = {{1, 1, 0}, {1, 2, 1}, {0, 1, 1}};
        assertArrayEquals(want1, new IncrementSubmatrices().rangeAddQueries(3, new int[][] {{1, 1, 2, 2}, {0, 0, 1, 1}}));
        assertArrayEquals(new int[][] {{1, 1}, {1, 1}}, new IncrementSubmatrices().rangeAddQueries(2, new int[][] {{0, 0, 1, 1}}));
        assertEquals(4, new MaxCountAfterAddition().maxCount(3, 3, new int[][] {{2, 2}, {3, 3}}));
        assertEquals(4, new MaxCountAfterAddition().maxCount(3, 3, new int[][] {{2, 2}, {3, 3}, {3, 3}, {3, 3}, {2, 2}, {3, 3}, {3, 3}, {3, 3}, {2, 2}, {3, 3}, {3, 3}, {3, 3}}));
        assertEquals(9, new MaxCountAfterAddition().maxCount(3, 3, new int[0][]));
    }

    @Test
    void incrementMatchesTheMainClass() {
        Random rnd = new Random(3405);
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
            int[][] want = Difference2DOracle.rangeAddQueries(n, queries);
            assertArrayEquals(want, Difference2D.rangeAddQueries(n, queries));
            assertArrayEquals(want, new IncrementSubmatrices().rangeAddQueries(n, queries));
        }
    }

    @Test
    void maxCountMatchesTheMainClass() {
        Random rnd = new Random(3406);
        for (int round = 0; round < 2000; round++) {
            int m = 1 + rnd.nextInt(8), n = 1 + rnd.nextInt(8);
            int k = rnd.nextInt(9);
            int[][] ops = new int[k][2];
            for (int i = 0; i < k; i++) {
                ops[i][0] = 1 + rnd.nextInt(m);
                ops[i][1] = 1 + rnd.nextInt(n);
            }
            long want = Difference2DOracle.maxCount(m, n, ops);
            assertEquals(want, Difference2D.maxCount(m, n, ops));
            assertEquals(want, new MaxCountAfterAddition().maxCount(m, n, ops));
        }
    }

    @Test
    void largeInputsRun() {
        int n = 500;
        int[][] queries = new int[10000][4];
        Random rnd = new Random(3407);
        for (int i = 0; i < queries.length; i++) {
            int r1 = rnd.nextInt(n), c1 = rnd.nextInt(n);
            queries[i][0] = r1; queries[i][1] = c1;
            queries[i][2] = r1 + rnd.nextInt(n - r1);
            queries[i][3] = c1 + rnd.nextInt(n - c1);
        }
        assertArrayEquals(Difference2D.rangeAddQueries(n, queries), new IncrementSubmatrices().rangeAddQueries(n, queries));
        int[][] ops = new int[10000][2];
        for (int i = 0; i < ops.length; i++) { ops[i][0] = 40000; ops[i][1] = 40000; }
        ops[5000][0] = 9999; ops[5000][1] = 39999;
        long want = 9999L * 39999L;
        assertEquals(want, Difference2D.maxCount(40000, 40000, ops));
        assertEquals(want, new MaxCountAfterAddition().maxCount(40000, 40000, ops));
    }
}
