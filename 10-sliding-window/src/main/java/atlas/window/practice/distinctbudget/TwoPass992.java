package atlas.window.practice.distinctbudget;

import java.util.HashMap;
import java.util.Map;

public class TwoPass992 {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return Math.toIntExact(atMost(nums, k) - atMost(nums, k - 1));
    }

    private long atMost(int[] nums, int k) {
        Map<Integer,Integer> counts = new HashMap<>();
        int left = 0;
        long total = 0;
        for (int right = 0; right < nums.length; right++) {
            counts.put(nums[right], counts.getOrDefault(nums[right], 0) + 1);
            while (counts.size() > k) {
                int old = nums[left++], next = counts.get(old) - 1;
                if (next == 0) counts.remove(old);
                else counts.put(old, next);
            }
            total += right - left + 1;
        }
        return total;
    }
}
