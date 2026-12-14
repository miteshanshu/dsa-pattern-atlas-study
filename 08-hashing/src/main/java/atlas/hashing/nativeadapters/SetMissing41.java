package atlas.hashing.nativeadapters;

import java.util.Objects;

/** Mutates the input by placing each usable value at its home index. */
public class SetMissing41 {
    public int firstMissingPositive(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length == Integer.MAX_VALUE)
            throw new IllegalArgumentException("n+1cannot be returned as int");
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int home = nums[i] - 1;
                int displaced = nums[home];
                nums[home] = nums[i];
                nums[i] = displaced;
            }
        }
        for (int i = 0; i < n; i++) if (nums[i] != i + 1) return i + 1;
        return n + 1;
    }
}
