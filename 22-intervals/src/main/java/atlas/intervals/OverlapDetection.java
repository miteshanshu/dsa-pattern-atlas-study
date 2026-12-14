package atlas.intervals;

import java.util.Arrays;

/**
 * Detects whether intervals share a point, counts how deep the sharing goes, and reads a per-slot total off a list
 * of intervals.
 *
 * <p>Sorting on the left end puts every interval that could share a point with the current one next to it, so a
 * single pass decides whether the collection has any overlap at all: an interval shares a point with the one before
 * it exactly when it starts no later than that one ends. That is the test a booking system makes before it accepts a
 * new room request.</p>
 *
 * <p>Counting how deep the sharing goes is a sweep over the boundaries rather than a scan of the intervals, and the
 * per-slot total is a difference array, which is the same sweep written as one pass of additions.</p>
 */
public final class OverlapDetection {

    private OverlapDetection() {
    }

    /** Whether any two closed intervals in the list share a point. */
    public static boolean anyOverlap(int[][] intervals) {
        int[][] sorted = sortedByStart(intervals);
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= sorted[i - 1][1]) {
                return true;
            }
        }
        return false;
    }

    /** How many pairs of intervals share a point. */
    public static int conflictingPairs(int[][] intervals) {
        int pairs = 0;
        for (int i = 0; i < intervals.length; i++) {
            for (int j = i + 1; j < intervals.length; j++) {
                if (intervals[i][0] <= intervals[j][1] && intervals[j][0] <= intervals[i][1]) {
                    pairs++;
                }
            }
        }
        return pairs;
    }

    /** The largest number of closed intervals that share one point. */
    public static int maxConcurrent(int[][] intervals) {
        if (intervals.length == 0) {
            return 0;
        }
        int[][] events = new int[intervals.length * 2][];
        for (int i = 0; i < intervals.length; i++) {
            events[2 * i] = new int[] {intervals[i][0], 1};
            events[2 * i + 1] = new int[] {intervals[i][1] + 1, -1};
        }
        Arrays.sort(events, (one, other) ->
                one[0] != other[0] ? Integer.compare(one[0], other[0]) : Integer.compare(one[1], other[1]));
        int running = 0;
        int best = 0;
        for (int[] event : events) {
            running += event[1];
            best = Math.max(best, running);
        }
        return best;
    }

    /** The same depth by counting every point of every interval. */
    public static int maxConcurrentByPoint(int[][] intervals) {
        int best = 0;
        for (int[] probe : intervals) {
            for (int point = probe[0]; point <= probe[1]; point++) {
                int depth = 0;
                for (int[] interval : intervals) {
                    if (interval[0] <= point && point <= interval[1]) {
                        depth++;
                    }
                }
                best = Math.max(best, depth);
            }
        }
        return best;
    }

    /** How many intervals cover each slot from low to high, both ends included. */
    public static int[] slotTotals(int[][] intervals, int low, int high) {
        int[] totals = new int[high - low + 2];
        for (int[] interval : intervals) {
            totals[interval[0] - low]++;
            totals[interval[1] - low + 1]--;
        }
        for (int i = 1; i < totals.length; i++) {
            totals[i] += totals[i - 1];
        }
        return Arrays.copyOf(totals, high - low + 1);
    }

    /** A copy sorted on the left end, ties broken on the right end. */
    static int[][] sortedByStart(int[][] intervals) {
        int[][] out = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            out[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(out, (one, other) ->
                one[0] != other[0] ? Integer.compare(one[0], other[0]) : Integer.compare(one[1], other[1]));
        return out;
    }
}
