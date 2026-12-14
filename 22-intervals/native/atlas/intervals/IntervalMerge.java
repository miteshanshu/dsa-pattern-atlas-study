package atlas.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Merges a list of closed intervals into the fewest intervals that cover the same points.
 *
 * <p>Sorting on the left end puts every interval that could join the current one next to it, so one scan decides
 * each join by comparing the next start with the carried end. Absorbing costs nothing: the union of two intervals
 * that share a point is one interval, and no later choice needs them apart. When the next start is past the carried
 * end, no later interval can bridge the gap either, because the list is sorted, so the piece is finished.</p>
 *
 * <p>The row uses closed intervals, so two intervals that meet at one point are one piece. Joining any two
 * overlapping intervals until none are left is the check on the single scan.</p>
 */
public final class IntervalMerge {

    private IntervalMerge() {
    }

    /** The union as the fewest closed intervals, sorted on the left end and absorbed in one scan. */
    public static int[][] merge(int[][] intervals) {
        int[][] sorted = sortedByStart(intervals);
        List<int[]> out = new ArrayList<>();
        int[] current = null;
        for (int[] interval : sorted) {
            if (current == null) {
                current = new int[] {interval[0], interval[1]};
            } else if (interval[0] <= current[1]) {
                current[1] = Math.max(current[1], interval[1]);
            } else {
                out.add(current);
                current = new int[] {interval[0], interval[1]};
            }
        }
        if (current != null) {
            out.add(current);
        }
        return out.toArray(new int[0][]);
    }

    /** The same union by joining any two intervals that share a point until none are left. */
    public static int[][] mergeByRepair(int[][] intervals) {
        List<int[]> pieces = new ArrayList<>();
        for (int[] interval : intervals) {
            pieces.add(new int[] {interval[0], interval[1]});
        }
        boolean joined = true;
        while (joined) {
            joined = false;
            search:
            for (int i = 0; i < pieces.size(); i++) {
                for (int j = i + 1; j < pieces.size(); j++) {
                    int[] one = pieces.get(i);
                    int[] other = pieces.get(j);
                    if (one[0] <= other[1] && other[0] <= one[1]) {
                        pieces.set(i, new int[] {Math.min(one[0], other[0]), Math.max(one[1], other[1])});
                        pieces.remove(j);
                        joined = true;
                        break search;
                    }
                }
            }
        }
        int[][] out = pieces.toArray(new int[0][]);
        Arrays.sort(out, (one, other) ->
                one[0] != other[0] ? Integer.compare(one[0], other[0]) : Integer.compare(one[1], other[1]));
        return out;
    }

    /** How many points the union covers, counting a shared point once. */
    public static int coveredPoints(int[][] intervals) {
        int total = 0;
        for (int[] piece : merge(intervals)) {
            total += piece[1] - piece[0] + 1;
        }
        return total;
    }

    /** The same count by marking every covered point. */
    public static int coveredPointsByMarking(int[][] intervals) {
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int[] interval : intervals) {
            low = Math.min(low, interval[0]);
            high = Math.max(high, interval[1]);
        }
        if (low > high) {
            return 0;
        }
        boolean[] covered = new boolean[high - low + 1];
        for (int[] interval : intervals) {
            for (int point = interval[0]; point <= interval[1]; point++) {
                covered[point - low] = true;
            }
        }
        int total = 0;
        for (boolean point : covered) {
            if (point) {
                total++;
            }
        }
        return total;
    }

    /** The largest number of intervals that share one point. */
    public static int maxDepth(int[][] intervals) {
        int best = 0;
        for (int[] probe : intervals) {
            int depth = 0;
            for (int[] interval : intervals) {
                if (interval[0] <= probe[0] && probe[0] <= interval[1]) {
                    depth++;
                }
            }
            best = Math.max(best, depth);
        }
        return best;
    }

    /** Inserts one closed interval into a list that is already sorted and merged, in one pass. */
    public static int[][] insert(int[][] merged, int[] added) {
        List<int[]> out = new ArrayList<>();
        int i = 0;
        while (i < merged.length && merged[i][1] < added[0]) {
            out.add(new int[] {merged[i][0], merged[i][1]});
            i++;
        }
        int start = added[0];
        int end = added[1];
        while (i < merged.length && merged[i][0] <= end) {
            start = Math.min(start, merged[i][0]);
            end = Math.max(end, merged[i][1]);
            i++;
        }
        out.add(new int[] {start, end});
        while (i < merged.length) {
            out.add(new int[] {merged[i][0], merged[i][1]});
            i++;
        }
        return out.toArray(new int[0][]);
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
