package atlas.intervals;

/**
 * The largest total value of at most k events a person can attend, where two events cannot both be attended if one
 * starts before the other ends.
 *
 * <p>Events are closed in this problem: a later event may start only after the earlier one ends, which is why the
 * weighted reading is called with touching not allowed.</p>
 */
public final class Q1751 {

    /** The largest total value of at most k events given as start, end and value. */
    public static int maxValue(int[][] events, int k) {
        int[] weight = new int[events.length];
        int[][] intervals = new int[events.length][];
        for (int i = 0; i < events.length; i++) {
            intervals[i] = new int[] {events[i][0], events[i][1]};
            weight[i] = events[i][2];
        }
        return IntervalRemove.maxWeightAtMost(intervals, weight, k);
    }
}
