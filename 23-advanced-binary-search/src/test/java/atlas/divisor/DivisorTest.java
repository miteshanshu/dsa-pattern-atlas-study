package atlas.divisor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DivisorTest {

    private static final int[] DEMO = {1, 2, 5, 9};

    @Test
    void sumAtOneIsTheWholeArray() {
        assertEquals(17, Divisor.sumWithDivisor(DEMO, 1));
    }

    @Test
    void sumAtFourRoundsEachElementUp() {
        assertEquals(7, Divisor.sumWithDivisor(DEMO, 4));
    }

    @Test
    void sumAtFiveIsTheThreshold() {
        assertEquals(5, Divisor.sumWithDivisor(DEMO, 5));
    }

    @Test
    void smallestDivisorForTheThresholdOfSix() {
        assertEquals(5, Divisor.smallestDivisor(DEMO, 6));
    }

    @Test
    void aThresholdBelowTheCountIsRefused() {
        assertEquals(-1, Divisor.smallestDivisor(DEMO, 3));
    }

    @Test
    void oneElementCanUseTheSmallestDivisor() {
        assertEquals(1, Divisor.smallestDivisor(new int[] {7}, 7));
    }

    @Test
    void fourIsTooSmallAndFiveFits() {
        assertFalse(Divisor.feasible(DEMO, 6, 4));
        assertTrue(Divisor.feasible(DEMO, 6, 5));
    }

    @Test
    void theLargestElementAlwaysFits() {
        assertEquals(44, Divisor.smallestDivisor(new int[] {44, 22, 33, 11, 1}, 5));
    }
}
