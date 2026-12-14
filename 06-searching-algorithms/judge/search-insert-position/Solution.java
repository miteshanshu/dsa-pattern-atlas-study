class Solution {
    public int searchInsert(int[] nums, int target) {
        int low = 0, high = nums.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] >= target) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
