package atlas.intervals;

import java.util.Arrays;

/**
 * Removes the fewest intervals so that none of the rest share a point, and reads the weighted version of the same
 * choice.
 *
 * <p>Sorting on the right end puts the interval that frees the most room first: the one that ends earliest leaves the
 * largest stretch after it, so keeping it can never be worse than keeping any other. That is the exchange argument
 * written out in the guide this row reuses. Removing is the other side of the same count, because the fewest
 * removals and the most kept add up to the length of the list.</p>
 *
 * <p>When the intervals carry weights the sort still decides the order, but the choice is no longer greedy: the
 * weighted answer is a dynamic program over the end order, and the binary search finds the last interval that
 * finishes before the current one starts.</p>
 */
public final class IntervalRemove {

    private IntervalRemove() {
    }

    /** How many intervals can be kept so that no two share a point, taking the one that ends first. */
    public static int maxKeep(int[][] intervals) {
        int[][] sorted = sortedByEnd(intervals);
        int kept = 0;
        boolean started = false;
        int lastEnd = 0;
        for (int[] interval : sorted) {
            if (!started || interval[0] > lastEnd) {
                kept++;
                lastEnd = interval[1];
                started = true;
            }
        }
        return kept;
    }

    /** How many intervals have to be removed so that the rest share no point. */
    public static int removeCount(int[][] intervals) {
        return intervals.length - maxKeep(intervals);
    }

    /** The same keep count by trying every subset. */
    public static int maxKeepBrute(int[][] intervals) {
        int n = intervals.length;
        int best = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            int kept = 0;
            boolean ok = true;
            for (int i = 0; i < n && ok; i++) {
                if ((mask & (1 << i)) == 0) {
                    continue;
                }
                kept++;
                for (int j = i + 1; j < n && ok; j++) {
                    if ((mask & (1 << j)) == 0) {
                        continue;
                    }
                    if (intervals[i][0] <= intervals[j][1] && intervals[j][0] <= intervals[i][1]) {
                        ok = false;
                    }
                }
            }
            if (ok) {
                best = Math.max(best, kept);
            }
        }
        return best;
    }

    /**
     * The largest total weight of intervals that share no point.
     *
     * @param touchingAllowed whether an interval may start exactly when the previous one ends
     */
    public static int maxWeight(int[][] intervals, int[] weight, boolean touchingAllowed) {
        int n = intervals.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(intervals[one][1], intervals[other][1]));
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            ends[i] = intervals[order[i]][1];
        }
        int[] best = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int[] interval = intervals[order[i - 1]];
            int previous = lastIndexEndingBefore(ends, interval[0], touchingAllowed, i - 1);
            best[i] = Math.max(best[i - 1], weight[order[i - 1]] + best[previous + 1]);
        }
        return best[n];
    }

    /** The same weighted answer by comparing each interval with every earlier one. */
    public static int maxWeightByScan(int[][] intervals, int[] weight, boolean touchingAllowed) {
        int n = intervals.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(intervals[one][1], intervals[other][1]));
        int[] best = new int[n];
        for (int i = 0; i < n; i++) {
            best[i] = weight[order[i]];
            for (int j = 0; j < i; j++) {
                int end = intervals[order[j]][1];
                int start = intervals[order[i]][0];
                boolean fits = touchingAllowed ? end <= start : end < start;
                if (fits) {
                    best[i] = Math.max(best[i], best[j] + weight[order[i]]);
                }
            }
            if (i > 0) {
                best[i] = Math.max(best[i], best[i - 1]);
            }
        }
        return n == 0 ? 0 : best[n - 1];
    }

    /** The largest total weight of at most k intervals that share no point. */
    public static int maxWeightAtMost(int[][] intervals, int[] weight, int k) {
        int n = intervals.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(intervals[one][1], intervals[other][1]));
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            ends[i] = intervals[order[i]][1];
        }
        int[][] best = new int[n + 1][k + 1];
        for (int i = 1; i <= n; i++) {
            int[] interval = intervals[order[i - 1]];
            int previous = lastIndexEndingBefore(ends, interval[0], false, i - 1);
            for (int used = 0; used <= k; used++) {
                best[i][used] = best[i - 1][used];
                if (used > 0) {
                    best[i][used] = Math.max(best[i][used], weight[order[i - 1]] + best[previous + 1][used - 1]);
                }
            }
        }
        return best[n][k];
    }

    private static int lastIndexEndingBefore(int[] ends, int start, boolean touchingAllowed, int limit) {
        int low = 0;
        int high = limit;
        int found = -1;
        while (low < high) {
            int middle = (low + high) >>> 1;
            boolean fits = touchingAllowed ? ends[middle] <= start : ends[middle] < start;
            if (fits) {
                found = middle;
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return found;
    }

    /** A copy sorted on the right end, ties broken on the left end. */
    static int[][] sortedByEnd(int[][] intervals) {
        int[][] out = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            out[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(out, (one, other) ->
                one[1] != other[1] ? Integer.compare(one[1], other[1]) : Integer.compare(one[0], other[0]));
        return out;
    }
}
