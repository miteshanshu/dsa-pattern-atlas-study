package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MergeIntervalsTest {

    @Test
    void theLessonMergesTwo() {
        int[][] lesson = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        assertArrayEquals(new int[][] {{1, 6}, {8, 10}, {15, 18}}, MergeIntervals.merge(lesson));
        assertArrayEquals(MergeIntervals.merge(lesson), MergeIntervals.brute(lesson));
    }

    @Test
    void touchingIntervalsMerge() {
        assertArrayEquals(new int[][] {{1, 3}}, MergeIntervals.merge(new int[][] {{1, 2}, {2, 3}}));
        assertArrayEquals(new int[][] {{1, 3}}, MergeIntervals.brute(new int[][] {{1, 2}, {2, 3}}));
    }

    @Test
    void aNestedIntervalDisappears() {
        assertArrayEquals(new int[][] {{1, 4}}, MergeIntervals.merge(new int[][] {{1, 4}, {2, 3}}));
    }

    @Test
    void intervalsWithAGapStayApart() {
        assertArrayEquals(new int[][] {{1, 2}, {5, 6}}, MergeIntervals.merge(new int[][] {{1, 2}, {5, 6}}));
        assertArrayEquals(new int[][] {{1, 2}, {5, 6}}, MergeIntervals.brute(new int[][] {{1, 2}, {5, 6}}));
    }

    @Test
    void aGapOfOneStaysAPart() {
        int[][] pair = {{0, 6}, {7, 9}};
        assertArrayEquals(new int[][] {{0, 6}, {7, 9}}, MergeIntervals.merge(pair));
        assertArrayEquals(new int[][] {{0, 6}, {7, 9}}, MergeIntervals.brute(pair));
    }

    @Test
    void oneIntervalIsItself() {
        assertArrayEquals(new int[][] {{4, 9}}, MergeIntervals.merge(new int[][] {{4, 9}}));
    }

    @Test
    void noIntervalsMergeToNothing() {
        assertEquals(0, MergeIntervals.merge(new int[0][]).length);
        assertEquals(0, MergeIntervals.brute(new int[0][]).length);
    }

    @Test
    void theInputIsNotReordered() {
        int[][] intervals = {{3, 4}, {1, 2}};
        MergeIntervals.merge(intervals);
        assertEquals(3, intervals[0][0]);
        assertEquals(1, intervals[1][0]);
    }

    @Test
    void theSearchAgreesOnRandomSets() {
        Random random = new Random(2116);
        for (int trial = 0; trial < 300; trial++) {
            int[][] intervals = randomSet(random);
            assertArrayEquals(MergeIntervals.merge(intervals), MergeIntervals.brute(intervals));
        }
    }

    @Test
    void theOutputIsSortedAndDisjoint() {
        Random random = new Random(2117);
        for (int trial = 0; trial < 100; trial++) {
            int[][] merged = MergeIntervals.merge(randomSet(random));
            for (int i = 1; i < merged.length; i++) {
                assertEquals(true, merged[i][0] > merged[i - 1][1]);
            }
        }
    }

    @Test
    void insertingBeforeEverything() {
        assertArrayEquals(new int[][] {{0, 1}, {6, 9}}, MergeIntervals.insert(new int[][] {{6, 9}}, new int[] {0, 1}));
    }

    @Test
    void insertingAfterEverything() {
        assertArrayEquals(new int[][] {{1, 3}, {10, 12}}, MergeIntervals.insert(new int[][] {{1, 3}}, new int[] {10, 12}));
    }

    @Test
    void insertingIntoAGapWidensIt() {
        int[][] sorted = {{1, 3}, {6, 9}};
        assertArrayEquals(new int[][] {{1, 5}, {6, 9}}, MergeIntervals.insert(sorted, new int[] {2, 5}));
        assertArrayEquals(MergeIntervals.insert(sorted, new int[] {2, 5}),
                MergeIntervals.insertByMerge(sorted, new int[] {2, 5}));
    }

    private static int[][] randomSet(Random random) {
        int size = random.nextInt(7) + 1;
        int[][] intervals = new int[size][2];
        for (int i = 0; i < size; i++) {
            int start = random.nextInt(18);
            intervals[i][0] = start;
            intervals[i][1] = start + random.nextInt(5) + 1;
        }
        return intervals;
    }
}
