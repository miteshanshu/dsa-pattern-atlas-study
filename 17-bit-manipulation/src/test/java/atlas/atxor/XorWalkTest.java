package atlas.atxor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class XorWalkTest {

    @Test
    void theLessonCancelsTwoPairs() {
        assertEquals(new XorStats(5, 2, 4), XorWalk.cancel(new int[] {4, 1, 2, 1, 2}));
    }

    @Test
    void oneValueNeedsNoPair() {
        assertEquals(new XorStats(1, 0, 7), XorWalk.cancel(new int[] {7}));
    }

    @Test
    void aPairCancelsToZeroWhenTheSingleValueIsZero() {
        assertEquals(new XorStats(3, 1, 0), XorWalk.cancel(new int[] {5, 5, 0}));
    }

    @Test
    void negativeValuesCancelTheSameWay() {
        assertEquals(new XorStats(3, 1, -6), XorWalk.cancel(new int[] {-6, 9, 9}));
    }

    @Test
    void countingFindsTheSameValue() {
        assertEquals(XorWalk.cancel(new int[] {4, 1, 2, 1, 2}), XorWalk.byFrequency(new int[] {4, 1, 2, 1, 2}));
    }

    @Test
    void bothPassesAgreeOnFiveHundredRandomArrays() {
        Random random = new Random(1709);
        for (int i = 0; i < 500; i++) {
            int pairs = random.nextInt(20);
            int single = 500 + random.nextInt(200);
            int[] values = new int[pairs * 2 + 1];
            for (int p = 0; p < pairs; p++) {
                int value = random.nextInt(200) - 100;
                values[p * 2] = value;
                values[p * 2 + 1] = value;
            }
            values[pairs * 2] = single;
            assertEquals(single, XorWalk.cancel(values).survivor(), "array " + i);
            assertEquals(single, XorWalk.byFrequency(values).survivor(), "array " + i);
        }
    }

    @Test
    void theOracleAgreesOnFiveHundredRandomArrays() {
        Random random = new Random(136);
        for (int i = 0; i < 500; i++) {
            int pairs = random.nextInt(10);
            int single = 500 + random.nextInt(50);
            StringBuilder written = new StringBuilder();
            for (int p = 0; p < pairs; p++) {
                int value = random.nextInt(50) - 25;
                written.append(value).append(' ').append(value).append(' ');
            }
            written.append(single);
            assertEquals(single, XorOracle.single(written.toString()), "array " + i);
        }
    }

    @Test
    void missingAndEmptyValuesAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> XorWalk.cancel(null));
        assertThrows(IllegalArgumentException.class, () -> XorWalk.cancel(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> XorWalk.byFrequency(null));
        assertThrows(IllegalArgumentException.class, () -> XorWalk.byFrequency(new int[0]));
    }

    @Test
    void aListWithNoSingleValueIsRefused() {
        assertThrows(IllegalStateException.class, () -> XorWalk.byFrequency(new int[] {3, 3}));
        assertThrows(IllegalArgumentException.class, () -> XorOracle.single(" "));
        assertThrows(IllegalArgumentException.class, () -> XorOracle.single(null));
    }
}
