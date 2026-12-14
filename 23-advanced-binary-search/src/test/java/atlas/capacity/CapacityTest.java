package atlas.capacity;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapacityTest {

    private static final int[] TEN = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

    @Test
    void daysForTheDemoWeights() {
        assertEquals(5, Capacity.daysNeeded(TEN, 15));
    }

    @Test
    void aCapacityBelowOneIsRefused() {
        assertEquals(-1, Capacity.daysNeeded(TEN, 0));
    }

    @Test
    void capacityForFiveDays() {
        assertEquals(15, Capacity.minimiseCapacity(TEN, 5));
    }

    @Test
    void capacityForFourDays() {
        assertEquals(17, Capacity.minimiseCapacity(TEN, 4));
    }

    @Test
    void loadsForTheDemoWeights() {
        assertArrayEquals(new int[] {15, 13, 8, 9, 10}, Capacity.loadsEach(TEN, 15));
    }

    @Test
    void aPackageHeavierThanTheCapacityHasNoDays() {
        assertEquals(-1, Capacity.daysNeeded(TEN, 9));
        assertNull(Capacity.loadsEach(TEN, 9));
    }

    @Test
    void feasibilityReadsBothSidesOfTheAnswer() {
        assertTrue(Capacity.feasible(TEN, 5, 15));
        assertFalse(Capacity.feasible(TEN, 5, 14));
    }

    @Test
    void onePackageOneDay() {
        assertEquals(7, Capacity.minimiseCapacity(new int[] {7}, 1));
        assertEquals(-1, Capacity.minimiseCapacity(TEN, 11));
    }
}
