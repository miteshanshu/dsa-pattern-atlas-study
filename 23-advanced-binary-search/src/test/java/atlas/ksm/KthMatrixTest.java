package atlas.ksm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class KthMatrixTest {

    private static final int[][] MATRIX = {{1, 5, 9}, {10, 11, 13}, {12, 13, 15}};

    @Test
    void kthSmallestInTheMiddle() {
        assertEquals(13, KthMatrix.kthSmallest(MATRIX, 8));
    }

    @Test
    void kthSmallestFirst() {
        assertEquals(1, KthMatrix.kthSmallest(MATRIX, 1));
    }

    @Test
    void kthSmallestLast() {
        assertEquals(15, KthMatrix.kthSmallest(MATRIX, 9));
    }

    @Test
    void kthSmallestOfOneNegativeCell() {
        assertEquals(-5, KthMatrix.kthSmallest(new int[][] {{-5}}, 1));
    }

    @Test
    void kOutsideTheMatrixIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> KthMatrix.kthSmallest(MATRIX, 0));
        assertThrows(IllegalArgumentException.class, () -> KthMatrix.kthSmallest(MATRIX, 10));
    }
}
