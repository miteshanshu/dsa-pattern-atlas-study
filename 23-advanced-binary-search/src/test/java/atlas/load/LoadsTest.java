package atlas.load;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LoadsTest {

    @Test
    void groupsCountedForTheDemoShelf() {
        assertEquals(3, Loads.containersNeeded(new int[] {10, 20, 30, 40, 50}, 60));
    }

    @Test
    void anItemHeavierThanTheLimitIsRefused() {
        assertEquals(-1, Loads.containersNeeded(new int[] {10, 20, 30, 40, 50}, 9));
    }

    @Test
    void threeReadersOverTheDemoShelf() {
        assertEquals(60, Loads.minimiseMaximumLoad(new int[] {10, 20, 30, 40, 50}, 3));
    }

    @Test
    void twoReadersOverTheDemoShelf() {
        assertEquals(90, Loads.minimiseMaximumLoad(new int[] {10, 20, 30, 40, 50}, 2));
    }

    @Test
    void oneBookOneReader() {
        assertEquals(7, Loads.minimiseMaximumLoad(new int[] {7}, 1));
    }

    @Test
    void moreReadersThanBooksHasNoAllocation() {
        assertEquals(-1, Loads.minimiseMaximumLoad(new int[] {1, 2, 3}, 4));
    }

    @Test
    void feasibilityIsTheCountAtTheLimit() {
        assertTrue(Loads.feasible(new int[] {10, 20, 30, 40, 50}, 3, 60));
        assertFalse(Loads.feasible(new int[] {10, 20, 30, 40, 50}, 2, 60));
        assertFalse(Loads.feasible(new int[] {10, 20, 30, 40, 50}, 3, 9));
    }
}
