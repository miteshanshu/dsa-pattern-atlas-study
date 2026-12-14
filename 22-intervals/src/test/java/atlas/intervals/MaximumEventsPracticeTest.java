package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Checks the two practice solutions the row carries. */
class MaximumEventsPracticeTest {

    @Test
    void q215FindsTheKthLargest() {
        assertEquals(5, Q215.findKthLargest(new int[] {3, 2, 1, 5, 6, 4}, 2));
        assertEquals(4, Q215.findKthLargest(new int[] {3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
    }

    @Test
    void q215HandlesOneValueAndDuplicates() {
        assertEquals(1, Q215.findKthLargest(new int[] {1}, 1));
        assertEquals(2, Q215.findKthLargest(new int[] {2, 2, 2}, 2));
        assertEquals(-1, Q215.findKthLargest(new int[] {-1, -2}, 1));
    }

    @Test
    void q1046SmashesTheTwoHeaviest() {
        assertEquals(1, Q1046.lastStoneWeight(new int[] {2, 7, 4, 1, 8, 1}));
        assertEquals(0, Q1046.lastStoneWeight(new int[] {1, 1}));
    }

    @Test
    void q1046HandlesOneStoneAndNone() {
        assertEquals(5, Q1046.lastStoneWeight(new int[] {5}));
        assertEquals(0, Q1046.lastStoneWeight(new int[] {}));
        assertEquals(0, Q1046.lastStoneWeight(new int[] {3, 3, 3, 3}));
    }
}
