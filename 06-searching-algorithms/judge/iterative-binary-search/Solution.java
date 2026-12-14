class Solution {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length;
        while (left < right) {
            int center = left + (right - left) / 2;
            if (nums[center] == target) return center;
            if (nums[center] > target) right = center;
            else left = center + 1;
        }
        return -1;
    }
}
