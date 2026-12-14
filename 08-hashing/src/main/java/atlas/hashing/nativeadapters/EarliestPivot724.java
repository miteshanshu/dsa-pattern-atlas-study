package atlas.hashing.nativeadapters;

import java.util.Objects;

public class EarliestPivot724 {
    public int pivotIndex(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        long total = 0;
        for (int value : nums) total += value;
        long left = 0;
        for (int i = 0; i < nums.length; i++) {
            if (left == total - left - nums[i]) return i;
            left += nums[i];
        }
        return -1;
    }
}
