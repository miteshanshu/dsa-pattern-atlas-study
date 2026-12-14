package atlas.rate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatesPracticeTest {

    @Test
    void q875FirstOfficialExample() {
        assertEquals(4, Q875.minEatingSpeed(new int[] {3, 6, 7, 11}, 8));
    }

    @Test
    void q875SecondOfficialExample() {
        assertEquals(30, Q875.minEatingSpeed(new int[] {30, 11, 23, 4, 20}, 5));
    }

    @Test
    void q875WithFewerHoursThanPiles() {
        assertEquals(-1, Q875.minEatingSpeed(new int[] {3, 6, 7, 11}, 3));
    }

    @Test
    void q2594FirstOfficialExample() {
        assertEquals(16, Q2594.repairCars(new int[] {4, 2, 3, 1}, 10));
    }

    @Test
    void q2594SecondOfficialExample() {
        assertEquals(16, Q2594.repairCars(new int[] {5, 1, 8}, 6));
    }
}
