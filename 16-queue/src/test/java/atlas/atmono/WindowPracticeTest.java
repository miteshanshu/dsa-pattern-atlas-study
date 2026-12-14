package atlas.atmono;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WindowPracticeTest {

    @Test
    void fleetFirstExample() {
        assertEquals(3, new Q853().carFleet(12, new int[] {10, 8, 0, 5, 3}, new int[] {2, 4, 1, 1, 3}));
    }

    @Test
    void fleetSecondAndThirdExamples() {
        Q853 fleet = new Q853();
        assertEquals(1, fleet.carFleet(10, new int[] {3}, new int[] {3}));
        assertEquals(1, fleet.carFleet(100, new int[] {0, 2, 4}, new int[] {4, 2, 1}));
    }

    @Test
    void fleetCatchUpAndSeparate() {
        Q853 fleet = new Q853();
        assertEquals(2, fleet.carFleet(10, new int[] {0, 4}, new int[] {1, 2}));
        assertEquals(2, fleet.carFleet(10, new int[] {6, 8}, new int[] {1, 2}));
        assertEquals(1, fleet.carFleet(10, new int[] {6, 8}, new int[] {4, 2}));
    }

    @Test
    void erasureFirstExample() {
        assertEquals(17, new Q1695().maximumUniqueSubarray(new int[] {4, 2, 4, 5, 6}));
    }

    @Test
    void erasureSecondExample() {
        assertEquals(8, new Q1695().maximumUniqueSubarray(new int[] {5, 2, 1, 2, 5, 2, 1, 2, 5}));
    }

    @Test
    void erasureSingleAndAllDistinct() {
        Q1695 erasure = new Q1695();
        assertEquals(1, erasure.maximumUniqueSubarray(new int[] {1}));
        assertEquals(6, erasure.maximumUniqueSubarray(new int[] {1, 2, 3}));
        assertEquals(5, erasure.maximumUniqueSubarray(new int[] {5, 5, 5}));
    }
}
