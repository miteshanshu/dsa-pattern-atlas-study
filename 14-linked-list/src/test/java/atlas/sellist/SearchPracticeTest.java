package atlas.sellist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SearchPracticeTest {

    @Test
    void componentsOnTheFirstOfficialCase() {
        assertEquals(2, LinkedComponents817.numComponents(SearchList.of(0, 1, 2, 3).head(), new int[] {0, 1, 3}));
    }

    @Test
    void componentsOnTheSecondOfficialCase() {
        assertEquals(2, LinkedComponents817.numComponents(SearchList.of(0, 1, 2, 3, 4).head(), new int[] {0, 3, 1, 4}));
    }

    @Test
    void componentsWhenEveryNodeIsWanted() {
        assertEquals(1, LinkedComponents817.numComponents(SearchList.of(1, 2, 3).head(), new int[] {1, 2, 3}));
    }

    @Test
    void componentsWhenTheWantedValuesAreApart() {
        assertEquals(3, LinkedComponents817.numComponents(SearchList.of(0, 1, 2, 3, 4, 5).head(), new int[] {0, 2, 4}));
    }

    @Test
    void swapsTheSecondNodeFromBothEnds() {
        assertArrayEquals(new int[] {1, 4, 3, 2, 5}, SelNodeArray.toArray(SwapNodes1721.swapNodes(SearchList.of(1, 2, 3, 4, 5).head(), 2)));
    }

    @Test
    void swapsTheFifthNodeOfTen() {
        assertArrayEquals(new int[] {7, 9, 6, 6, 8, 7, 3, 0, 9, 5},
                SelNodeArray.toArray(SwapNodes1721.swapNodes(SearchList.of(7, 9, 6, 6, 7, 8, 3, 0, 9, 5).head(), 5)));
    }

    @Test
    void swapsTheMiddleNodeWithItself() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, SelNodeArray.toArray(SwapNodes1721.swapNodes(SearchList.of(1, 2, 3, 4, 5).head(), 3)));
    }

    @Test
    void swapsTheEnds() {
        assertArrayEquals(new int[] {5, 2, 3, 4, 1}, SelNodeArray.toArray(SwapNodes1721.swapNodes(SearchList.of(1, 2, 3, 4, 5).head(), 1)));
    }

    @Test
    void criticalPointsNeedTwoOfThem() {
        assertArrayEquals(new int[] {-1, -1}, CriticalPoints2058.nodesBetweenCriticalPoints(SearchList.of(3, 1).head()));
        assertArrayEquals(new int[] {-1, -1}, CriticalPoints2058.nodesBetweenCriticalPoints(SearchList.of(1, 3, 1).head()));
    }

    @Test
    void criticalPointsOnTheSecondOfficialCase() {
        assertArrayEquals(new int[] {1, 3}, CriticalPoints2058.nodesBetweenCriticalPoints(SearchList.of(5, 3, 1, 2, 5, 1, 2).head()));
    }

    @Test
    void criticalPointsOnTheThirdOfficialCase() {
        assertArrayEquals(new int[] {3, 3}, CriticalPoints2058.nodesBetweenCriticalPoints(SearchList.of(1, 3, 2, 2, 3, 2, 2, 2, 7).head()));
    }

    @Test
    void aMonotoneChainHasNoCriticalPoint() {
        assertArrayEquals(new int[] {-1, -1}, CriticalPoints2058.nodesBetweenCriticalPoints(SearchList.of(1, 2, 3, 4, 5).head()));
    }
}
