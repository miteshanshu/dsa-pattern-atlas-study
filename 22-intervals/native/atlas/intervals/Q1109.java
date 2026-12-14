package atlas.intervals;

/**
 * The seats booked on each flight of a route, from booking records.
 *
 * <p>Each booking is an interval of flights with a seat count, and the answer is the total on every flight. Adding
 * the count at the first flight and subtracting it after the last and then running a prefix sum gives every total in
 * one pass, which is the difference array the sweep uses written as additions.</p>
 */
public final class Q1109 {

    /** The seats booked on each of the n flights, given first, last and seats for each booking. */
    public static int[] corpFlightBookings(int[][] bookings, int n) {
        int[] totals = new int[n + 1];
        for (int[] booking : bookings) {
            totals[booking[0] - 1] += booking[2];
            totals[booking[1]] -= booking[2];
        }
        int[] out = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += totals[i];
            out[i] = running;
        }
        return out;
    }
}
