package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalsTest {

    private static final int[][] LESSON = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};

    @Test
    void theLessonIntervalsKeepThreeAndRemoveOne() {
        assertEquals(3, Intervals.keep(LESSON).value());
        assertEquals(1, Intervals.removals(LESSON));
        assertEquals(4, Intervals.keep(LESSON).steps());
    }

    @Test
    void aTouchingPairIsNotAClash() {
        assertEquals(2, Intervals.keep(new int[][] {{1, 2}, {2, 3}}).value());
        assertEquals(0, Intervals.removals(new int[][] {{1, 2}, {2, 3}}));
    }

    @Test
    void threeCopiesOfOneIntervalKeepOne() {
        assertEquals(1, Intervals.keep(new int[][] {{1, 2}, {1, 2}, {1, 2}}).value());
        assertEquals(2, Intervals.removals(new int[][] {{1, 2}, {1, 2}, {1, 2}}));
    }

    @Test
    void aNestedPairKeepsTheSmallerInterval() {
        assertEquals(1, Intervals.keep(new int[][] {{1, 10}, {2, 3}}).value());
        assertEquals(1, Intervals.removals(new int[][] {{1, 10}, {2, 3}}));
    }

    @Test
    void anEmptyListKeepsNothingAndRemovesNothing() {
        assertEquals(0, Intervals.keep(new int[][] {}).value());
        assertEquals(0, Intervals.removals(new int[][] {}));
    }

    @Test
    void theKeepingPassMatchesTheSearchOnRandomLists() {
        Random random = new Random(2103);
        for (int trial = 0; trial < 300; trial++) {
            int[][] intervals = randomIntervals(random, 1 + random.nextInt(8), 12);
            assertEquals(Intervals.bruteKeep(intervals), Intervals.keep(intervals).value(),
                    java.util.Arrays.deepToString(intervals));
        }
    }

    @Test
    void onePointStabsATouchingPair() {
        assertEquals(1, Intervals.points(new int[][] {{1, 2}, {2, 3}}).value());
        assertEquals(2, Intervals.points(new int[][] {{1, 2}, {3, 4}}).value());
    }

    @Test
    void theStabbingPassMatchesTheSearchOnRandomLists() {
        Random random = new Random(2104);
        for (int trial = 0; trial < 200; trial++) {
            int[][] intervals = randomIntervals(random, 1 + random.nextInt(6), 9);
            assertEquals(Intervals.brutePoints(intervals), Intervals.points(intervals).value(),
                    java.util.Arrays.deepToString(intervals));
        }
    }

    @Test
    void aLongListTakesOnePassPerInterval() {
        Random random = new Random(2105);
        int[][] many = randomIntervals(random, 1000, 5000);
        assertEquals(1000, Intervals.keep(many).steps());
        assertEquals(1000, Intervals.points(many).steps());
        assertTrue(Intervals.keep(many).value() >= 1);
    }

    @Test
    void aKeptListNeverClashesInsideItself() {
        Random random = new Random(2106);
        for (int trial = 0; trial < 50; trial++) {
            int[][] intervals = randomIntervals(random, 1 + random.nextInt(8), 15);
            int kept = Intervals.keep(intervals).value();
            assertEquals(kept, Intervals.bruteKeep(intervals));
            assertEquals(intervals.length - kept, Intervals.removals(intervals));
        }
    }

    private static int[][] randomIntervals(Random random, int n, int bound) {
        int[][] intervals = new int[n][2];
        for (int i = 0; i < n; i++) {
            int start = random.nextInt(bound);
            intervals[i][0] = start;
            intervals[i][1] = start + 1 + random.nextInt(bound);
        }
        return intervals;
    }
}
