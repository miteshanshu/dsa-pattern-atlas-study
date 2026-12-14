package atlas.rangefit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RangeFitPracticeTest {

    @Test
    void q1889FirstExample() {
        assertEquals(6, Q1889.minWastedSpace(new int[] {2, 3, 5},
                new int[][] {{4, 8}, {2, 8}}));
    }

    @Test
    void q1889SecondExampleIsImpossible() {
        assertEquals(-1, Q1889.minWastedSpace(new int[] {2, 3, 5},
                new int[][] {{1, 4}, {2, 3}, {3, 4}}));
    }

    @Test
    void q1889ThirdExample() {
        assertEquals(9, Q1889.minWastedSpace(new int[] {3, 5, 8, 10, 11, 12},
                new int[][] {{12}, {11, 9}, {10, 5, 14}}));
    }

    @Test
    void q2967FirstExample() {
        assertEquals(6, Q2967.minimumCost(new int[] {1, 2, 3, 4, 5}));
    }

    @Test
    void q2967SecondExample() {
        assertEquals(11, Q2967.minimumCost(new int[] {10, 12, 13, 14, 15}));
    }

    @Test
    void q2967ThirdExample() {
        assertEquals(22, Q2967.minimumCost(new int[] {22, 33, 22, 33, 22}));
    }

    @Test
    void q2967SingleElementIsFree() {
        assertEquals(0, Q2967.minimumCost(new int[] {7}));
    }
}
