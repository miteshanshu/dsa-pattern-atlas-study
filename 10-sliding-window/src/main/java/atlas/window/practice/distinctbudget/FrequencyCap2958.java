package atlas.window.practice.distinctbudget;

import java.util.HashMap;
import java.util.Map;

public class FrequencyCap2958 {
    public int maxSubarrayLength(int[] nums, int k) {
        Map<Integer,Integer> counts = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            int incoming = nums[right];
            counts.put(incoming, counts.getOrDefault(incoming, 0) + 1);
            while (counts.get(incoming) > k) {
                int old = nums[left++], next = counts.get(old) - 1;
                if (next == 0) counts.remove(old);
                else counts.put(old, next);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
