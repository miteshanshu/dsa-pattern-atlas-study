package atlas.greedy;

/**
 * Merges overlapping intervals, which is the row's own merge read on the official contract.
 *
 * <p>The list is sorted on the left end and scanned once, carrying the current right end. An interval that
 * starts at or before that end joins the current one, and its right end may push the current end further
 * right, which is why the maximum is taken rather than the last value seen.</p>
 */
public final class Q56 {

    private Q56() {
    }

    /** The merged intervals, sorted on the left end. */
    public static int[][] merge(int[][] intervals) {
        return MergeIntervals.merge(intervals);
    }

    /** The same answer from the point-covering reading. */
    public static int[][] brute(int[][] intervals) {
        return MergeIntervals.brute(intervals);
    }
}
