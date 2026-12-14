package atlas.hashing.adapters.windowdistinct;

import java.util.HashMap;
import java.util.Map;

public final class NearbyDuplicate219 {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> live = new HashMap<>();
        for (int right = 0; right < nums.length; right++) {
            if (right > k) {
                int outgoing = nums[right - k - 1];
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            if (live.containsKey(nums[right])) return true;
            live.put(nums[right], 1);
        }
        return false;
    }
}
