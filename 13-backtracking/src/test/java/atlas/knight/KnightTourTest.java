package atlas.knight;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class KnightTourTest {
    @Test
    void lessonCounts() {
        KnightTour.Result fourPlain = KnightTour.search(4, 0, 0, false);
        assertFalse(fourPlain.exists());
        assertEquals(2223, fourPlain.calls());
        assertEquals(2222, fourPlain.placements());
        assertEquals(2222, fourPlain.deadEnds());
        assertEquals(15, fourPlain.depth());
        KnightTour.Result fourOrdered = KnightTour.search(4, 0, 0, true);
        assertFalse(fourOrdered.exists());
        assertEquals(2223, fourOrdered.calls());
        assertEquals(15, fourOrdered.depth());
        KnightTour.Result fivePlain = KnightTour.search(5, 0, 0, false);
        assertTrue(fivePlain.exists());
        assertEquals(8840, fivePlain.calls());
        assertEquals(8839, fivePlain.placements());
        assertEquals(8815, fivePlain.deadEnds());
        assertEquals(25, fivePlain.depth());
        KnightTour.Result fiveOrdered = KnightTour.search(5, 0, 0, true);
        assertTrue(fiveOrdered.exists());
        assertEquals(25, fiveOrdered.calls());
        assertEquals(24, fiveOrdered.placements());
        assertEquals(0, fiveOrdered.deadEnds());
        assertEquals(25, fiveOrdered.depth());
    }

    @Test
    void theOrderedWalkIsStillATour() {
        int[] order = KnightTour.tour(5, 0, 0);
        assertTrue(KnightTour.isTour(order, 5, 0, 0));
        assertTrue(KnightTour.isTour(KnightTour.tour(6, 0, 0), 6, 0, 0));
        int[] broken = order.clone();
        broken[0] = broken[1];
        assertFalse(KnightTour.isTour(broken, 5, 0, 0));
        assertFalse(KnightTour.isTour(null, 5, 0, 0));
        assertFalse(KnightTour.isTour(order, 6, 0, 0));
    }

    @Test
    void existsAgreesWithThePlainOracle() {
        for (int size = 1; size <= 5; size++) {
            for (int start = 0; start < size; start++) {
                assertEquals(TourOracle.exists(size, start, 0), KnightTour.exists(size, start, 0), size + " " + start);
            }
        }
        assertFalse(KnightTour.exists(3, 0, 0));
        assertFalse(KnightTour.exists(4, 0, 0));
        assertTrue(KnightTour.exists(5, 0, 0));
    }

    @Test
    void everyTourOfAFiveBoardIsCounted() {
        assertEquals(304, TourOracle.countTours(5, 0, 0, 5000));
        assertEquals(0, TourOracle.countTours(4, 0, 0, 10));
        assertEquals(1, TourOracle.countTours(1, 0, 0, 10));
    }

    @Test
    void refusedInputs() {
        assertThrows(IllegalArgumentException.class, () -> KnightTour.search(0, 0, 0, true));
        assertThrows(IllegalArgumentException.class, () -> KnightTour.search(9, 0, 0, true));
        assertThrows(IllegalArgumentException.class, () -> KnightTour.search(5, 5, 0, true));
        assertThrows(IllegalArgumentException.class, () -> KnightTour.search(5, 0, -1, true));
    }

    @Test
    void theAnswerIsACopy() {
        int[] first = KnightTour.tour(5, 0, 0);
        first[0] = 99;
        assertEquals(1, KnightTour.tour(5, 0, 0)[0]);
        assertNull(KnightTour.search(4, 0, 0, true).order());
        assertTrue(Arrays.equals(KnightTour.tour(5, 0, 0), KnightTour.tour(5, 0, 0)));
    }
}
