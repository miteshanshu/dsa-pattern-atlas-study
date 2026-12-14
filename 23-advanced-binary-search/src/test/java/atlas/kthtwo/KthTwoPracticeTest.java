package atlas.kthtwo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class KthTwoPracticeTest {

    @Test
    void multiplicationTableFifth() {
        assertEquals(3, Q668.findKthNumber(3, 3, 5));
    }

    @Test
    void multiplicationTableSixth() {
        assertEquals(6, Q668.findKthNumber(2, 3, 6));
    }

    @Test
    void multiplicationTableCountsCells() {
        assertEquals(6, Q668.countAtMost(3, 3, 5));
    }

    @Test
    void productFirstExample() {
        assertEquals(8L, Q2040.kthSmallestProduct(new int[] {2, 5}, new int[] {3, 4}, 2));
    }

    @Test
    void productSecondExample() {
        assertEquals(0L, Q2040.kthSmallestProduct(new int[] {-4, -2, 0, 3}, new int[] {2, 4}, 6));
    }

    @Test
    void productThirdExample() {
        assertEquals(-6L, Q2040.kthSmallestProduct(new int[] {-2, -1, 0, 1, 2}, new int[] {-3, -1, 2, 4, 5}, 3));
    }

    @Test
    void productCountsAtMost() {
        assertEquals(2L, Q2040.countAtMost(new int[] {2, 5}, new int[] {3, 4}, 8));
    }
}
