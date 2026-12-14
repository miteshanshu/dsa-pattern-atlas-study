package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class OverlapDetectionPracticeTest {

    @Test
    void q1854FirstOfficialExample() {
        assertEquals(1993, Q1854.maximumPopulationYear(new int[][] {{1993, 1999}, {2000, 2010}}));
    }

    @Test
    void q1854SecondOfficialExample() {
        assertEquals(1960, Q1854.maximumPopulationYear(new int[][] {{1950, 1961}, {1960, 1971}}));
    }

    @Test
    void q1854TheEarliestYearWinsATie() {
        assertEquals(1999, Q1854.maximumPopulationYear(new int[][] {{2000, 2001}, {1999, 2000}}));
    }

    @Test
    void q1854OnePersonIsAliveFromBirth() {
        assertEquals(1950, Q1854.maximumPopulationYear(new int[][] {{1950, 1951}}));
    }

    @Test
    void q1854TheDeathYearIsNotCounted() {
        assertEquals(1990, Q1854.maximumPopulationYear(new int[][] {{1990, 1992}, {1992, 1994}}));
    }

    @Test
    void q1109FirstOfficialExample() {
        assertArrayEquals(new int[] {10, 55, 45, 25, 25},
                Q1109.corpFlightBookings(new int[][] {{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, 5));
    }

    @Test
    void q1109SecondOfficialExample() {
        assertArrayEquals(new int[] {10, 25},
                Q1109.corpFlightBookings(new int[][] {{1, 2, 10}, {2, 2, 15}}, 2));
    }

    @Test
    void q1109NoBookingsMeansNoSeats() {
        assertArrayEquals(new int[] {0, 0, 0}, Q1109.corpFlightBookings(new int[][] {}, 3));
    }

    @Test
    void q1109OneFlightAtTheEnd() {
        assertArrayEquals(new int[] {0, 0, 0, 0, 7}, Q1109.corpFlightBookings(new int[][] {{5, 5, 7}}, 5));
    }

    @Test
    void q1109TheWholeRouteIsOneBooking() {
        assertArrayEquals(new int[] {2, 2, 2, 2, 2}, Q1109.corpFlightBookings(new int[][] {{1, 5, 2}}, 5));
    }

    @Test
    void q1109TotalsAgreeWithCountingEachFlight() {
        int[][] bookings = {{1, 3, 4}, {2, 4, 5}, {3, 5, 6}};
        int[] totals = Q1109.corpFlightBookings(bookings, 5);
        for (int flight = 1; flight <= 5; flight++) {
            int expected = 0;
            for (int[] booking : bookings) {
                if (booking[0] <= flight && flight <= booking[1]) {
                    expected += booking[2];
                }
            }
            assertEquals(expected, totals[flight - 1]);
        }
    }
}
