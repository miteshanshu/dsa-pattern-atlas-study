package atlas.boards;

/** 2187. Minimum Time to Complete Trips. */
public final class Q2187 {

    private Q2187() {
    }

    public static long minimumTime(int[] time, int totalTrips) {
        if (time == null || time.length == 0 || totalTrips < 1) {
            return -1;
        }
        long fastest = Long.MAX_VALUE;
        for (int t : time) {
            if (t < fastest) {
                fastest = t;
            }
        }
        long low = 1;
        long high = fastest * totalTrips;
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (tripsBy(time, mid) >= totalTrips) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    static long tripsBy(int[] time, long limit) {
        long trips = 0;
        for (int t : time) {
            trips += limit / t;
        }
        return trips;
    }
}
