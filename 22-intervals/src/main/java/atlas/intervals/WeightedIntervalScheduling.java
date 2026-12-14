package atlas.intervals;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Weighted interval scheduling: pick non-overlapping intervals whose total weight is largest.
 *
 * <p>Sorting by end puts every interval that can follow another before it, so a binary search
 * finds the last compatible interval and a one-dimensional recurrence reads the best total up
 * to each interval.
 */
public final class WeightedIntervalScheduling {

    private WeightedIntervalScheduling() {
    }

    /** The jobs as start, end and weight triples, sorted by end and then by start. */
    public static int[][] sortByEnd(int[][] jobs) {
        int[][] sorted = new int[jobs.length][];
        for (int i = 0; i < jobs.length; i++) {
            sorted[i] = new int[] {jobs[i][0], jobs[i][1], jobs[i].length > 2 ? jobs[i][2] : 1};
        }
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[1]).thenComparingInt(a -> a[0]));
        return sorted;
    }

    /** The last interval before this one that ends at or before it starts, or -1 when none does. */
    public static int lastCompatible(int[][] sortedByEnd, int index) {
        int low = 0;
        int high = index - 1;
        int found = -1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            if (sortedByEnd[mid][1] <= sortedByEnd[index][0]) {
                found = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return found;
    }

    /** The largest total weight of a set of non-overlapping intervals. */
    public static int bestProfit(int[][] jobs) {
        int[][] sorted = sortByEnd(jobs);
        int[] best = new int[sorted.length + 1];
        for (int i = 0; i < sorted.length; i++) {
            int previous = lastCompatible(sorted, i);
            int take = sorted[i][2] + best[previous + 1];
            best[i + 1] = Math.max(best[i], take);
        }
        return best[sorted.length];
    }

    /** The largest number of non-overlapping intervals, which is the same recurrence with unit weights. */
    public static int bestCount(int[][] intervals) {
        int[][] unit = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            unit[i] = new int[] {intervals[i][0], intervals[i][1], 1};
        }
        return bestProfit(unit);
    }
}
