class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;
        for (int start = 0; start < n; start++) {
            if (nums[start] == 0) {
                continue;
            }
            boolean forward = nums[start] > 0;
            int slow = start;
            int fast = start;
            while (true) {
                slow = next(nums, slow);
                if ((nums[slow] > 0) != forward) {
                    break;
                }
                fast = next(nums, fast);
                if ((nums[fast] > 0) != forward) {
                    break;
                }
                fast = next(nums, fast);
                if ((nums[fast] > 0) != forward) {
                    break;
                }
                if (slow == fast) {
                    if (slow == next(nums, slow)) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private int next(int[] nums, int index) {
        int n = nums.length;
        return ((index + nums[index]) % n + n) % n;
    }
}
