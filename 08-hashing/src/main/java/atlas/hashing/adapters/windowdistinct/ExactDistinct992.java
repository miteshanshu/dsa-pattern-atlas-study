package atlas.hashing.adapters.windowdistinct;

import java.util.HashMap;
import java.util.Map;

public final class ExactDistinct992 {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return Math.toIntExact(atMost(nums, k) - atMost(nums, k - 1));
    }

    private long atMost(int[] nums, int limit) {
        if (limit <= 0) return 0;
        Map<Integer, Integer> live = new HashMap<>();
        int left = 0;
        long total = 0;
        for (int right = 0; right < nums.length; right++) {
            int incoming = nums[right];
            live.put(incoming, live.getOrDefault(incoming, 0) + 1);
            while (live.size() > limit) {
                int outgoing = nums[left++];
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            total += (long) right - left + 1;
        }
        return total;
    }
}
