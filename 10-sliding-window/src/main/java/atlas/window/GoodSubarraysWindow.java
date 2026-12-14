package atlas.window;

import java.util.HashMap;
import java.util.Map;

/** Standalone solution: count subarrays that hold at least k equal-value index pairs. */
public final class GoodSubarraysWindow {
    public long countGood(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        long pairs = 0, total = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            int f = freq.merge(nums[right], 1, Integer::sum);
            pairs += f - 1;
            while (pairs >= k) {
                int g = freq.merge(nums[left++], -1, Integer::sum);
                pairs -= g;
                total += nums.length - right;
            }
        }
        return total;
    }
}
