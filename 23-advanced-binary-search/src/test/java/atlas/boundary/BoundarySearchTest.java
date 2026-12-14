package atlas.boundary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class BoundarySearchTest {
    @Test
    void firstTrueReturnsTheBoundary() {
        assertEquals(3, BoundarySearch.firstTrue(0, 7, x -> x >= 3));
    }

    @Test
    void firstTrueReturnsTheSentinelWhenNothingPasses() {
        assertEquals(8, BoundarySearch.firstTrue(0, 7, x -> false));
    }

    @Test
    void lastFalseReturnsTheCandidateBeforeTheBoundary() {
        assertEquals(2, BoundarySearch.lastFalse(0, 7, x -> x >= 3));
    }

    @Test
    void lastFalseReturnsTheSentinelWhenEverythingPasses() {
        assertEquals(-1, BoundarySearch.lastFalse(0, 7, x -> true));
    }

    @Test
    void theTwoReadingsDifferByOne() {
        for (int cut = 0; cut <= 9; cut++) {
            int cutAt = cut;
            int first = BoundarySearch.firstTrue(0, 8, x -> x >= cutAt);
            int last = BoundarySearch.lastFalse(0, 8, x -> x >= cutAt);
            assertEquals(first - 1, last, "cut " + cutAt);
        }
    }

    @Test
    void theArrayBoundariesReadTheSameBoundary() {
        int[] values = {1, 2, 2, 2, 5};
        assertEquals(1, BoundarySearch.firstAtLeast(values, 2));
        assertEquals(0, BoundarySearch.lastBelow(values, 2));
        assertEquals(3, BoundarySearch.countEqual(values, 2));
    }

    @Test
    void aTargetPastEveryValueCountsNothing() {
        int[] values = {1, 2, 2, 2, 5};
        assertEquals(values.length, BoundarySearch.firstAtLeast(values, 9));
        assertEquals(values.length - 1, BoundarySearch.lastBelow(values, 9));
        assertEquals(0, BoundarySearch.countEqual(values, 9));
    }

    @Test
    void anEmptyArrayHasBothSentinels() {
        assertEquals(0, BoundarySearch.firstAtLeast(new int[0], 4));
        assertEquals(-1, BoundarySearch.lastBelow(new int[0], 4));
        assertEquals(0, BoundarySearch.countEqual(new int[0], 4));
    }
}
