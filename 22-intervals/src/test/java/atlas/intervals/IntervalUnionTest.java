package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class IntervalUnionTest {

    private static final int[][] LESSON = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};

    @Test
    void theLessonMergesIntoThreePieces() {
        List<int[]> pieces = IntervalUnion.mergeUnion(LESSON);
        assertEquals(3, pieces.size());
        assertArrayEquals(new int[] {1, 6}, pieces.get(0));
        assertArrayEquals(new int[] {8, 10}, pieces.get(1));
        assertArrayEquals(new int[] {15, 18}, pieces.get(2));
    }

    @Test
    void theLessonLengthIsTheSumOfItsPieces() {
        assertEquals(5 + 2 + 3, IntervalUnion.unionLength(LESSON));
        assertEquals(10, IntervalUnion.unionLengthByPairing(LESSON));
    }

    @Test
    void nestedIntervalsAddNothing() {
        assertEquals(9, IntervalUnion.unionLength(new int[][] {{1, 10}, {2, 3}, {4, 5}}));
        assertEquals(1, IntervalUnion.pieceCount(new int[][] {{1, 10}, {2, 3}, {4, 5}}));
    }

    @Test
    void touchingIntervalsMergeIntoOnePiece() {
        assertEquals(4, IntervalUnion.unionLength(new int[][] {{1, 3}, {3, 5}}));
        assertEquals(1, IntervalUnion.pieceCount(new int[][] {{1, 3}, {3, 5}}));
    }

    @Test
    void apartIntervalsKeepTheirGap() {
        assertEquals(2, IntervalUnion.unionLength(new int[][] {{1, 2}, {4, 5}}));
        assertEquals(2, IntervalUnion.pieceCount(new int[][] {{1, 2}, {4, 5}}));
        List<int[]> gaps = IntervalUnion.gaps(new int[][] {{1, 2}, {4, 5}});
        assertEquals(1, gaps.size());
        assertArrayEquals(new int[] {2, 4}, gaps.get(0));
    }

    @Test
    void copiesOfOneIntervalCountOnce() {
        assertEquals(2, IntervalUnion.unionLength(new int[][] {{2, 4}, {2, 4}, {2, 4}}));
        assertEquals(1, IntervalUnion.pieceCount(new int[][] {{2, 4}, {2, 4}, {2, 4}}));
    }

    @Test
    void anEmptyListCoversNothing() {
        assertTrue(IntervalUnion.mergeUnion(new int[0][]).isEmpty());
        assertEquals(0, IntervalUnion.unionLength(new int[0][]));
        assertEquals(0, IntervalUnion.unionLengthByPairing(new int[0][]));
        assertEquals(0, IntervalUnion.pieceCount(new int[0][]));
        assertTrue(IntervalUnion.gaps(new int[0][]).isEmpty());
    }

    @Test
    void oneIntervalCoversItsOwnLength() {
        assertEquals(5, IntervalUnion.unionLength(new int[][] {{3, 8}}));
        assertEquals(5, IntervalUnion.unionLengthByPairing(new int[][] {{3, 8}}));
    }

    @Test
    void theMergedPiecesAreSortedAndDisjoint() {
        Random random = new Random(2210);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomIntervals(random);
            List<int[]> pieces = IntervalUnion.mergeUnion(cases);
            for (int j = 1; j < pieces.size(); j++) {
                assertTrue(pieces.get(j - 1)[1] < pieces.get(j)[0], java.util.Arrays.deepToString(cases));
            }
        }
    }

    @Test
    void theLengthIsTheSumOfThePieces() {
        Random random = new Random(3210);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomIntervals(random);
            int total = 0;
            for (int[] piece : IntervalUnion.mergeUnion(cases)) {
                total += piece[1] - piece[0];
            }
            assertEquals(total, IntervalUnion.unionLength(cases));
        }
    }

    @Test
    void thePairingReadingAgreesWithTheMerge() {
        Random random = new Random(4210);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomIntervals(random);
            assertEquals(IntervalUnion.unionLength(cases), IntervalUnion.unionLengthByPairing(cases),
                    java.util.Arrays.deepToString(cases));
        }
    }

    @Test
    void theLengthNeverExceedsTheSumOfTheLengths() {
        Random random = new Random(5210);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomIntervals(random);
            int sum = 0;
            for (int[] interval : cases) {
                sum += interval[1] - interval[0];
            }
            assertTrue(IntervalUnion.unionLength(cases) <= sum);
        }
    }

    @Test
    void aLongIntervalSwallowsTheShortOnes() {
        int[][] cases = {{0, 100}, {10, 20}, {30, 40}, {99, 101}};
        assertEquals(1, IntervalUnion.pieceCount(cases));
        assertEquals(101, IntervalUnion.unionLength(cases));
        assertEquals(101, IntervalUnion.unionLengthByPairing(cases));
    }

    @Test
    void theGapsAddUpToTheSpanMinusTheLength() {
        Random random = new Random(6210);
        for (int i = 0; i < 200; i++) {
            int[][] cases = randomIntervals(random);
            List<int[]> pieces = IntervalUnion.mergeUnion(cases);
            if (pieces.size() < 2) {
                continue;
            }
            int gaps = 0;
            for (int[] gap : IntervalUnion.gaps(cases)) {
                gaps += gap[1] - gap[0];
            }
            int span = pieces.get(pieces.size() - 1)[1] - pieces.get(0)[0];
            assertEquals(span, IntervalUnion.unionLength(cases) + gaps);
        }
    }

    private static int[][] randomIntervals(Random random) {
        int count = random.nextInt(5);
        int[][] intervals = new int[count][];
        for (int i = 0; i < count; i++) {
            int start = random.nextInt(10);
            intervals[i] = new int[] {start, start + random.nextInt(4)};
        }
        return intervals;
    }
}
