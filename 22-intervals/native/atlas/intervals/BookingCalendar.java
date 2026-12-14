package atlas.intervals;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/**
 * Calendar booking: a booking is a half-open range of days, and no two accepted bookings may
 * overlap.
 *
 * <p>An ordered map keyed by start holds the accepted bookings, so a new one only has to look at
 * its nearest neighbours to decide whether it fits. A sweep over the boundaries answers the other
 * question, how many bookings are in force at once, without any map at all.
 */
public final class BookingCalendar {

    private BookingCalendar() {
    }

    /** Whether a booking can be accepted alongside the ones already taken, whose ranges are sorted and disjoint. */
    public static boolean canBook(int[][] booked, int[] request) {
        TreeMap<Integer, Integer> byStart = new TreeMap<>();
        for (int[] interval : booked) {
            byStart.put(interval[0], interval[1]);
        }
        Map.Entry<Integer, Integer> before = byStart.floorEntry(request[0]);
        if (before != null && before.getValue() > request[0]) {
            return false;
        }
        Map.Entry<Integer, Integer> after = byStart.ceilingEntry(request[0]);
        return after == null || request[1] <= after.getKey();
    }

    /** The most bookings in force at any one moment. */
    public static int maxConcurrent(int[][] bookings) {
        int[][] events = new int[bookings.length * 2][];
        for (int i = 0; i < bookings.length; i++) {
            events[2 * i] = new int[] {bookings[i][0], 1};
            events[2 * i + 1] = new int[] {bookings[i][1], -1};
        }
        Arrays.sort(events, Comparator.<int[]>comparingInt(a -> a[0]).thenComparingInt(a -> a[1]));
        int running = 0;
        int best = 0;
        for (int[] event : events) {
            running += event[1];
            best = Math.max(best, running);
        }
        return best;
    }

    /** The most bookings in force at any one moment, read from a range-add tree instead of a sweep. */
    public static int maxConcurrentByTree(int days, int[][] bookings) {
        RangeAddMaxTree tree = new RangeAddMaxTree(days);
        for (int[] booking : bookings) {
            tree.add(booking[0], booking[1] - 1, 1);
        }
        return tree.max();
    }
}
