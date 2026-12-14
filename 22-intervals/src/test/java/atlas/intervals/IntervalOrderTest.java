package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalOrderTest {

    @Test
    void theLessonSortsTwoWays() {
        int[][] lesson = {{3, 5}, {1, 4}, {6, 8}, {2, 2}};
        assertArrayEquals(new int[][] {{1, 4}, {2, 2}, {3, 5}, {6, 8}}, IntervalOrder.sortedByStart(lesson));
        assertArrayEquals(new int[][] {{2, 2}, {1, 4}, {3, 5}, {6, 8}}, IntervalOrder.sortedByEnd(lesson));
    }

    @Test
    void theLessonKeepsThreeIntervals() {
        int[][] lesson = {{3, 5}, {1, 4}, {6, 8}, {2, 2}};
        assertEquals(3, IntervalOrder.maxDisjoint(lesson));
        assertEquals(3, IntervalOrder.brute(lesson));
    }

    @Test
    void theLessonHasOneTouchingPair() {
        assertEquals(1, IntervalOrder.adjacentOverlaps(new int[][] {{3, 5}, {1, 4}, {6, 8}, {2, 2}}));
    }

    @Test
    void intervalsApartAreAllKept() {
        int[][] apart = {{1, 2}, {4, 5}, {7, 8}};
        assertEquals(3, IntervalOrder.maxDisjoint(apart));
        assertEquals(3, IntervalOrder.brute(apart));
        assertEquals(0, IntervalOrder.adjacentOverlaps(apart));
    }

    @Test
    void identicalIntervalsKeepOne() {
        int[][] same = {{1, 3}, {1, 3}, {1, 3}};
        assertEquals(1, IntervalOrder.maxDisjoint(same));
        assertEquals(1, IntervalOrder.brute(same));
        assertEquals(2, IntervalOrder.adjacentOverlaps(same));
    }

    @Test
    void aContainingIntervalLeavesTheInsideOne() {
        int[][] nested = {{1, 10}, {2, 3}, {4, 5}};
        assertEquals(2, IntervalOrder.maxDisjoint(nested));
        assertEquals(2, IntervalOrder.brute(nested));
    }

    @Test
    void noIntervalsKeepNothing() {
        assertEquals(0, IntervalOrder.maxDisjoint(new int[0][]));
        assertEquals(0, IntervalOrder.brute(new int[0][]));
    }

    @Test
    void aSingleIntervalIsKept() {
        assertEquals(1, IntervalOrder.maxDisjoint(new int[][] {{4, 4}}));
        assertEquals(0, IntervalOrder.adjacentOverlaps(new int[][] {{4, 4}}));
    }

    @Test
    void theSortLeavesTheInputAlone() {
        int[][] original = {{3, 5}, {1, 4}};
        IntervalOrder.sortedByStart(original);
        IntervalOrder.sortedByEnd(original);
        assertArrayEquals(new int[][] {{3, 5}, {1, 4}}, original);
    }

    @Test
    void tiesAreBrokenOnTheOtherEnd() {
        int[][] tied = {{2, 5}, {2, 3}, {2, 4}};
        assertArrayEquals(new int[][] {{2, 3}, {2, 4}, {2, 5}}, IntervalOrder.sortedByStart(tied));
        assertArrayEquals(new int[][] {{2, 3}, {2, 4}, {2, 5}}, IntervalOrder.sortedByEnd(tied));
    }

    @Test
    void everySmallCaseAgreesWithTheSearch() {
        for (int mask = 0; mask < 200; mask++) {
            Random random = new Random(mask * 19 + 5);
            int n = 1 + random.nextInt(6);
            int[][] made = new int[n][];
            for (int i = 0; i < n; i++) {
                int start = 1 + random.nextInt(10);
                made[i] = new int[] {start, start + random.nextInt(4)};
            }
            assertEquals(IntervalOrder.maxDisjoint(made), IntervalOrder.brute(made));
        }
    }

    @Test
    void randomCasesAgreeWithTheSearch() {
        Random random = new Random(2202);
        for (int trial = 0; trial < 200; trial++) {
            int n = 1 + random.nextInt(7);
            int[][] made = new int[n][];
            for (int i = 0; i < n; i++) {
                int start = 1 + random.nextInt(15);
                made[i] = new int[] {start, start + random.nextInt(5)};
            }
            assertEquals(IntervalOrder.maxDisjoint(made), IntervalOrder.brute(made));
        }
    }
}
