package atlas.imos;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ImosTest {
    @Test
    void applyUpdatesMatchesOracleOnRandomBatches() {
        Random rnd = new Random(3501);
        for (int t = 0; t < 3000; t++) {
            int n = 1 + rnd.nextInt(12);
            int m = rnd.nextInt(9);
            int[][] updates = new int[m][3];
            for (int i = 0; i < m; i++) {
                int l = rnd.nextInt(n), r = l + rnd.nextInt(n - l);
                updates[i] = new int[] {l, r, rnd.nextInt(21) - 10};
            }
            assertArrayEquals(ImosOracle.applyUpdates(n, updates), Imos.applyUpdates(n, updates));
        }
    }

    @Test
    void addRangeRejectsInvertedAndOutsideRanges() {
        long[] diff = new long[11];
        assertThrows(IllegalArgumentException.class, () -> Imos.addRange(diff, 5, 4, 1));
        assertThrows(IllegalArgumentException.class, () -> Imos.addRange(diff, -1, 4, 1));
        assertThrows(IllegalArgumentException.class, () -> Imos.addRange(diff, 0, 10, 1));
        assertThrows(NullPointerException.class, () -> Imos.addRange(null, 0, 1, 1));
    }

    @Test
    void addCyclicWrapsAndMatchesTwoSidedOracle() {
        Random rnd = new Random(3502);
        for (int t = 0; t < 3000; t++) {
            int n = 1 + rnd.nextInt(10);
            long[] diff = new long[n + 1];
            int l = rnd.nextInt(n), r = rnd.nextInt(n);
            long delta = rnd.nextInt(19) - 9;
            Imos.addCyclic(diff, l, r, delta);
            long[] values = Imos.sweep(diff);
            for (int k = 0; k < n; k++) {
                boolean covered = l <= r ? (l <= k && k <= r) : (k >= l || k <= r);
                assertEquals(covered ? delta : 0, values[k], "n=" + n + " l=" + l + " r=" + r + " k=" + k);
            }
        }
    }

    @Test
    void coveredCountMatchesOracleOnRandomIntervals() {
        Random rnd = new Random(3503);
        for (int t = 0; t < 3000; t++) {
            int n = 1 + rnd.nextInt(15);
            int m = rnd.nextInt(8);
            int[][] intervals = new int[m][2];
            for (int i = 0; i < m; i++) {
                int l = rnd.nextInt(n), r = l + rnd.nextInt(n - l);
                intervals[i] = new int[] {l, r};
            }
            assertEquals(ImosOracle.coveredCount(n, intervals), Imos.coveredCount(n, intervals));
        }
    }

    @Test
    void argmaxReturnsSmallestIndexOfMaximum() {
        assertEquals(3, Imos.argmaxFirst(new long[] {0, 2, 2, 5, 5, 3, 4, 1, 1, 0}));
        assertEquals(0, Imos.argmaxFirst(new long[] {7, 7, 7}));
        assertEquals(2, Imos.argmaxFirst(new long[] {-5, -1, 0, -2}));
        assertThrows(IllegalArgumentException.class, () -> Imos.argmaxFirst(new long[0]));
        assertEquals(5, Imos.maxValue(new long[] {0, 2, 2, 5, 5, 3, 4, 1, 1, 0}));
    }

    @Test
    void ledgerExampleMatchesTheLessonExactly() {
        long[] values = Imos.applyUpdates(10, new int[][] {{1, 4, 2}, {3, 6, 3}, {6, 8, 1}});
        assertArrayEquals(new long[] {0, 2, 2, 5, 5, 3, 4, 1, 1, 0}, values);
        assertEquals(8, Imos.countPositive(values));
        assertEquals(5, Imos.maxValue(values));
        assertEquals(3, Imos.argmaxFirst(values));
    }

    @Test
    void handlesEmptyUpdatesAndNullChecks() {
        assertArrayEquals(new long[4], Imos.applyUpdates(4, new int[0][]));
        assertEquals(0, Imos.coveredCount(5, new int[0][]));
        assertThrows(NullPointerException.class, () -> Imos.applyUpdates(4, null));
        assertThrows(IllegalArgumentException.class, () -> Imos.applyUpdates(4, new int[][] {{0, 1}}));
        assertThrows(NullPointerException.class, () -> Imos.sweep(null));
    }
}
