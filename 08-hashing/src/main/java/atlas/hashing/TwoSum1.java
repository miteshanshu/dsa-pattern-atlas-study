package atlas.hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
public final class TwoSum1 {
    public int[] twoSum(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums");
        Map<Integer, Integer> first = new HashMap<>();
        for (int right=0;right<nums.length;right++) {
            long needed = (long)target - nums[right];
            if (needed>=Integer.MIN_VALUE && needed<=Integer.MAX_VALUE) {
                Integer left = first.get((int)needed);
                if (left!=null) return new int[]{left,right};
            }
            first.putIfAbsent(nums[right],right);
        }
        throw new IllegalArgumentException("no pair");
    }
}
