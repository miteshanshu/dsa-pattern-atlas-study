package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalInsertTest {

    @Test
    void theFirstOfficialInsert() {
        assertArrayEquals(new int[][] {{1, 5}, {6, 9}},
                IntervalInsert.insert(new int[][] {{1, 3}, {6, 9}}, new int[] {2, 5}));
    }

    @Test
    void theSecondOfficialInsert() {
        int[][] merged = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        assertArrayEquals(new int[][] {{1, 2}, {3, 10}, {12, 16}}, IntervalInsert.insert(merged, new int[] {4, 8}));
    }

    @Test
    void aTouchingIntervalJoins() {
        assertArrayEquals(new int[][] {{1, 5}},
                IntervalInsert.insert(new int[][] {{1, 2}, {4, 5}}, new int[] {2, 4}));
    }

    @Test
    void anIntervalInsideOnePieceChangesNothing() {
        assertArrayEquals(new int[][] {{1, 10}},
                IntervalInsert.insert(new int[][] {{1, 10}}, new int[] {4, 5}));
    }

    @Test
    void anIntervalBeforeEverythingGoesFirst() {
        assertArrayEquals(new int[][] {{1, 2}, {5, 6}, {8, 9}},
                IntervalInsert.insert(new int[][] {{5, 6}, {8, 9}}, new int[] {1, 2}));
    }

    @Test
    void anIntervalAfterEverythingGoesLast() {
        assertArrayEquals(new int[][] {{1, 2}, {5, 6}},
                IntervalInsert.insert(new int[][] {{1, 2}}, new int[] {5, 6}));
    }

    @Test
    void anIntervalJustPastAPieceStaysApart() {
        assertArrayEquals(new int[][] {{1, 2}, {4, 5}},
                IntervalInsert.insert(new int[][] {{1, 2}}, new int[] {4, 5}));
    }

    @Test
    void theEmptyListTakesTheInterval() {
        assertArrayEquals(new int[][] {{7, 8}}, IntervalInsert.insert(new int[][] {}, new int[] {7, 8}));
        assertArrayEquals(new int[][] {{7, 8}},
                IntervalInsert.insertByAppendAndMerge(new int[][] {}, new int[] {7, 8}));
    }

    @Test
    void theAppendReadingAgreesOnTheOfficialCases() {
        int[][] first = {{1, 3}, {6, 9}};
        assertArrayEquals(IntervalInsert.insert(first, new int[] {2, 5}),
                IntervalInsert.insertByAppendAndMerge(first, new int[] {2, 5}));
        int[][] second = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        assertArrayEquals(IntervalInsert.insert(second, new int[] {4, 8}),
                IntervalInsert.insertByAppendAndMerge(second, new int[] {4, 8}));
    }

    @Test
    void thePiecesCountAfterTheInsert() {
        int[][] merged = {{1, 2}, {3, 5}, {6, 7}, {8, 10}, {12, 16}};
        assertEquals(3, IntervalInsert.piecesAfterInsert(merged, new int[] {4, 8}));
    }

    @Test
    void theInputListIsLeftAlone() {
        int[][] merged = {{1, 3}, {6, 9}};
        int[][] copy = {{1, 3}, {6, 9}};
        IntervalInsert.insert(merged, new int[] {2, 5});
        assertArrayEquals(copy, merged);
    }

    @Test
    void twoHundredRandomInsertsAgree() {
        Random random = new Random(2204);
        for (int i = 0; i < 200; i++) {
            int[][] merged = IntervalMerge.merge(randomCases(random));
            int[] added = randomInterval(random);
            assertArrayEquals(IntervalInsert.insertByAppendAndMerge(merged, added),
                    IntervalInsert.insert(merged, added));
        }
    }

    @Test
    void theRunsOfConsecutiveValues() {
        assertArrayEquals(new int[][] {{0, 2}, {4, 5}, {7, 7}},
                IntervalInsert.runsOf(new int[] {0, 1, 2, 4, 5, 7}));
        assertEquals(0, IntervalInsert.runsOf(new int[] {}).length);
        assertArrayEquals(new int[][] {{5, 5}}, IntervalInsert.runsOf(new int[] {5}));
    }

    @Test
    void theRunLabelsUseTheArrow() {
        assertArrayEquals(new String[] {"0->2", "4->5", "7"},
                IntervalInsert.runLabels(new int[] {0, 1, 2, 4, 5, 7}));
        assertArrayEquals(new String[] {"5"}, IntervalInsert.runLabels(new int[] {5}));
    }

    private static int[] randomInterval(Random random) {
        int start = random.nextInt(10);
        return new int[] {start, start + random.nextInt(4)};
    }

    private static int[][] randomCases(Random random) {
        int count = 1 + random.nextInt(5);
        int[][] cases = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(12);
            cases[i] = new int[] {start, start + random.nextInt(4)};
        }
        return cases;
    }
}
