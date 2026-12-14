class Solution {
    public int search(int[] nums, int target) {
        return find(nums, 0, nums.length - 1, target);
    }
    private int find(int[] nums, int low, int high, int target) {
        if (low > high) return -1;
        int middle = low + (high - low) / 2;
        if (nums[middle] == target) return middle;
        if (nums[middle] < target) return find(nums, middle + 1, high, target);
        return find(nums, low, middle - 1, target);
    }
}
