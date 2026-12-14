package atlas.expand;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ExpandTest {
    @Test
    void emptyArrayHasNoAnswer() {
        assertEquals(-1, Expand.firstAtLeast(new int[0], 5));
    }

    @Test
    void nullArrayIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> Expand.firstAtLeast(null, 5));
    }

    @Test
    void unsortedArrayIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> Expand.firstAtLeast(new int[] {3, 1}, 2));
    }

    @Test
    void targetOutsideTheValues() {
        int[] values = {1, 4, 9};
        assertEquals(0, Expand.firstAtLeast(values, 0));
        assertEquals(-1, Expand.firstAtLeast(values, 10));
    }

    @Test
    void everyPositionIsFound() {
        int[] values = new int[1024];
        for (int i = 0; i < values.length; i++) {
            values[i] = i * 3;
        }
        for (int i = 0; i < values.length; i++) {
            assertEquals(i, Expand.firstAtLeast(values, i * 3));
            assertEquals(i, Expand.firstAtLeast(values, i * 3 - 1));
        }
    }

    @Test
    void expansionOnATest() {
        assertEquals(1000, Expand.firstTrue(k -> k * (k + 1) / 2 >= 500000, 1000000));
        assertEquals(-1, Expand.firstTrue(k -> k >= 5, 4));
        assertThrows(IllegalArgumentException.class, () -> Expand.firstTrue(null, 4));
        assertThrows(IllegalArgumentException.class, () -> Expand.firstTrue(k -> true, 0));
    }
}
