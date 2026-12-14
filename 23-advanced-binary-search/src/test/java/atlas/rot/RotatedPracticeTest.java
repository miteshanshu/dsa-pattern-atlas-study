package atlas.rot;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RotatedPracticeTest {

    @Test
    void q81FirstExample() {
        assertTrue(Q81.search(new int[] {2, 5, 6, 0, 0, 1, 2}, 0));
    }

    @Test
    void q81SecondExample() {
        assertFalse(Q81.search(new int[] {2, 5, 6, 0, 0, 1, 2}, 3));
    }

    @Test
    void q34FirstExample() {
        assertArrayEquals(new int[] {3, 4}, Q34.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 8));
    }

    @Test
    void q34SecondExample() {
        assertArrayEquals(new int[] {-1, -1}, Q34.searchRange(new int[] {5, 7, 7, 8, 8, 10}, 6));
    }

    @Test
    void q34EmptyArray() {
        assertArrayEquals(new int[] {-1, -1}, Q34.searchRange(new int[] {}, 0));
    }

    @Test
    void q540FirstExample() {
        assertEquals(2, Q540.singleNonDuplicate(new int[] {1, 1, 2, 3, 3, 4, 4, 8, 8}));
    }

    @Test
    void q540SecondExample() {
        assertEquals(10, Q540.singleNonDuplicate(new int[] {3, 3, 7, 7, 10, 11, 11}));
    }
}
