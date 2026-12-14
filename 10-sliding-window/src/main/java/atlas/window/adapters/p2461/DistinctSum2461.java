package atlas.window.adapters.p2461;

public final class DistinctSum2461 {
    public long maximumSubarraySum(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums, "nums");
        if (k <= 0 || k > nums.length) throw new IllegalArgumentException("invalid width");
        // The judge requires positive values; zero means no eligible window.
        java.util.Map<Integer, Integer> frequency = new java.util.HashMap<>();
        long sum = 0;
        long best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (right >= k) {
                int outgoing = nums[right - k];
                sum -= outgoing;
                int remaining = frequency.get(outgoing) - 1;
                if (remaining == 0) frequency.remove(outgoing);
                else frequency.put(outgoing, remaining);
            }
            int incoming = nums[right];
            sum += incoming;
            frequency.put(incoming, frequency.getOrDefault(incoming, 0) + 1);
            if (right >= k - 1 && frequency.size() == k) best = Math.max(best, sum);
        }
        return best;
    }
}
