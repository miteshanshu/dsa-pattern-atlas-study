package atlas.window.practice.exactdistinct;

public final class BinarySum930 {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return Math.toIntExact(atMost(nums, goal) - atMost(nums, goal - 1));
    }

    private long atMost(int[] nums, int limit) {
        if (limit < 0) return 0;
        int left = 0, sum = 0;
        long total = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > limit) sum -= nums[left++];
            total += right - left + 1;
        }
        return total;
    }
}
