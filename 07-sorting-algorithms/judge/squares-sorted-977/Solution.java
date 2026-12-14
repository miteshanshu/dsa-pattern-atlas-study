class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] result = new int[nums.length];
        int left = 0, right = nums.length - 1;
        for (int out = result.length - 1; out >= 0; out--) {
            int a = nums[left] * nums[left];
            int b = nums[right] * nums[right];
            if (a > b) { result[out] = a; left++; }
            else { result[out] = b; right--; }
        }
        return result;
    }
}
