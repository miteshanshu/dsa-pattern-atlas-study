package atlas.intervals;

/**
 * Writes the runs of consecutive numbers in a sorted list.
 *
 * <p>A run continues while the next number is exactly one past the current one, so one walk over the sorted list
 * collects them all. The reading is the same ordered walk the insert uses: carry the end of the open run and compare
 * the next value with it.</p>
 */
public final class Q228 {

    /** The runs of consecutive numbers, each written as "start->end" or as the single value when a run has one. */
    public static String[] summaryRanges(int[] nums) {
        return IntervalInsert.runLabels(nums);
    }
}
