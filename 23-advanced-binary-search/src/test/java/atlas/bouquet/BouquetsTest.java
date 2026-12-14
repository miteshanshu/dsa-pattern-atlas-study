package atlas.bouquet;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BouquetsTest {

    private static final int[] DEMO = {1, 10, 3, 10, 2};

    @Test
    void bouquetsOnTheThirdDay() {
        assertEquals(3, Bouquets.bouquetsAt(DEMO, 3, 1));
    }

    @Test
    void bouquetsOnTheSecondDay() {
        assertEquals(2, Bouquets.bouquetsAt(DEMO, 2, 1));
    }

    @Test
    void runsOnTheThirdDay() {
        assertArrayEquals(new int[] {1, 1, 1}, Bouquets.runsAt(DEMO, 3));
    }

    @Test
    void minimumDaysForThreeSingleFlowerBouquets() {
        assertEquals(3, Bouquets.minimumDays(DEMO, 3, 1));
    }

    @Test
    void aGardenTooSmallIsRefused() {
        assertEquals(-1, Bouquets.minimumDays(DEMO, 3, 2));
    }

    @Test
    void oneBouquetOfTheWholeGarden() {
        assertEquals(12, Bouquets.minimumDays(new int[] {7, 7, 7, 7, 12, 7, 7}, 1, 7));
    }

    @Test
    void theThirdDayIsFeasibleAndTheSecondIsNot() {
        assertTrue(Bouquets.feasible(DEMO, 3, 1, 3));
        assertFalse(Bouquets.feasible(DEMO, 3, 1, 2));
    }

    @Test
    void oneFlowerPerBouquetCountsEveryOpenFlower() {
        assertEquals(5, Bouquets.bouquetsAt(DEMO, 10, 1));
    }
}
