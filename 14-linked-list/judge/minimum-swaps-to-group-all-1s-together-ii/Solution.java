class Solution {
    public int minSwaps(int[] nums) {
        int ones = 0;
        for (int value : nums) {
            ones += value;
        }
        if (ones == 0 || ones == nums.length) {
            return 0;
        }
        int n = nums.length;
        int inWindow = 0;
        for (int i = 0; i < ones; i++) {
            inWindow += nums[i];
        }
        int best = inWindow;
        for (int end = ones; end < n + ones - 1; end++) {
            inWindow += nums[end % n];
            inWindow -= nums[(end - ones) % n];
            best = Math.max(best, inWindow);
        }
        return ones - best;
    }
}
