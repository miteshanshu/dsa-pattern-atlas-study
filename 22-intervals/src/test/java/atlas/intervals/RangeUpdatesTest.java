package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the row's own class against hand cases and against applying every update cell by cell. */
class RangeUpdatesTest {

    @Test
    void batchesThreeUpdates() {
        assertArrayEquals(new long[] {1, 3, 6, 5, 3},
                RangeUpdates.applyUpdates(5, new int[][] {{1, 3, 2}, {2, 4, 3}, {0, 2, 1}}));
        assertArrayEquals(new long[] {5, 5, 5}, RangeUpdates.applyUpdates(3, new int[][] {{0, 2, 5}}));
        assertArrayEquals(new long[] {0, 0, 0, 0}, RangeUpdates.applyUpdates(4, new int[][] {}));
        assertArrayEquals(new long[] {0, 7}, RangeUpdates.applyUpdates(2, new int[][] {{1, 1, 7}}));
    }

    @Test
    void negativeDeltasCancel() {
        assertArrayEquals(new long[] {-3, -3, 4, 4},
                RangeUpdates.applyUpdates(4, new int[][] {{0, 1, -3}, {2, 3, 4}}));
        assertArrayEquals(new long[] {0, 0, 0},
                RangeUpdates.applyUpdates(3, new int[][] {{0, 2, 5}, {0, 2, -5}}));
    }

    @Test
    void coverageCountsTheRanges() {
        int[][] ranges = {{0, 2}, {1, 3}, {2, 4}};
        assertArrayEquals(new int[] {1, 2, 3, 2, 1}, RangeUpdates.coverage(5, ranges));
        assertEquals(3, RangeUpdates.maxCoverage(5, ranges));
        assertEquals(1, RangeUpdates.firstCoveredBy(5, ranges, 2));
        assertEquals(-1, RangeUpdates.firstCoveredBy(5, ranges, 4));
        assertArrayEquals(new int[] {0, 0, 0}, RangeUpdates.coverage(3, new int[][] {}));
    }

    @Test
    void matchesApplyingEveryUpdateCellByCellOnTwoHundredRandomBatches() {
        Random random = new Random(2215);
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(8);
            int count = random.nextInt(6);
            int[][] updates = new int[count][];
            long[] expected = new long[n];
            for (int i = 0; i < count; i++) {
                int left = random.nextInt(n);
                int right = left + random.nextInt(n - left);
                int delta = random.nextInt(21) - 10;
                updates[i] = new int[] {left, right, delta};
                for (int j = left; j <= right; j++) {
                    expected[j] += delta;
                }
            }
            assertArrayEquals(expected, RangeUpdates.applyUpdates(n, updates), "trial " + trial);
        }
    }

    @Test
    void coverageMatchesCountingEveryRangeCellByCell() {
        Random random = new Random(1515);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(8);
            int count = random.nextInt(6);
            int[][] ranges = new int[count][];
            int[] expected = new int[n];
            for (int i = 0; i < count; i++) {
                int left = random.nextInt(n);
                int right = left + random.nextInt(n - left);
                ranges[i] = new int[] {left, right};
                for (int j = left; j <= right; j++) {
                    expected[j]++;
                }
            }
            assertArrayEquals(expected, RangeUpdates.coverage(n, ranges), "trial " + trial);
        }
    }
}
