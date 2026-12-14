package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class NonOverlapTest {

    @Test
    void theLessonRemovesOne() {
        int[][] lesson = {{1, 2}, {2, 3}, {3, 4}, {1, 3}};
        assertEquals(1, NonOverlap.erase(lesson));
        assertEquals(1, NonOverlap.eraseByStart(lesson));
        assertEquals(1, NonOverlap.brute(lesson));
        assertEquals(3, NonOverlap.keep(lesson));
    }

    @Test
    void threeCopiesRemoveTwo() {
        int[][] same = {{1, 2}, {1, 2}, {1, 2}};
        assertEquals(2, NonOverlap.erase(same));
        assertEquals(2, NonOverlap.eraseByStart(same));
        assertEquals(2, NonOverlap.brute(same));
    }

    @Test
    void touchingIntervalsDoNotOverlap() {
        int[][] touching = {{1, 2}, {2, 3}};
        assertEquals(0, NonOverlap.erase(touching));
        assertEquals(0, NonOverlap.eraseByStart(touching));
        assertEquals(0, NonOverlap.brute(touching));
    }

    @Test
    void aNestedIntervalCostsOneRemoval() {
        int[][] nested = {{1, 10}, {2, 3}, {4, 5}, {6, 7}};
        assertEquals(1, NonOverlap.erase(nested));
        assertEquals(1, NonOverlap.eraseByStart(nested));
        assertEquals(1, NonOverlap.brute(nested));
    }

    @Test
    void oneIntervalRemovesNothing() {
        assertEquals(0, NonOverlap.erase(new int[][] {{5, 9}}));
        assertEquals(1, NonOverlap.keep(new int[][] {{5, 9}}));
    }

    @Test
    void noIntervalsRemoveNothing() {
        assertEquals(0, NonOverlap.erase(new int[0][]));
        assertEquals(0, NonOverlap.keep(new int[0][]));
        assertEquals(0, NonOverlap.eraseByStart(new int[0][]));
    }

    @Test
    void disjointIntervalsRemoveNothing() {
        int[][] disjoint = {{1, 2}, {3, 4}, {5, 6}, {7, 8}};
        assertEquals(0, NonOverlap.erase(disjoint));
        assertEquals(4, NonOverlap.keep(disjoint));
    }

    @Test
    void allOverlappingOnePointRemoveAll() {
        int[][] stack = {{1, 5}, {2, 5}, {3, 5}, {4, 5}};
        assertEquals(3, NonOverlap.erase(stack));
        assertEquals(1, NonOverlap.keep(stack));
        assertEquals(3, NonOverlap.brute(stack));
    }

    @Test
    void theStartReadingAgreesOnRandomSets() {
        Random random = new Random(2115);
        for (int trial = 0; trial < 300; trial++) {
            int[][] intervals = randomSet(random);
            assertEquals(NonOverlap.erase(intervals), NonOverlap.eraseByStart(intervals));
        }
    }

    @Test
    void theSearchAgreesOnRandomSets() {
        Random random = new Random(2116);
        for (int trial = 0; trial < 300; trial++) {
            int[][] intervals = randomSet(random);
            assertEquals(NonOverlap.erase(intervals), NonOverlap.brute(intervals));
        }
    }

    @Test
    void keepingPlusRemovingIsTheInputSize() {
        Random random = new Random(2117);
        for (int trial = 0; trial < 100; trial++) {
            int[][] intervals = randomSet(random);
            assertEquals(intervals.length, NonOverlap.erase(intervals) + NonOverlap.keep(intervals));
        }
    }

    @Test
    void theInputIsNotReordered() {
        int[][] intervals = {{3, 4}, {1, 2}, {2, 3}};
        int[][] copy = {{3, 4}, {1, 2}, {2, 3}};
        NonOverlap.erase(intervals);
        NonOverlap.eraseByStart(intervals);
        for (int i = 0; i < copy.length; i++) {
            assertEquals(copy[i][0], intervals[i][0]);
            assertEquals(copy[i][1], intervals[i][1]);
        }
    }

    @Test
    void aHundredIntervalsStayConsistent() {
        Random random = new Random(2118);
        int[][] hundred = new int[100][2];
        int cursor = 0;
        for (int i = 0; i < 100; i++) {
            cursor += random.nextInt(3) + 1;
            hundred[i][0] = cursor;
            hundred[i][1] = cursor + random.nextInt(4) + 1;
        }
        int removed = NonOverlap.erase(hundred);
        assertEquals(removed, NonOverlap.eraseByStart(hundred));
        assertTrue(removed >= 0 && removed < hundred.length);
    }

    private static int[][] randomSet(Random random) {
        int size = random.nextInt(7) + 1;
        int[][] intervals = new int[size][2];
        for (int i = 0; i < size; i++) {
            int start = random.nextInt(20);
            intervals[i][0] = start;
            intervals[i][1] = start + random.nextInt(6) + 1;
        }
        return intervals;
    }
}
