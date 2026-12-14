package atlas.rot;

/** 540. Single Element in a Sorted Array: every value appears twice but one, so the pairs tell the side. */
public final class Q540 {

    private Q540() {
    }

    /** The value that appears once, found by keeping the middle index on an even position. */
    public static int singleNonDuplicate(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("the array must hold at least one value");
        }
        int low = 0;
        int high = nums.length - 1;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (mid % 2 == 1) {
                mid--;
            }
            if (nums[mid] == nums[mid + 1]) {
                low = mid + 2;
            } else {
                high = mid;
            }
        }
        return nums[low];
    }
}
