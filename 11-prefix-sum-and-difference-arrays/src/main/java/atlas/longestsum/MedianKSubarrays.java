package atlas.longestsum;

import java.util.HashMap;
import java.util.Map;

/** Standalone solution: counts of each balance on the left of k, then a walk to the right that matches balances 0 and 1. */
public final class MedianKSubarrays {
    public int countSubarrays(int[] nums, int k) {
        int n = nums.length, pivot = -1;
        for (int i = 0; i < n; i++) if (nums[i] == k) { pivot = i; break; }
        Map<Integer, Integer> left = new HashMap<>();
        left.put(0, 1);
        int balance = 0;
        for (int i = pivot - 1; i >= 0; i--) {
            balance += nums[i] > k ? 1 : -1;
            left.merge(balance, 1, Integer::sum);
        }
        balance = 0;
        long count = 0;
        for (int i = pivot; i < n; i++) {
            if (nums[i] != k) balance += nums[i] > k ? 1 : -1;
            count += left.getOrDefault(-balance, 0) + left.getOrDefault(1 - balance, 0);
        }
        return (int) count;
    }
}
