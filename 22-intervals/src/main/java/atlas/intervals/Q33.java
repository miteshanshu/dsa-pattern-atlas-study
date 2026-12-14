package atlas.intervals;

/**
 * LeetCode 33 Search in Rotated Sorted Array: find a target in a sorted array that was rotated,
 * or report that it is absent.
 *
 * <p>One comparison of the middle with the ends says which half is still sorted, and the target's
 * range decides which half to keep, so the search stays logarithmic.
 */
public final class Q33 {

    private Q33() {
    }

    /** The index of the target, or -1 when it is not in the array. */
    public static int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[low] <= nums[mid]) {
                if (nums[low] <= target && target < nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }
}
