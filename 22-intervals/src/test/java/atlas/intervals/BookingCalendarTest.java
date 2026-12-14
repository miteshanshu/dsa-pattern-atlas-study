package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the row's own classes against hand cases and against counting every day. */
class BookingCalendarTest {

    @Test
    void canBookLooksAtTheNeighbours() {
        int[][] booked = {{10, 20}, {30, 40}};
        assertFalse(BookingCalendar.canBook(booked, new int[] {15, 25}));
        assertTrue(BookingCalendar.canBook(booked, new int[] {20, 30}));
        assertFalse(BookingCalendar.canBook(booked, new int[] {25, 35}));
        assertTrue(BookingCalendar.canBook(booked, new int[] {0, 10}));
        assertTrue(BookingCalendar.canBook(booked, new int[] {40, 50}));
        assertTrue(BookingCalendar.canBook(new int[][] {}, new int[] {5, 9}));
    }

    @Test
    void sweepCountsTheBookingsInForce() {
        assertEquals(2, BookingCalendar.maxConcurrent(new int[][] {{1, 3}, {2, 4}, {3, 5}}));
        assertEquals(3, BookingCalendar.maxConcurrent(new int[][] {{2, 4}, {2, 4}, {2, 4}}));
        assertEquals(1, BookingCalendar.maxConcurrent(new int[][] {{1, 2}, {5, 6}}));
        assertEquals(0, BookingCalendar.maxConcurrent(new int[][] {}));
    }

    @Test
    void treeAgreesWithTheSweep() {
        assertEquals(2, BookingCalendar.maxConcurrentByTree(7, new int[][] {{1, 3}, {2, 4}, {3, 5}}));
        assertEquals(3, BookingCalendar.maxConcurrentByTree(6, new int[][] {{2, 4}, {2, 4}, {2, 4}}));
        assertEquals(1, BookingCalendar.maxConcurrentByTree(7, new int[][] {{1, 2}, {5, 6}}));
        assertEquals(0, BookingCalendar.maxConcurrentByTree(3, new int[][] {}));
    }

    @Test
    void treeAndSweepAgreeOnTwoHundredRandomBookings() {
        Random random = new Random(2216);
        for (int trial = 0; trial < 200; trial++) {
            int days = 2 + random.nextInt(10);
            int count = random.nextInt(6);
            int[][] bookings = new int[count][];
            int[] perDay = new int[days];
            for (int i = 0; i < count; i++) {
                int start = random.nextInt(days);
                int end = start + 1 + random.nextInt(days - start);
                bookings[i] = new int[] {start, end};
                for (int day = start; day < end; day++) {
                    perDay[day]++;
                }
            }
            int expected = 0;
            for (int value : perDay) {
                expected = Math.max(expected, value);
            }
            assertEquals(expected, BookingCalendar.maxConcurrent(bookings), "sweep trial " + trial);
            assertEquals(expected, BookingCalendar.maxConcurrentByTree(days, bookings), "tree trial " + trial);
        }
    }

    @Test
    void theTreeAddsOverRanges() {
        RangeAddMaxTree tree = new RangeAddMaxTree(6);
        tree.add(0, 2, 3);
        assertEquals(3, tree.max());
        tree.add(2, 4, 2);
        assertEquals(5, tree.max());
        tree.add(0, 5, -5);
        assertEquals(0, tree.max());
    }
}
