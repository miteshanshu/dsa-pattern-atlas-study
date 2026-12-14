package atlas.window.adapters.p643;

public final class MaximumAverage643 {
    public double findMaxAverage(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums, "nums");
        if (k <= 0 || k > nums.length) throw new IllegalArgumentException("invalid width");
        long sum = 0;
        for (int i = 0; i < k; i++) sum += nums[i];
        long best = sum;
        for (int right = k; right < nums.length; right++) {
            sum -= nums[right - k];
            sum += nums[right];
            best = Math.max(best, sum);
        }
        return (double) best / k;
    }
}
