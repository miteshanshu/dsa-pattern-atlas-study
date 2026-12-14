package atlas.rot;

/** 34. Find First and Last Position: two boundary searches on a sorted array that may hold duplicates. */
public final class Q34 {

    private Q34() {
    }

    /** The first and last index of the target, or two minus ones when it is absent. */
    public static int[] searchRange(int[] nums, int target) {
        if (nums == null) {
            throw new IllegalArgumentException("the array must not be null");
        }
        int first = boundary(nums, target, true);
        if (first < 0) {
            return new int[] {-1, -1};
        }
        return new int[] {first, boundary(nums, target, false)};
    }

    private static int boundary(int[] nums, int target, boolean first) {
        int low = 0;
        int high = nums.length - 1;
        int found = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                found = mid;
                if (first) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return found;
    }
}
