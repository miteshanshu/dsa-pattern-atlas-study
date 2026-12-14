package atlas.rate;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatesTest {

    @Test
    void hoursForTheDemoPiles() {
        assertEquals(6, Rates.hoursNeeded(new int[] {4, 9, 5, 12}, 6));
    }

    @Test
    void aRateBelowOneIsRefused() {
        assertEquals(-1, Rates.hoursNeeded(new int[] {4, 9, 5, 12}, 0));
    }

    @Test
    void rateForSixHours() {
        assertEquals(6, Rates.minimiseRate(new int[] {4, 9, 5, 12}, 6));
    }

    @Test
    void rateForFiveHours() {
        assertEquals(9, Rates.minimiseRate(new int[] {4, 9, 5, 12}, 5));
    }

    @Test
    void hoursEachForTheDemoPiles() {
        assertArrayEquals(new long[] {1, 2, 1, 2}, Rates.hoursEach(new int[] {4, 9, 5, 12}, 6));
    }

    @Test
    void fewerHoursThanPilesHasNoRate() {
        assertEquals(-1, Rates.minimiseRate(new int[] {4, 9, 5, 12}, 3));
    }

    @Test
    void feasibilityReadsBothSidesOfTheAnswer() {
        assertTrue(Rates.feasible(new int[] {4, 9, 5, 12}, 6, 6));
        assertFalse(Rates.feasible(new int[] {4, 9, 5, 12}, 6, 5));
    }

    @Test
    void onePileOneHour() {
        assertEquals(7, Rates.minimiseRate(new int[] {7}, 1));
    }
}
