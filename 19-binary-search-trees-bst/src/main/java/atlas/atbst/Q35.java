package atlas.atbst;

/** LeetCode 35. Search Insert Position. */
public final class Q35 {

    private Q35() {
    }

    /**
     * The index where the target belongs, which is the first position not below it.
     *
     * <p>That position is the ceiling of the target in the array: every value before it is
     * smaller, every value from it on is not smaller, and the index itself is the answer whether
     * the value is present or not.</p>
     */
    public static int searchInsert(int[] nums, int target) {
        int low = 0;
        int high = nums.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] < target) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }
}
