package atlas.lasttrue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class LastTrueTest {
    @Test
    void lastTrueReturnsTheBoundary() {
        assertEquals(3, LastTrue.lastTrue(0, 7, x -> x <= 3));
    }

    @Test
    void lastTrueReturnsTheSentinelWhenNothingHolds() {
        assertEquals(-1, LastTrue.lastTrue(0, 7, x -> false));
    }

    @Test
    void firstFalseReturnsTheCandidateAfterTheBoundary() {
        assertEquals(4, LastTrue.firstFalse(0, 7, x -> x <= 3));
    }

    @Test
    void firstFalseReturnsTheSentinelWhenEverythingHolds() {
        assertEquals(8, LastTrue.firstFalse(0, 7, x -> true));
    }

    @Test
    void theTwoReadingsDifferByOne() {
        for (int cut = -1; cut <= 9; cut++) {
            int cutAt = cut;
            int last = LastTrue.lastTrue(0, 8, x -> x <= cutAt);
            int first = LastTrue.firstFalse(0, 8, x -> x <= cutAt);
            assertEquals(last + 1, first, "cut " + cutAt);
        }
    }

    @Test
    void theArrayBoundaryCountsWhatIsAtMostTheTarget() {
        int[] values = {1, 2, 2, 2, 5};
        assertEquals(3, LastTrue.lastAtMost(values, 2));
        assertEquals(4, LastTrue.countAtMost(values, 2));
        assertEquals(0, LastTrue.countAtMost(values, 0));
        assertEquals(values.length, LastTrue.countAtMost(values, 9));
    }
}
