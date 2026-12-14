package atlas.window.practice.exactdistinct;

import java.util.HashMap;
import java.util.Map;

public final class RedundantPrefix992 {
    public int subarraysWithKDistinct(int[] nums, int k) {
        Map<Integer,Integer> counts = new HashMap<>();
        int left = 0, redundant = 0;
        long total = 0;
        for (int value : nums) {
            counts.put(value, counts.getOrDefault(value, 0) + 1);
            if (counts.size() > k) {
                // Previous trimming left one copy of the first value.
                counts.remove(nums[left++]);
                redundant = 0;
            }
            while (counts.get(nums[left]) > 1) {
                int outgoing = nums[left++];
                counts.put(outgoing, counts.get(outgoing) - 1);
                redundant++;
            }
            if (counts.size() == k) total += redundant + 1L;
        }
        return Math.toIntExact(total);
    }
}
