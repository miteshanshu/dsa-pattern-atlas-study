package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalPairsTest {

    @Test
    void theLessonUnionCoversNinePoints() {
        int[][] lesson = {{1, 3}, {2, 6}, {8, 10}};
        assertEquals(9L, IntervalPairs.unionLength(lesson));
        assertEquals(9L, IntervalPairs.unionLengthByMarking(lesson));
    }

    @Test
    void theLessonLeavesOneFreeDay() {
        assertEquals(1L, IntervalPairs.freeDays(10, new int[][] {{1, 3}, {2, 6}, {8, 10}}));
    }

    @Test
    void overlappingIntervalsShareTheirInnerPoints() {
        assertTrue(IntervalPairs.overlaps(new int[] {1, 3}, new int[] {2, 6}));
        assertEquals(2L, IntervalPairs.sharedLength(new int[] {1, 3}, new int[] {2, 6}));
    }

    @Test
    void anEndTouchingTheOtherStartCounts() {
        assertTrue(IntervalPairs.overlaps(new int[] {2, 6}, new int[] {6, 8}));
        assertEquals(1L, IntervalPairs.sharedLength(new int[] {2, 6}, new int[] {6, 8}));
    }

    @Test
    void intervalsWithAGapDoNotOverlap() {
        assertFalse(IntervalPairs.overlaps(new int[] {2, 6}, new int[] {7, 9}));
        assertEquals(0L, IntervalPairs.sharedLength(new int[] {2, 6}, new int[] {7, 9}));
    }

    @Test
    void containmentIsBothEndsInside() {
        assertTrue(IntervalPairs.contains(new int[] {1, 10}, new int[] {2, 4}));
        assertFalse(IntervalPairs.contains(new int[] {2, 6}, new int[] {1, 3}));
        assertTrue(IntervalPairs.contains(new int[] {2, 6}, new int[] {2, 6}));
    }

    @Test
    void aSingleIntervalCoversItself() {
        assertEquals(3L, IntervalPairs.unionLength(new int[][] {{4, 6}}));
        assertEquals(1L, IntervalPairs.unionLength(new int[][] {{4, 4}}));
    }

    @Test
    void nestedIntervalsAddNothing() {
        int[][] nested = {{1, 10}, {2, 4}, {5, 6}};
        assertEquals(10L, IntervalPairs.unionLength(nested));
        assertEquals(10L, IntervalPairs.unionLengthByMarking(nested));
    }

    @Test
    void disjointIntervalsAddUp() {
        int[][] apart = {{1, 2}, {5, 6}, {9, 9}};
        assertEquals(5L, IntervalPairs.unionLength(apart));
        assertEquals(5L, IntervalPairs.unionLengthByMarking(apart));
    }

    @Test
    void noIntervalsCoverNothing() {
        assertEquals(0L, IntervalPairs.unionLength(new int[0][]));
        assertEquals(7L, IntervalPairs.freeDays(7, new int[0][]));
    }

    @Test
    void everySmallCaseAgreesWithMarking() {
        for (int mask = 0; mask < 200; mask++) {
            Random random = new Random(mask * 17 + 3);
            int n = 1 + random.nextInt(4);
            int[][] made = new int[n][];
            for (int i = 0; i < n; i++) {
                int start = 1 + random.nextInt(12);
                int end = start + random.nextInt(5);
                made[i] = new int[] {start, end};
            }
            assertEquals(IntervalPairs.unionLength(made), IntervalPairs.unionLengthByMarking(made));
        }
    }

    @Test
    void randomCasesAgreeWithMarking() {
        Random random = new Random(2201);
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(5);
            int[][] made = new int[n][];
            for (int i = 0; i < n; i++) {
                int start = 1 + random.nextInt(20);
                int end = start + random.nextInt(6);
                made[i] = new int[] {start, end};
            }
            long union = IntervalPairs.unionLength(made);
            assertEquals(union, IntervalPairs.unionLengthByMarking(made));
            assertEquals(30L - union, IntervalPairs.freeDays(30, made));
        }
    }
}
