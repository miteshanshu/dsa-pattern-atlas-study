package atlas.boards;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaintersPracticeTest {

    @Test
    void q2187FirstOfficialExample() {
        assertEquals(3, Q2187.minimumTime(new int[] {1, 2, 3}, 5));
    }

    @Test
    void q2187SecondOfficialExample() {
        assertEquals(2, Q2187.minimumTime(new int[] {2}, 1));
    }

    @Test
    void q1870FirstOfficialExample() {
        assertEquals(1, Q1870.minSpeedOnTime(new int[] {1, 3, 2}, 6));
    }

    @Test
    void q1870SecondOfficialExample() {
        assertEquals(3, Q1870.minSpeedOnTime(new int[] {1, 3, 2}, 2.7));
    }

    @Test
    void q1870ThirdOfficialExample() {
        assertEquals(-1, Q1870.minSpeedOnTime(new int[] {1, 3, 2}, 1.9));
    }
}
