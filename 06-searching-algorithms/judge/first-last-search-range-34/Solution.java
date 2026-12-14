class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = endpoint(nums, target, true);
        return first == -1 ? new int[]{-1, -1} : new int[]{first, endpoint(nums, target, false)};
    }
    private static int endpoint(int[] nums, int target, boolean first) {
        int low = 0, high = nums.length, saved = -1;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] == target) saved = middle;
            if (nums[middle] > target || (first && nums[middle] == target)) high = middle;
            else low = middle + 1;
        }
        return saved;
    }
}
