package atlas.intervals;

import java.util.Arrays;

/**
 * Puts intervals in an order, and reads the answer off the order that fits the question.
 *
 * <p>An interval list becomes easy once it is sorted, and the key is the whole technique. Sorting on the right end
 * answers questions about how many intervals fit: the interval that ends first leaves the most room, so keeping it
 * cannot be worse than keeping any other, and the same argument repeats on what is left. Sorting on the left end
 * answers questions about coverage and containment, because a covering interval never starts later than the
 * interval it covers.</p>
 *
 * <p>The row uses closed intervals, so two intervals that meet at a point are not both kept. Trying every subset
 * is the check on the count.</p>
 */
public final class IntervalOrder {

    private IntervalOrder() {
    }

    /** A copy sorted on the left end, ties broken on the right end. */
    public static int[][] sortedByStart(int[][] intervals) {
        int[][] out = copy(intervals);
        Arrays.sort(out, (one, other) ->
                one[0] != other[0] ? Integer.compare(one[0], other[0]) : Integer.compare(one[1], other[1]));
        return out;
    }

    /** A copy sorted on the right end, ties broken on the left end. */
    public static int[][] sortedByEnd(int[][] intervals) {
        int[][] out = copy(intervals);
        Arrays.sort(out, (one, other) ->
                one[1] != other[1] ? Integer.compare(one[1], other[1]) : Integer.compare(one[0], other[0]));
        return out;
    }

    /** How many intervals can be kept so that no two of them share a point, taking the one that ends first. */
    public static int maxDisjoint(int[][] intervals) {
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

    /** How many neighbouring pairs share a point once the list is sorted on the left end. */
    public static int adjacentOverlaps(int[][] intervals) {
        int[][] sorted = sortedByStart(intervals);
        int touching = 0;
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= sorted[i - 1][1]) {
                touching++;
            }
        }
        return touching;
    }

    /** The largest number of pairwise disjoint intervals, by trying every subset. */
    public static int brute(int[][] intervals) {
        int n = intervals.length;
        int best = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (Integer.bitCount(mask) <= best) {
                continue;
            }
            if (disjoint(intervals, mask)) {
                best = Integer.bitCount(mask);
            }
        }
        return best;
    }

    private static boolean disjoint(int[][] intervals, int mask) {
        for (int i = 0; i < intervals.length; i++) {
            if ((mask & (1 << i)) == 0) {
                continue;
            }
            for (int j = i + 1; j < intervals.length; j++) {
                if ((mask & (1 << j)) == 0) {
                    continue;
                }
                if (intervals[i][0] <= intervals[j][1] && intervals[j][0] <= intervals[i][1]) {
                    return false;
                }
            }
        }
        return true;
    }

    private static int[][] copy(int[][] intervals) {
        int[][] out = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            out[i] = intervals[i].clone();
        }
        return out;
    }
}
