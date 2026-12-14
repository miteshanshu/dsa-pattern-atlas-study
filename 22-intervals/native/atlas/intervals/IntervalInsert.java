package atlas.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Inserts one closed interval into a list that is already sorted and merged, and reads runs of consecutive values.
 *
 * <p>The insert is one ordered walk in three stretches: the pieces that end before the new interval starts are
 * copied out untouched, the pieces that touch the new interval are absorbed into it, and the rest are copied after
 * it. Nothing is searched and nothing is sorted again, because the list is already in order and absorbing keeps it
 * so.</p>
 *
 * <p>The same walk reads a sorted list of numbers as runs: a value continues the current run when it is exactly one
 * past the last one, and starts a new run otherwise. Both readings depend on the input being ordered and on one
 * carried end.</p>
 */
public final class IntervalInsert {

    private IntervalInsert() {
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

    /** The same answer by appending the interval and merging the whole list again. */
    public static int[][] insertByAppendAndMerge(int[][] merged, int[] added) {
        int[][] both = new int[merged.length + 1][];
        for (int i = 0; i < merged.length; i++) {
            both[i] = new int[] {merged[i][0], merged[i][1]};
        }
        both[merged.length] = new int[] {added[0], added[1]};
        return IntervalMerge.merge(both);
    }

    /** How many pieces the list has once the interval is inserted. */
    public static int piecesAfterInsert(int[][] merged, int[] added) {
        return insert(merged, added).length;
    }

    /** The runs of consecutive values in a sorted list, as closed pairs. */
    public static int[][] runsOf(int[] sorted) {
        List<int[]> out = new ArrayList<>();
        int i = 0;
        while (i < sorted.length) {
            int start = sorted[i];
            int end = start;
            while (i + 1 < sorted.length && sorted[i + 1] == end + 1) {
                i++;
                end = sorted[i];
            }
            out.add(new int[] {start, end});
            i++;
        }
        return out.toArray(new int[0][]);
    }

    /** The runs of consecutive values written as "start->end", or as the single value when a run has one member. */
    public static String[] runLabels(int[] sorted) {
        int[][] runs = runsOf(sorted);
        String[] out = new String[runs.length];
        for (int i = 0; i < runs.length; i++) {
            out[i] = runs[i][0] == runs[i][1]
                    ? Integer.toString(runs[i][0])
                    : runs[i][0] + "->" + runs[i][1];
        }
        return out;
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
