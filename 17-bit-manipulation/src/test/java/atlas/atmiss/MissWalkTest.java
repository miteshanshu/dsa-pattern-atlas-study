package atlas.atmiss;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MissWalkTest {

    @Test
    void theLessonFindsTwo() {
        assertEquals(new MissStats(7, 2, 2), MissWalk.byXor(new int[] {3, 0, 1}));
    }

    @Test
    void oneSlotWithZeroIsMissingOne() {
        assertEquals(new MissStats(3, 1, 1), MissWalk.byXor(new int[] {0}));
    }

    @Test
    void oneSlotWithOneIsMissingZero() {
        assertEquals(new MissStats(3, 0, 0), MissWalk.byXor(new int[] {1}));
    }

    @Test
    void theHighestValueCanBeTheOneAbsent() {
        assertEquals(4, MissWalk.byXor(new int[] {0, 1, 2, 3}).missing());
        assertEquals(4, MissWalk.bySum(new int[] {0, 1, 2, 3}).missing());
    }

    @Test
    void bothRoutesAgreeOnEveryArrayUpToSixtySlots() {
        Random random = new Random(1711);
        for (int length = 1; length <= 60; length++) {
            int absent = random.nextInt(length + 1);
            int[] values = new int[length];
            int next = 0;
            for (int i = 0; i < length; i++) {
                if (next == absent) {
                    next++;
                }
                values[i] = next++;
            }
            assertEquals(absent, MissWalk.byXor(values).missing(), "length " + length);
            assertEquals(absent, MissWalk.bySum(values).missing(), "length " + length);
            assertEquals(MissWalk.byXor(values), MissWalk.bySum(values), "length " + length);
        }
    }

    @Test
    void theFoldIsTheMissingValue() {
        assertEquals(2, MissWalk.byXor(new int[] {3, 0, 1}).fold());
        assertEquals(MissWalk.byXor(new int[] {3, 0, 1}).missing(), MissWalk.byXor(new int[] {3, 0, 1}).fold());
    }

    @Test
    void theStepsAreTwoLengthsPlusOne() {
        assertEquals(7, MissWalk.byXor(new int[] {3, 0, 1}).steps());
        assertEquals(11, MissWalk.byXor(new int[] {0, 1, 2, 3, 4}).steps());
    }

    @Test
    void theOracleAgreesOnFiveHundredRandomArrays() {
        Random random = new Random(268);
        for (int i = 0; i < 500; i++) {
            int length = random.nextInt(30) + 1;
            int absent = random.nextInt(length + 1);
            int[] values = new int[length];
            StringBuilder written = new StringBuilder();
            int next = 0;
            for (int j = 0; j < length; j++) {
                if (next == absent) {
                    next++;
                }
                values[j] = next;
                written.append(next).append(' ');
                next++;
            }
            assertEquals(absent, MissOracle.missing(written.toString().trim()), "array " + i);
            assertEquals(absent, MissWalk.byXor(values).missing(), "array " + i);
        }
    }

    @Test
    void missingEmptyAndOutOfRangeValuesAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> MissWalk.byXor(null));
        assertThrows(IllegalArgumentException.class, () -> MissWalk.byXor(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> MissWalk.bySum(null));
        assertThrows(IllegalArgumentException.class, () -> MissWalk.byXor(new int[] {0, 3}));
        assertThrows(IllegalArgumentException.class, () -> MissWalk.byXor(new int[] {-1, 1}));
        assertThrows(IllegalArgumentException.class, () -> MissOracle.missing(" "));
    }
}
