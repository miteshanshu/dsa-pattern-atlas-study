package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class IntervalMergePracticeTest {

    @Test
    void q729TakesTheFirstBooking() {
        Q729 calendar = new Q729();
        assertTrue(calendar.book(10, 20));
    }

    @Test
    void q729RefusesTheOverlappingBooking() {
        Q729 calendar = new Q729();
        assertTrue(calendar.book(10, 20));
        assertFalse(calendar.book(15, 25));
        assertTrue(calendar.book(20, 30));
    }

    @Test
    void q729AcceptsTouchingBookings() {
        Q729 calendar = new Q729();
        assertTrue(calendar.book(1, 5));
        assertTrue(calendar.book(5, 10));
    }

    @Test
    void q729RefusesTheBookingInsideATakenStretch() {
        Q729 calendar = new Q729();
        assertTrue(calendar.book(1, 10));
        assertFalse(calendar.book(3, 5));
    }

    @Test
    void q729MergesTheTakenStretches() {
        Q729 calendar = new Q729();
        calendar.book(1, 5);
        calendar.book(10, 12);
        assertArrayEquals(new int[][] {{1, 5}, {10, 12}}, calendar.merged());
        calendar.book(5, 8);
        assertArrayEquals(new int[][] {{1, 8}, {10, 12}}, calendar.merged());
    }

    @Test
    void q731TakesTwoOverlapsButNotThree() {
        Q731 calendar = new Q731();
        assertTrue(calendar.book(10, 20));
        assertTrue(calendar.book(50, 60));
        assertTrue(calendar.book(10, 40));
        assertFalse(calendar.book(5, 15));
        assertTrue(calendar.book(5, 10));
        assertTrue(calendar.book(25, 55));
    }

    @Test
    void q731CountsTheDoubleBookedStretches() {
        Q731 calendar = new Q731();
        calendar.book(10, 20);
        calendar.book(50, 60);
        calendar.book(10, 40);
        assertEquals(1, calendar.doubles());
        calendar.book(25, 55);
        assertEquals(3, calendar.doubles());
    }

    @Test
    void q731RefusesTheThirdCover() {
        Q731 calendar = new Q731();
        assertTrue(calendar.book(1, 5));
        assertTrue(calendar.book(1, 5));
        assertFalse(calendar.book(1, 5));
    }

    @Test
    void q731AcceptsAdjacentBookings() {
        Q731 calendar = new Q731();
        assertTrue(calendar.book(1, 5));
        assertTrue(calendar.book(5, 10));
        assertTrue(calendar.book(5, 10));
        assertTrue(calendar.book(10, 12));
    }

    @Test
    void q731RefusesOnlyTheStretchThatIsCoveredTwiceAlready() {
        Q731 calendar = new Q731();
        assertTrue(calendar.book(1, 10));
        assertTrue(calendar.book(2, 9));
        assertFalse(calendar.book(3, 4));
        assertTrue(calendar.book(9, 11));
    }

    @Test
    void aFreshCalendarTakesEverything() {
        Q729 first = new Q729();
        assertTrue(first.book(1, 10));
        Q729 second = new Q729();
        assertTrue(second.book(1, 10));
        Q731 third = new Q731();
        assertTrue(third.book(1, 10));
        assertEquals(0, third.doubles());
    }
}
