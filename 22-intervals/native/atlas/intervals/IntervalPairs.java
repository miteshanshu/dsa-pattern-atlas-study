package atlas.intervals;

import java.util.Arrays;

/**
 * Reads an interval as a start and an end, and answers the questions that only need those two numbers.
 *
 * <p>An interval is a pair: the first value is the start and the second is the end. Everything else follows from
 * comparing the pairs. Two intervals share a point exactly when the later start is not past the earlier end, one
 * interval sits inside another exactly when both of its numbers are inside, and the length of the shared part is
 * the earlier end minus the later start, floored at zero.</p>
 *
 * <p>A whole collection is handled by pairing the sorted starts with the sorted ends: the k-th smallest start and
 * the k-th smallest end describe the k-th piece of the union, so the union's size is read off without building it.
 * Marking every covered point is the check.</p>
 */
public final class IntervalPairs {

    private IntervalPairs() {
    }

    /** Whether two closed intervals share at least one point. */
    public static boolean overlaps(int[] one, int[] other) {
        return Math.max(one[0], other[0]) <= Math.min(one[1], other[1]);
    }

    /** How many points two closed intervals share. */
    public static long sharedLength(int[] one, int[] other) {
        long shared = Math.min(one[1], other[1]) - (long) Math.max(one[0], other[0]) + 1;
        return Math.max(0L, shared);
    }

    /** Whether the first closed interval holds every point of the second. */
    public static boolean contains(int[] outer, int[] inner) {
        return outer[0] <= inner[0] && inner[1] <= outer[1];
    }

    /** How many points the whole collection covers, pairing the sorted starts with the sorted ends. */
    public static long unionLength(int[][] intervals) {
        int n = intervals.length;
        if (n == 0) {
            return 0L;
        }
        long[] starts = new long[n];
        long[] ends = new long[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
        long total = 0;
        long runStart = starts[0];
        for (int i = 0; i < n; i++) {
            boolean last = i == n - 1;
            if (last || starts[i + 1] > ends[i]) {
                total += ends[i] - runStart + 1;
                if (!last) {
                    runStart = starts[i + 1];
                }
            }
        }
        return total;
    }

    /** How many of the first days are free of every meeting, with meetings given as closed intervals. */
    public static long freeDays(long days, int[][] meetings) {
        return days - unionLength(meetings);
    }

    /** The same count, by marking every covered day. */
    public static long unionLengthByMarking(int[][] intervals) {
        long lowest = Long.MAX_VALUE;
        long highest = Long.MIN_VALUE;
        for (int[] interval : intervals) {
            lowest = Math.min(lowest, interval[0]);
            highest = Math.max(highest, interval[1]);
        }
        if (intervals.length == 0) {
            return 0L;
        }
        boolean[] marked = new boolean[(int) (highest - lowest + 1)];
        for (int[] interval : intervals) {
            for (long point = interval[0]; point <= interval[1]; point++) {
                marked[(int) (point - lowest)] = true;
            }
        }
        long total = 0;
        for (boolean on : marked) {
            if (on) {
                total++;
            }
        }
        return total;
    }
}
