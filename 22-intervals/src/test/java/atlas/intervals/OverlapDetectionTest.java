package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class OverlapDetectionTest {

    @Test
    void theLessonHasOverlap() {
        int[][] lesson = {{0, 30}, {5, 10}, {15, 20}};
        assertTrue(OverlapDetection.anyOverlap(lesson));
        assertEquals(2, OverlapDetection.conflictingPairs(lesson));
        assertEquals(2, OverlapDetection.maxConcurrent(lesson));
    }

    @Test
    void apartIntervalsHaveNoOverlap() {
        int[][] apart = {{7, 10}, {2, 4}};
        assertFalse(OverlapDetection.anyOverlap(apart));
        assertEquals(0, OverlapDetection.conflictingPairs(apart));
        assertEquals(1, OverlapDetection.maxConcurrent(apart));
    }

    @Test
    void touchingIntervalsShareAPoint() {
        int[][] touching = {{1, 5}, {5, 8}};
        assertTrue(OverlapDetection.anyOverlap(touching));
        assertEquals(1, OverlapDetection.conflictingPairs(touching));
        assertEquals(2, OverlapDetection.maxConcurrent(touching));
    }

    @Test
    void threeCopiesShareEveryPoint() {
        int[][] same = {{1, 3}, {1, 3}, {1, 3}};
        assertEquals(3, OverlapDetection.conflictingPairs(same));
        assertEquals(3, OverlapDetection.maxConcurrent(same));
    }

    @Test
    void nestedIntervalsHaveOverlap() {
        int[][] nested = {{1, 10}, {2, 3}};
        assertTrue(OverlapDetection.anyOverlap(nested));
        assertEquals(1, OverlapDetection.conflictingPairs(nested));
        assertEquals(2, OverlapDetection.maxConcurrent(nested));
    }

    @Test
    void anEmptyListHasNoOverlap() {
        assertFalse(OverlapDetection.anyOverlap(new int[][] {}));
        assertEquals(0, OverlapDetection.conflictingPairs(new int[][] {}));
        assertEquals(0, OverlapDetection.maxConcurrent(new int[][] {}));
    }

    @Test
    void oneIntervalIsItsOwnDepth() {
        assertFalse(OverlapDetection.anyOverlap(new int[][] {{2, 3}}));
        assertEquals(1, OverlapDetection.maxConcurrent(new int[][] {{2, 3}}));
    }

    @Test
    void theDepthAgreesWithCountingEveryPoint() {
        Random random = new Random(2206);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomCases(random);
            assertEquals(OverlapDetection.maxConcurrentByPoint(cases), OverlapDetection.maxConcurrent(cases));
        }
    }

    @Test
    void anyOverlapAgreesWithThePairCount() {
        Random random = new Random(2207);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomCases(random);
            assertEquals(OverlapDetection.conflictingPairs(cases) > 0, OverlapDetection.anyOverlap(cases));
        }
    }

    @Test
    void theSlotTotalsCountEachInterval() {
        assertEquals(5, OverlapDetection.slotTotals(new int[][] {{1, 3}, {2, 5}}, 1, 5).length);
        int[] totals = OverlapDetection.slotTotals(new int[][] {{1, 3}, {2, 5}}, 1, 5);
        assertEquals(1, totals[0]);
        assertEquals(2, totals[1]);
        assertEquals(2, totals[2]);
        assertEquals(1, totals[3]);
        assertEquals(1, totals[4]);
    }

    @Test
    void theSlotTotalsAgreeWithCountingEachSlot() {
        Random random = new Random(2208);
        for (int i = 0; i < 100; i++) {
            int[][] cases = randomCases(random);
            int[] totals = OverlapDetection.slotTotals(cases, 0, 12);
            for (int slot = 0; slot <= 12; slot++) {
                int expected = 0;
                for (int[] interval : cases) {
                    if (interval[0] <= slot && slot <= interval[1]) {
                        expected++;
                    }
                }
                assertEquals(expected, totals[slot]);
            }
        }
    }

    @Test
    void theInputListIsLeftAlone() {
        int[][] lesson = {{0, 30}, {5, 10}};
        int[][] copy = {{0, 30}, {5, 10}};
        OverlapDetection.anyOverlap(lesson);
        assertEquals(copy[0][0], lesson[0][0]);
        assertEquals(copy[0][1], lesson[0][1]);
        assertEquals(copy[1][0], lesson[1][0]);
        assertEquals(copy[1][1], lesson[1][1]);
    }

    @Test
    void theSortedTestAgreesOnEveryTriple() {
        int[][] pool = {{0, 1}, {1, 2}, {2, 3}, {0, 3}, {4, 6}};
        for (int i = 0; i < pool.length; i++) {
            for (int j = 0; j < pool.length; j++) {
                for (int k = 0; k < pool.length; k++) {
                    int[][] cases = {pool[i], pool[j], pool[k]};
                    assertEquals(OverlapDetection.conflictingPairs(cases) > 0, OverlapDetection.anyOverlap(cases));
                    assertEquals(OverlapDetection.maxConcurrentByPoint(cases), OverlapDetection.maxConcurrent(cases));
                }
            }
        }
    }

    private static int[][] randomCases(Random random) {
        int count = 1 + random.nextInt(5);
        int[][] cases = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(10);
            cases[i] = new int[] {start, start + 1 + random.nextInt(3)};
        }
        return cases;
    }
}
