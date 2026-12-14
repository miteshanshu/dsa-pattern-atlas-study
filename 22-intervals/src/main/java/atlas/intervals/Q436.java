package atlas.intervals;

import java.util.Arrays;

/**
 * Finds, for each interval, the interval that starts at or after it ends and starts earliest.
 *
 * <p>The starts are what the answer depends on, so the list is sorted on the left end once and each interval
 * searches the sorted starts for the first one that is not before its end. The index the search finds is a position
 * in the sorted list, so the original index has to be carried along with the interval.</p>
 *
 * <p>Scanning every other interval is the reading the sorted search is checked against.</p>
 */
public final class Q436 {

    /** For each interval, the original index of the first interval to start at or after its end, or -1. */
    public static int[] rightInterval(int[][] intervals) {
        int n = intervals.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(intervals[one][0], intervals[other][0]));
        int[] starts = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[order[i]][0];
        }
        int[] out = new int[n];
        for (int i = 0; i < n; i++) {
            int end = intervals[i][1];
            int position = firstAtLeast(starts, end);
            out[i] = position == n ? -1 : order[position];
        }
        return out;
    }

    /** The same answer by comparing every pair. */
    public static int[] rightIntervalBrute(int[][] intervals) {
        int[] out = new int[intervals.length];
        for (int i = 0; i < intervals.length; i++) {
            int best = -1;
            for (int j = 0; j < intervals.length; j++) {
                if (intervals[j][0] >= intervals[i][1]
                        && (best == -1 || intervals[j][0] < intervals[best][0])) {
                    best = j;
                }
            }
            out[i] = best;
        }
        return out;
    }

    private static int firstAtLeast(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length;
        while (low < high) {
            int middle = (low + high) >>> 1;
            if (sorted[middle] < target) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }
}
