package atlas.kthtwo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class KthTwoTest {

    @Test
    void kthElementInTheMiddle() {
        assertEquals(2, KthTwo.kthElement(new int[] {1, 3}, new int[] {2}, 2));
    }

    @Test
    void kthElementFirst() {
        assertEquals(1, KthTwo.kthElement(new int[] {1, 3}, new int[] {2}, 1));
    }

    @Test
    void kthElementLast() {
        assertEquals(3, KthTwo.kthElement(new int[] {1, 3}, new int[] {2}, 3));
    }

    @Test
    void kthElementWhenOneArrayIsEmpty() {
        assertEquals(1, KthTwo.kthElement(new int[0], new int[] {1}, 1));
    }

    @Test
    void kthOutsideTheArraysIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> KthTwo.kthElement(new int[] {1, 3}, new int[] {2}, 0));
        assertThrows(IllegalArgumentException.class, () -> KthTwo.kthElement(new int[] {1, 3}, new int[] {2}, 4));
    }
}
