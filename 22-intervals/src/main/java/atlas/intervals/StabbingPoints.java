package atlas.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Interval stabbing: the fewest points that every interval contains.
 *
 * <p>Sorting by the end puts the interval that frees its stretch earliest first, so a point placed
 * at its end stabs it and every interval that starts no later than that end. That is the same
 * order the selection reading uses, and the two answers are different: stabbing keeps the points
 * and lets the intervals go, while selection keeps the intervals and lets the points go.
 */
public final class StabbingPoints {

    private StabbingPoints() {
    }

    /** Fewest points so that every closed interval contains at least one of them. */
    public static int minPoints(int[][] intervals) {
        return pointsUsed(intervals).length;
    }

    /** The points the greedy places, each at the end of the first interval it still has to stab. */
    public static int[] pointsUsed(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0];
        }
        int[][] sorted = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            sorted[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[1]));
        List<Integer> points = new ArrayList<>();
        int placed = Integer.MIN_VALUE;
        boolean any = false;
        for (int[] interval : sorted) {
            if (!any || interval[0] > placed) {
                placed = interval[1];
                any = true;
                points.add(placed);
            }
        }
        int[] out = new int[points.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = points.get(i);
        }
        return out;
    }

    /** Most closed intervals that can be kept without sharing a point, the selection answer. */
    public static int maxNonOverlapping(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return 0;
        }
        int[][] sorted = new int[intervals.length][];
        for (int i = 0; i < intervals.length; i++) {
            sorted[i] = new int[] {intervals[i][0], intervals[i][1]};
        }
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[1]));
        int kept = 0;
        int lastEnd = Integer.MIN_VALUE;
        boolean any = false;
        for (int[] interval : sorted) {
            if (!any || interval[0] > lastEnd) {
                kept++;
                lastEnd = interval[1];
                any = true;
            }
        }
        return kept;
    }

    /** Whether every interval contains at least one of the points. */
    public static boolean stabsAll(int[][] intervals, int[] points) {
        for (int[] interval : intervals) {
            boolean hit = false;
            for (int point : points) {
                if (point >= interval[0] && point <= interval[1]) {
                    hit = true;
                    break;
                }
            }
            if (!hit) {
                return false;
            }
        }
        return true;
    }
}
