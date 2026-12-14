package atlas.athp;

/** LeetCode 462. Minimum Moves to Equal Array Elements II. */
public final class Q462 {

    private Q462() {
    }

    /**
     * The fewest single-step moves that make every value equal.
     *
     * <p>Moving every value to some target costs the sum of the distances to it, and that sum is
     * smallest at the median of the values. The median is a selection rather than a sort, so a
     * partition finds it and one pass then adds the distances.</p>
     */
    public static int minMoves2(int[] nums) {
        int middle = nums.length / 2;
        int median = KthSmallest.byQuickselect(nums, middle + 1).value();
        long moves = 0;
        for (int value : nums) {
            moves += Math.abs((long) value - median);
        }
        return (int) moves;
    }
}
