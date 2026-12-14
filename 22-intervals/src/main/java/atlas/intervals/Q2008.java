package atlas.intervals;

/**
 * The best earnings a taxi can take from a set of rides, where a ride pays its length plus its tip.
 *
 * <p>The rides are intervals and the earnings are their weights, so the answer is the weighted choice over
 * intervals. Rides are half-open in this problem: a ride that starts exactly when another ends can follow it, which
 * is why the weighted reading is called with touching allowed.</p>
 */
public final class Q2008 {

    /** The best total earnings from rides given as start, end and tip. */
    public static long maxTaxiEarnings(int n, int[][] rides) {
        int[] weight = new int[rides.length];
        int[][] intervals = new int[rides.length][];
        for (int i = 0; i < rides.length; i++) {
            intervals[i] = new int[] {rides[i][0], rides[i][1]};
            weight[i] = rides[i][1] - rides[i][0] + rides[i][2];
        }
        return IntervalRemove.maxWeight(intervals, weight, true);
    }
}
