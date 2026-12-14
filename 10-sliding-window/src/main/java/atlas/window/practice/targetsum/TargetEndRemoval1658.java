package atlas.window.practice.targetsum;

public final class TargetEndRemoval1658 {
    public int minOperations(int[] nums, int x) {
        long total = 0;
        for (int value : nums) total += value;
        long keep = total - x;
        if (keep < 0) return -1;
        // Official values are strictly positive, so only an empty middle sums to zero.
        if (keep == 0) return nums.length;
        int left = 0, longest = -1;
        long sum = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > keep) sum -= nums[left++];
            if (sum == keep) longest = Math.max(longest, right - left + 1);
        }
        return longest < 0 ? -1 : nums.length - longest;
    }
}
