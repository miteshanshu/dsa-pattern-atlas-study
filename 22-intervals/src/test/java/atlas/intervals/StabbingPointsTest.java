package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the row's own class against hand cases and against searches over every choice. */
class StabbingPointsTest {

    @Test
    void minPointsCountsThePoints() {
        assertEquals(2, StabbingPoints.minPoints(new int[][] {{1, 4}, {2, 5}, {5, 9}, {7, 10}}));
        assertEquals(1, StabbingPoints.minPoints(new int[][] {{1, 2}, {2, 3}}));
        assertEquals(2, StabbingPoints.minPoints(new int[][] {{1, 2}, {5, 6}}));
        assertEquals(2, StabbingPoints.minPoints(new int[][] {{1, 10}, {2, 3}, {4, 5}}));
        assertEquals(0, StabbingPoints.minPoints(new int[][] {}));
        assertEquals(1, StabbingPoints.minPoints(new int[][] {{1, 3}, {2, 4}, {3, 5}}));
    }

    @Test
    void pointsUsedAreTheEndsOfUnstabbedIntervals() {
        assertEquals("[4, 9]", Arrays.toString(StabbingPoints.pointsUsed(new int[][] {{1, 4}, {2, 5}, {5, 9}, {7, 10}})));
        assertEquals("[2]", Arrays.toString(StabbingPoints.pointsUsed(new int[][] {{1, 2}, {2, 3}})));
        assertEquals("[3, 5]", Arrays.toString(StabbingPoints.pointsUsed(new int[][] {{1, 10}, {2, 3}, {4, 5}})));
        assertEquals("[]", Arrays.toString(StabbingPoints.pointsUsed(new int[][] {})));
    }

    @Test
    void stabsAllConfirmsTheChoice() {
        Random random = new Random(2218L);
        for (int trial = 0; trial < 200; trial++) {
            int[][] intervals = randomIntervals(random);
            int[] points = StabbingPoints.pointsUsed(intervals);
            assertTrue(StabbingPoints.stabsAll(intervals, points), Arrays.deepToString(intervals) + " " + Arrays.toString(points));
            if (intervals.length > 0) {
                assertFalse(StabbingPoints.stabsAll(intervals, Arrays.copyOf(points, points.length - 1)), "dropping a point must leave a hole");
            }
        }
    }

    @Test
    void minPointsAgreesWithEveryCandidateSet() {
        Random random = new Random(2219L);
        for (int trial = 0; trial < 150; trial++) {
            int[][] intervals = randomIntervals(random);
            assertEquals(byCandidates(intervals), StabbingPoints.minPoints(intervals), Arrays.deepToString(intervals));
        }
    }

    @Test
    void theTwoCountsAgreeByTheDisjointSetBound() {
        assertEquals(2, StabbingPoints.maxNonOverlapping(new int[][] {{1, 4}, {2, 5}, {5, 9}, {7, 10}}));
        assertEquals(1, StabbingPoints.maxNonOverlapping(new int[][] {{1, 2}, {2, 3}}));
        assertEquals(2, StabbingPoints.maxNonOverlapping(new int[][] {{1, 10}, {2, 3}, {4, 5}}));
        Random random = new Random(2220L);
        for (int trial = 0; trial < 200; trial++) {
            int[][] intervals = randomIntervals(random);
            assertEquals(StabbingPoints.maxNonOverlapping(intervals), StabbingPoints.minPoints(intervals), Arrays.deepToString(intervals));
            assertEquals(byDisjointFamilies(intervals), StabbingPoints.maxNonOverlapping(intervals), Arrays.deepToString(intervals));
        }
    }

    @Test
    void theBoundaryDecisionsFollowTheClosedReading() {
        assertTrue(StabbingPoints.stabsAll(new int[][] {{1, 2}}, new int[] {2}));
        assertEquals(1, StabbingPoints.minPoints(new int[][] {{1, 2}, {2, 3}}));
        assertEquals(2, StabbingPoints.minPoints(new int[][] {{1, 2}, {3, 4}}));
        assertTrue(StabbingPoints.stabsAll(new int[][] {{5, 9}, {7, 10}}, new int[] {9}));
        assertFalse(StabbingPoints.stabsAll(new int[][] {{5, 9}, {7, 10}}, new int[] {6}));
    }

    private static int[][] randomIntervals(Random random) {
        int count = random.nextInt(6);
        int[][] intervals = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(8);
            intervals[i] = new int[] {start, start + random.nextInt(4)};
        }
        return intervals;
    }

    /** Tries every set of candidate points, smallest first, the candidates being the interval ends. */
    private static int byCandidates(int[][] intervals) {
        if (intervals.length == 0) {
            return 0;
        }
        int[] candidates = new int[intervals.length];
        for (int i = 0; i < intervals.length; i++) {
            candidates[i] = intervals[i][1];
        }
        for (int size = 1; size <= candidates.length; size++) {
            if (anySetOfSize(intervals, candidates, size, 0, new int[size], 0)) {
                return size;
            }
        }
        return candidates.length;
    }

    private static boolean anySetOfSize(int[][] intervals, int[] candidates, int size, int from, int[] chosen, int filled) {
        if (filled == size) {
            return StabbingPoints.stabsAll(intervals, chosen);
        }
        for (int i = from; i < candidates.length; i++) {
            chosen[filled] = candidates[i];
            if (anySetOfSize(intervals, candidates, size, i + 1, chosen, filled + 1)) {
                return true;
            }
        }
        return false;
    }

    /** The largest family of intervals that share no point, found by trying every subset. */
    private static int byDisjointFamilies(int[][] intervals) {
        int best = 0;
        for (int mask = 0; mask < (1 << intervals.length); mask++) {
            boolean ok = true;
            int used = 0;
            for (int i = 0; i < intervals.length && ok; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                used++;
                for (int j = i + 1; j < intervals.length; j++) {
                    if ((mask & (1 << j)) == 0) {
                        continue;
                    }
                    boolean disjoint = intervals[i][1] < intervals[j][0] || intervals[j][1] < intervals[i][0];
                    if (!disjoint) {
                        ok = false;
                        break;
                    }
                }
            }
            if (ok) {
                best = Math.max(best, used);
            }
        }
        return best;
    }
}
