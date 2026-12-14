package atlas.rot;

/** Search a rotated sorted array that may hold duplicates: one half is always sorted, so halve the other way. */
public final class RotatedSearch {

    private RotatedSearch() {
    }

    /** Whether the target is in the array. Duplicates can hide which half is sorted, so equal ends are trimmed. */
    public static boolean contains(int[] nums, int target) {
        if (nums == null) {
            throw new IllegalArgumentException("the array must not be null");
        }
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                return true;
            }
            if (nums[low] == nums[mid] && nums[mid] == nums[high]) {
                low++;
                high--;
            } else if (nums[low] <= nums[mid]) {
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
        return false;
    }
}
