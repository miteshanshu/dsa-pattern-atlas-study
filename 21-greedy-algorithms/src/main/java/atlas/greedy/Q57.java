package atlas.greedy;

/**
 * Inserts one interval into a sorted, non-overlapping list and merges whatever it touches.
 *
 * <p>The single pass copies every interval that ends before the new one starts, absorbs every interval that
 * starts before the growing end, and copies the rest. The second reading appends the interval and merges the
 * whole list again, which is slower but needs no case analysis.</p>
 */
public final class Q57 {

    private Q57() {
    }

    /** The list after the insertion, merged. */
    public static int[][] insert(int[][] intervals, int[] added) {
        return MergeIntervals.insert(intervals, added);
    }

    /** The same answer by appending and merging. */
    public static int[][] insertByMerge(int[][] intervals, int[] added) {
        return MergeIntervals.insertByMerge(intervals, added);
    }
}
