package atlas.atbst;

/** LeetCode 34. Find First and Last Position of Element in Sorted Array. */
public final class Q34 {

    private Q34() {
    }

    /**
     * The first and the last position of a value, which are its floor and its ceiling in the array.
     *
     * <p>Two descents answer it. The first finds the first position whose value is not below the
     * target, which is the floor boundary, and the second finds the first position above it, whose
     * predecessor is the last occurrence.</p>
     */
    public static int[] searchRange(int[] nums, int target) {
        int first = lowerBound(nums, target);
        if (first == nums.length || nums[first] != target) {
            return new int[] {-1, -1};
        }
        return new int[] {first, upperBound(nums, target) - 1};
    }

    /** The first index whose value is not below the target, or the length when there is none. */
    static int lowerBound(int[] nums, int target) {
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

    /** The first index whose value is above the target, or the length when there is none. */
    static int upperBound(int[] nums, int target) {
        int low = 0;
        int high = nums.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] <= target) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }
}
