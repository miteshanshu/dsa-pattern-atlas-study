package atlas.capacity;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapacityPracticeTest {

    @Test
    void q1011FirstOfficialExample() {
        assertEquals(15, Q1011.shipWithinDays(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5));
    }

    @Test
    void q1011SecondOfficialExample() {
        assertEquals(6, Q1011.shipWithinDays(new int[] {3, 2, 2, 4, 1, 4}, 3));
    }

    @Test
    void q1011ThirdOfficialExample() {
        assertEquals(3, Q1011.shipWithinDays(new int[] {1, 2, 3, 1, 1}, 4));
    }

    @Test
    void q2141FirstOfficialExample() {
        assertEquals(4, Q2141.maxRunTime(2, new int[] {3, 3, 3}));
    }

    @Test
    void q2141SecondOfficialExample() {
        assertEquals(2, Q2141.maxRunTime(2, new int[] {1, 1, 1, 1}));
    }
}
