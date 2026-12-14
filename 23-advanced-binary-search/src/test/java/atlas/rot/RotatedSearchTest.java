package atlas.rot;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RotatedSearchTest {

    @Test
    void findsInTheRotatedHalf() {
        assertTrue(RotatedSearch.contains(new int[] {4, 5, 6, 7, 0, 1, 2}, 0));
        assertTrue(RotatedSearch.contains(new int[] {4, 5, 6, 7, 0, 1, 2}, 6));
    }

    @Test
    void missesAValueThatIsNotThere() {
        assertFalse(RotatedSearch.contains(new int[] {4, 5, 6, 7, 0, 1, 2}, 3));
    }

    @Test
    void findsThroughRepeatsThatHideTheRotation() {
        assertTrue(RotatedSearch.contains(new int[] {1, 3, 1, 1, 1}, 3));
        assertTrue(RotatedSearch.contains(new int[] {2, 5, 6, 0, 0, 1, 2}, 0));
        assertFalse(RotatedSearch.contains(new int[] {2, 5, 6, 0, 0, 1, 2}, 3));
    }

    @Test
    void handlesASingleValue() {
        assertTrue(RotatedSearch.contains(new int[] {1}, 1));
        assertFalse(RotatedSearch.contains(new int[] {1}, 0));
        assertFalse(RotatedSearch.contains(new int[] {}, 0));
    }

    @Test
    void refusesANullArray() {
        assertThrows(IllegalArgumentException.class, () -> RotatedSearch.contains(null, 1));
    }
}
