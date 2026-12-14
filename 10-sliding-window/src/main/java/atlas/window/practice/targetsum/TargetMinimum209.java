package atlas.window.practice.targetsum;

public final class TargetMinimum209 {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0, best = 0;
        long sum = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                int length = right - left + 1;
                if (best == 0 || length < best) best = length;
                sum -= nums[left++];
            }
        }
        return best;
    }
}
