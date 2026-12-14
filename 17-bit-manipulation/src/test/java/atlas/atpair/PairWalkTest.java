package atlas.atpair;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PairWalkTest {

    @Test
    void theLessonSplitsIntoThreeAndFour() {
        assertEquals(new PairStats(6, 1, 3, 4), PairWalk.split(new int[] {1, 2, 3, 2, 1, 4}));
    }

    @Test
    void thePartitionBitIsTheLowestBitOfTheXor() {
        assertEquals(1, PairWalk.split(new int[] {3, 3, 4, 4, 5, 6}).partitionBit());
        assertEquals(2, PairWalk.split(new int[] {1, 1, 2, 2, 4, 6}).partitionBit());
        assertEquals(1, PairWalk.split(new int[] {1, 1, 2, 2, 3, 4}).partitionBit());
    }

    @Test
    void thePairIsReportedLowThenHigh() {
        PairStats stats = PairWalk.split(new int[] {9, 2, 9, 2, 7, 3});
        assertEquals(3, stats.low());
        assertEquals(7, stats.high());
    }

    @Test
    void negativeValuesSplitTheSameWay() {
        assertEquals(new PairStats(4, 2, -6, 4), PairWalk.split(new int[] {-6, 1, 1, 4}));
    }

    @Test
    void countingReachesTheSamePair() {
        assertEquals(PairWalk.split(new int[] {1, 2, 3, 2, 1, 4}), PairWalk.byCounting(new int[] {1, 2, 3, 2, 1, 4}));
    }

    @Test
    void bothRoutesAgreeOnFiveHundredRandomArrays() {
        Random random = new Random(1710);
        for (int i = 0; i < 500; i++) {
            int pairs = random.nextInt(20);
            int first = 500 + random.nextInt(200);
            int second = 800 + random.nextInt(200);
            int[] values = new int[pairs * 2 + 2];
            for (int p = 0; p < pairs; p++) {
                int value = random.nextInt(200) - 100;
                values[p * 2] = value;
                values[p * 2 + 1] = value;
            }
            values[pairs * 2] = first;
            values[pairs * 2 + 1] = second;
            PairStats split = PairWalk.split(values);
            assertEquals(first, split.low(), "array " + i);
            assertEquals(second, split.high(), "array " + i);
            assertEquals(split, PairWalk.byCounting(values), "array " + i);
        }
    }

    @Test
    void theOracleAgreesOnFiveHundredRandomArrays() {
        Random random = new Random(260);
        for (int i = 0; i < 500; i++) {
            int pairs = random.nextInt(10);
            int first = 500 + random.nextInt(50);
            int second = 800 + random.nextInt(50);
            StringBuilder written = new StringBuilder();
            for (int p = 0; p < pairs; p++) {
                int value = random.nextInt(50) - 25;
                written.append(value).append(' ').append(value).append(' ');
            }
            written.append(first).append(' ').append(second);
            assertEquals(first, PairOracle.pair(written.toString()).low(), "array " + i);
            assertEquals(second, PairOracle.pair(written.toString()).high(), "array " + i);
        }
    }

    @Test
    void missingAndEmptyValuesAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> PairWalk.split(null));
        assertThrows(IllegalArgumentException.class, () -> PairWalk.split(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> PairWalk.byCounting(null));
        assertThrows(IllegalArgumentException.class, () -> PairWalk.byCounting(new int[0]));
    }

    @Test
    void arraysWithTheWrongNumberOfSinglesAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> PairWalk.split(new int[] {1, 1}));
        assertThrows(IllegalArgumentException.class, () -> PairWalk.byCounting(new int[] {1, 1}));
        assertThrows(IllegalArgumentException.class, () -> PairWalk.byCounting(new int[] {1, 2, 3}));
        assertThrows(IllegalArgumentException.class, () -> PairOracle.pair(" "));
    }
}
