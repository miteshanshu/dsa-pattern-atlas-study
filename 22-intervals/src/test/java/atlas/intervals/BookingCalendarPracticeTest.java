package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

/** Checks the two practice solutions the row carries. */
class BookingCalendarPracticeTest {

    @Test
    void q1893ChecksFullCoverage() {
        assertTrue(Q1893.isCovered(new int[][] {{1, 2}, {3, 4}, {5, 6}}, 2, 5));
        assertFalse(Q1893.isCovered(new int[][] {{1, 2}, {3, 4}}, 2, 5));
        assertTrue(Q1893.isCovered(new int[][] {{1, 10}}, 1, 10));
        assertFalse(Q1893.isCovered(new int[][] {}, 1, 1));
    }

    @Test
    void q1893IgnoresRangesOutsideTheQuestion() {
        assertTrue(Q1893.isCovered(new int[][] {{0, 100}}, 10, 20));
        assertFalse(Q1893.isCovered(new int[][] {{0, 5}, {7, 9}}, 5, 9));
    }

    @Test
    void q315CountsSmallerValuesAfterEachPosition() {
        assertEquals(Arrays.asList(2, 1, 1, 0), Q315.countSmaller(new int[] {5, 2, 6, 1}));
        assertEquals(Arrays.asList(0, 0), Q315.countSmaller(new int[] {-1, -1}));
        assertEquals(Arrays.asList(0, 0, 0), Q315.countSmaller(new int[] {1, 2, 3}));
    }

    @Test
    void q315HandlesDescendingAndEmpty() {
        assertEquals(Arrays.asList(3, 2, 1, 0), Q315.countSmaller(new int[] {4, 3, 2, 1}));
        assertEquals(Arrays.asList(), Q315.countSmaller(new int[] {}));
        assertEquals(Arrays.asList(0), Q315.countSmaller(new int[] {7}));
    }
}
