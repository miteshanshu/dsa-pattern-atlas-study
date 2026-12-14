package atlas.window.adapters.p2653;

public final class SubarrayBeauty2653 {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        int[] negativeCounts = new int[50];
        int[] result = new int[nums.length - k + 1];
        for (int right = 0; right < nums.length; right++) {
            if (right >= k && nums[right - k] < 0) negativeCounts[nums[right - k] + 50]--;
            if (nums[right] < 0) negativeCounts[nums[right] + 50]++;
            if (right < k - 1) continue;
            int remaining = x;
            for (int bucket = 0; bucket < 50; bucket++) {
                remaining -= negativeCounts[bucket];
                if (remaining <= 0) { result[right - k + 1] = bucket - 50; break; }
            }
        }
        return result;
    }
}
