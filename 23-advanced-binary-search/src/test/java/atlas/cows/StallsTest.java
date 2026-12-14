package atlas.cows;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class StallsTest {
    private static final int[] STALLS = {1, 2, 4, 8, 9};

    @Test
    void placedTakesTheFirstStallThatClearsTheGap() {
        assertEquals(5, Stalls.placed(STALLS, 0));
        assertEquals(5, Stalls.placed(STALLS, 1));
        assertEquals(3, Stalls.placed(STALLS, 2));
        assertEquals(2, Stalls.placed(STALLS, 4));
        assertEquals(1, Stalls.placed(STALLS, 9));
    }

    @Test
    void placedHandlesASingleStall() {
        assertEquals(1, Stalls.placed(new int[] {7}, 5));
        assertEquals(0, Stalls.placed(new int[] {}, 5));
    }

    @Test
    void maximiseGapFindsTheLargestFeasibleGap() {
        assertEquals(3, Stalls.maximiseGap(STALLS, 3));
        assertEquals(1, Stalls.maximiseGap(STALLS, 4));
        assertEquals(8, Stalls.maximiseGap(STALLS, 2));
    }

    @Test
    void maximiseGapSortsACopyAndLeavesTheInputAlone() {
        int[] unsorted = {9, 1, 8, 4, 2};
        assertEquals(3, Stalls.maximiseGap(unsorted, 3));
        assertEquals(9, unsorted[0]);
        assertEquals(1, unsorted[1]);
    }

    @Test
    void maximiseGapRejectsImpossibleCowCounts() {
        assertEquals(-1, Stalls.maximiseGap(STALLS, 1));
        assertEquals(-1, Stalls.maximiseGap(STALLS, 6));
    }

    @Test
    void feasibleAgreesWithTheCountAcrossEveryGap() {
        for (long gap = 0; gap <= 9; gap++) {
            assertEquals(Stalls.placed(STALLS, gap) >= 3, Stalls.feasible(STALLS, 3, gap));
            if (gap <= 3) {
                assertTrue(Stalls.feasible(STALLS, 3, gap), "gap " + gap + " should fit three cows");
            } else {
                assertFalse(Stalls.feasible(STALLS, 3, gap), "gap " + gap + " should not fit three cows");
            }
        }
    }
}
