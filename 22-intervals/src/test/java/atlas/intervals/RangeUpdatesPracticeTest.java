package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Checks the two practice solutions the row carries. */
class RangeUpdatesPracticeTest {

    @Test
    void q1674FindsTheCheapestTarget() {
        assertEquals(1, Q1674.minMoves(new int[] {1, 2, 4, 3}, 4));
        assertEquals(2, Q1674.minMoves(new int[] {1, 2, 2, 1}, 2));
    }

    @Test
    void q1674HandlesOnePairAndRepeats() {
        assertEquals(0, Q1674.minMoves(new int[] {1, 1}, 1));
        assertEquals(0, Q1674.minMoves(new int[] {1, 2}, 2));
        assertEquals(0, Q1674.minMoves(new int[] {1, 1, 2, 2}, 2));
        assertEquals(1, Q1674.minMoves(new int[] {1, 1, 1, 2}, 2));
        assertEquals(0, Q1674.minMoves(new int[] {2, 2, 2, 2}, 3));
    }

    @Test
    void q995FlipsRunsOfK() {
        assertEquals(2, Q995.minKBitFlips(new int[] {0, 1, 0}, 1));
        assertEquals(-1, Q995.minKBitFlips(new int[] {1, 1, 0}, 2));
        assertEquals(3, Q995.minKBitFlips(new int[] {0, 0, 0, 1, 0, 1, 1, 0}, 3));
    }

    @Test
    void q995HandlesAlreadyOnesAndOneLongRun() {
        assertEquals(0, Q995.minKBitFlips(new int[] {1, 1, 1}, 2));
        assertEquals(1, Q995.minKBitFlips(new int[] {0, 0}, 2));
        assertEquals(-1, Q995.minKBitFlips(new int[] {0}, 2));
    }
}
