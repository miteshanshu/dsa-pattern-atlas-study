package atlas.split;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SplitPracticeTest {

    @Test
    void q410FirstOfficialExample() {
        assertEquals(18, Q410.splitArray(new int[] {7, 2, 5, 10, 8}, 2));
    }

    @Test
    void q410SecondOfficialExample() {
        assertEquals(9, Q410.splitArray(new int[] {1, 2, 3, 4, 5}, 2));
    }

    @Test
    void q410OnePiecePerElement() {
        assertEquals(10, Q410.splitArray(new int[] {7, 2, 5, 10, 8}, 5));
    }

    @Test
    void q1802FirstOfficialExample() {
        assertEquals(2, Q1802.maxValue(4, 2, 6));
    }

    @Test
    void q1802SecondOfficialExample() {
        assertEquals(3, Q1802.maxValue(6, 1, 10));
    }
}
