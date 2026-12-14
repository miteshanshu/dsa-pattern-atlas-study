package atlas.atmono;

import java.util.HashSet;
import java.util.Set;

/** 1695. Maximum Erasure Value: a window of distinct values with a running sum. */
public final class Q1695 {
    public int maximumUniqueSubarray(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int best = 0;
        int sum = 0;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            while (seen.contains(nums[right])) {
                seen.remove(nums[left]);
                sum -= nums[left];
                left++;
            }
            seen.add(nums[right]);
            sum += nums[right];
            best = Math.max(best, sum);
        }
        return best;
    }
}
