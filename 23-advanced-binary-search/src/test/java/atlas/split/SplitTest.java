package atlas.split;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SplitTest {

    private static final int[] DEMO = {7, 2, 5, 10, 8};

    @Test
    void piecesForTheDemoNums() {
        assertEquals(2, Split.piecesNeeded(DEMO, 18));
    }

    @Test
    void aLimitBelowZeroIsRefused() {
        assertEquals(-1, Split.piecesNeeded(DEMO, -1));
    }

    @Test
    void largestSumForTwoPieces() {
        assertEquals(18, Split.minimiseLargestSum(DEMO, 2));
    }

    @Test
    void largestSumForThreePieces() {
        assertEquals(14, Split.minimiseLargestSum(DEMO, 3));
    }

    @Test
    void loadsForTheDemoNums() {
        assertArrayEquals(new long[] {14, 18}, Split.loadsEach(DEMO, 18));
    }

    @Test
    void anElementOverTheLimitHasNoPieces() {
        assertEquals(-1, Split.piecesNeeded(DEMO, 9));
        assertNull(Split.loadsEach(DEMO, 9));
    }

    @Test
    void feasibilityReadsBothSidesOfTheAnswer() {
        assertTrue(Split.feasible(DEMO, 2, 18));
        assertFalse(Split.feasible(DEMO, 2, 17));
    }

    @Test
    void oneElementOnePiece() {
        assertEquals(5, Split.minimiseLargestSum(new int[] {5}, 1));
        assertEquals(-1, Split.minimiseLargestSum(DEMO, 6));
    }
}
