package atlas.expand;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ExpandPracticeTest {
    @Test
    void q2563FirstExample() {
        assertEquals(6, Q2563.countFairPairs(new int[] {0, 1, 7, 4, 4, 5}, 3, 6));
    }

    @Test
    void q2563SecondExample() {
        assertEquals(1, Q2563.countFairPairs(new int[] {1, 7, 9, 2, 5}, 11, 11));
    }

    @Test
    void q2563ThirdExample() {
        assertEquals(15, Q2563.countFairPairs(new int[] {0, 0, 0, 0, 0, 0}, 0, 0));
    }

    @Test
    void q2563Edges() {
        assertEquals(0, Q2563.countFairPairs(new int[] {5}, 1, 20));
        assertEquals(0, Q2563.countFairPairs(new int[] {-4, -1}, -10, -9));
        assertEquals(1, Q2563.countFairPairs(new int[] {-4, -1}, -5, -5));
        assertThrows(IllegalArgumentException.class, () -> Q2563.countFairPairs(null, 0, 1));
    }

    @Test
    void q2070FirstExample() {
        int[][] items = {{1, 2}, {3, 2}, {2, 4}, {5, 6}, {3, 5}};
        assertArrayEquals(new int[] {2, 4, 5, 5, 6, 6}, Q2070.maximumBeauty(items, new int[] {1, 2, 3, 4, 5, 6}));
    }

    @Test
    void q2070SecondAndThirdExamples() {
        int[][] items = {{1, 2}, {1, 2}, {1, 3}, {1, 4}};
        assertArrayEquals(new int[] {4}, Q2070.maximumBeauty(items, new int[] {1}));
        assertArrayEquals(new int[] {0}, Q2070.maximumBeauty(new int[][] {{10, 1000}}, new int[] {5}));
    }

    @Test
    void q2070Edges() {
        int[][] items = {{2, 5}};
        assertArrayEquals(new int[0], Q2070.maximumBeauty(items, new int[0]));
        assertArrayEquals(new int[] {0, 5}, Q2070.maximumBeauty(items, new int[] {1, 2}));
        assertThrows(IllegalArgumentException.class, () -> Q2070.maximumBeauty(null, new int[] {1}));
    }
}
