package atlas.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Merges overlapping and touching intervals, and inserts one interval into a sorted list.
 *
 * <p>Two intervals merge when the next one starts at or before the end of the current one, so [1, 2] and
 * [2, 3] become [1, 3]. That is the opposite of the previous row's rule, where touching intervals were kept
 * apart, and it is what the word merge means: the union of two closed intervals that share an endpoint is one
 * interval.</p>
 *
 * <p>Sorting on the left end puts every interval that could join the current one next to it, so a single scan
 * that carries the current end does the whole job. Inserting into a list that is already sorted is the same
 * scan with one interval held aside: everything that ends before the new interval starts is copied, everything
 * that touches it is absorbed, and the rest is copied after.</p>
 */
public final class MergeIntervals {

    private MergeIntervals() {
    }

    /** Merges overlapping and touching intervals, sorted on the left end. */
    public static int[][] merge(int[][] intervals) {
        if (intervals.length == 0) {
            return new int[0][];
        }
        int[][] sorted = byStart(intervals);
        List<int[]> out = new ArrayList<>();
        int[] current = {sorted[0][0], sorted[0][1]};
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= current[1]) {
                current[1] = Math.max(current[1], sorted[i][1]);
            } else {
                out.add(current);
                current = new int[] {sorted[i][0], sorted[i][1]};
            }
        }
        out.add(current);
        return out.toArray(new int[0][]);
    }

    /** Inserts one interval into a list that is already sorted and merged, in a single pass. */
    public static int[][] insert(int[][] sorted, int[] added) {
        List<int[]> out = new ArrayList<>();
        int i = 0;
        while (i < sorted.length && sorted[i][1] < added[0]) {
            out.add(new int[] {sorted[i][0], sorted[i][1]});
            i++;
        }
        int start = added[0];
        int end = added[1];
        while (i < sorted.length && sorted[i][0] <= end) {
            start = Math.min(start, sorted[i][0]);
            end = Math.max(end, sorted[i][1]);
            i++;
        }
        out.add(new int[] {start, end});
        while (i < sorted.length) {
            out.add(new int[] {sorted[i][0], sorted[i][1]});
            i++;
        }
        return out.toArray(new int[0][]);
    }

    /** The same insertion by adding the interval and merging the whole list again. */
    public static int[][] insertByMerge(int[][] sorted, int[] added) {
        int[][] joined = Arrays.copyOf(sorted, sorted.length + 1);
        joined[sorted.length] = added;
        return merge(joined);
    }

    /**
     * The merged list by marking every covered half step and reading the runs back.
     *
     * <p>The grid is doubled so that a gap of one between two closed intervals stays visible: [0, 6] and [7, 9]
     * are disjoint, but their integer points are contiguous, and only the half steps between them tell the two
     * readings apart. Only for small coordinates.</p>
     */
    public static int[][] brute(int[][] intervals) {
        if (intervals.length == 0) {
            return new int[0][];
        }
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int[] interval : intervals) {
            low = Math.min(low, interval[0]);
            high = Math.max(high, interval[1]);
        }
        boolean[] covered = new boolean[2 * (high - low) + 1];
        for (int[] interval : intervals) {
            for (int p = 2 * (interval[0] - low); p <= 2 * (interval[1] - low); p++) {
                covered[p] = true;
            }
        }
        List<int[]> out = new ArrayList<>();
        int i = 0;
        while (i < covered.length) {
            if (!covered[i]) {
                i++;
                continue;
            }
            int start = i;
            while (i + 1 < covered.length && covered[i + 1]) {
                i++;
            }
            out.add(new int[] {low + start / 2, low + i / 2});
            i++;
        }
        return out.toArray(new int[0][]);
    }

    static int[][] byStart(int[][] intervals) {
        int[][] sorted = Arrays.copyOf(intervals, intervals.length);
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[0]).thenComparingInt(a -> a[1]));
        return sorted;
    }
}
