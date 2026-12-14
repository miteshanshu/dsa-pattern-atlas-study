package atlas.atpref;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefWalkTest {

    @Test
    void theLessonAnswersFour() {
        assertEquals(new PrefStats(2, 1, 4), PrefWalk.andRange(5, 7));
        assertEquals(new PrefStats(2, 1, 4), PrefWalk.byMask(5, 7));
    }

    @Test
    void oneValueAnswersItself() {
        assertEquals(9, PrefWalk.andRange(9, 9).result());
        assertEquals(9, PrefWalk.byMask(9, 9).result());
    }

    @Test
    void zeroAnswersZero() {
        assertEquals(0, PrefWalk.andRange(0, 0).result());
        assertEquals(0, PrefWalk.byMask(0, 0).result());
    }

    @Test
    void aRangeAcrossAZeroBitLosesEverything() {
        assertEquals(0, PrefWalk.andRange(1, 2).result());
        assertEquals(0, PrefWalk.byMask(1, 2).result());
    }

    @Test
    void aPowerWithItsSuccessorKeepsTheHighPart() {
        assertEquals(8, PrefWalk.andRange(8, 9).result());
        assertEquals(8, PrefWalk.byMask(8, 9).result());
    }

    @Test
    void bothRoutesAgreeWithTheOracleOnFiveHundredRandomRanges() {
        Random random = new Random(1716);
        for (int i = 0; i < 500; i++) {
            int left = random.nextInt(4096);
            int right = left + random.nextInt(64);
            assertEquals(PrefOracle.andRange(left, right), PrefWalk.andRange(left, right).result(), "range " + left + " " + right);
            assertEquals(PrefOracle.andRange(left, right), PrefWalk.byMask(left, right).result(), "range " + left + " " + right);
        }
    }

    @Test
    void theSharedPartIsTheLeftShiftedBack() {
        PrefStats stats = PrefWalk.andRange(20, 23);
        assertEquals(stats.shared() << stats.steps(), stats.result());
    }

    @Test
    void theStepsAreTheNumberOfShifts() {
        assertEquals(2, PrefWalk.andRange(5, 7).steps());
        assertEquals(0, PrefWalk.andRange(5, 5).steps());
        assertEquals(3, PrefWalk.andRange(8, 15).steps());
    }

    @Test
    void negativeAndReversedRangesAreRefused() {
        assertThrows(IllegalArgumentException.class, () -> PrefWalk.andRange(-1, 5));
        assertThrows(IllegalArgumentException.class, () -> PrefWalk.andRange(5, 4));
        assertThrows(IllegalArgumentException.class, () -> PrefWalk.byMask(-1, 5));
        assertThrows(IllegalArgumentException.class, () -> PrefOracle.andRange(5, 4));
    }
}
