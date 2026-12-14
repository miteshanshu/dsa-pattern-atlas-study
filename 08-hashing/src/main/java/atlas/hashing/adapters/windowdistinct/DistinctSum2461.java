package atlas.hashing.adapters.windowdistinct;

import java.util.HashMap;
import java.util.Map;

public final class DistinctSum2461 {
    public long maximumSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> live = new HashMap<>();
        long sum = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (right >= k) {
                int outgoing = nums[right - k];
                sum -= outgoing;
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            int incoming = nums[right];
            sum += incoming;
            live.put(incoming, live.getOrDefault(incoming, 0) + 1);
            if (right >= k - 1 && live.size() == k) best = Math.max(best, sum);
        }
        return best;
    }
}
