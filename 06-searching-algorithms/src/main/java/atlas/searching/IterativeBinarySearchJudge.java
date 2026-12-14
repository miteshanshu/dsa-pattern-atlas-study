package atlas.searching;

import java.util.Objects;

public final class IterativeBinarySearchJudge {
    private IterativeBinarySearchJudge() { }
    public static int search704(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length < 1 || nums.length > 10_000 || target <= -10_000 || target >= 10_000)
            throw new IllegalArgumentException("outside 704 domain");
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] <= -10_000 || nums[i] >= 10_000 || (i > 0 && nums[i - 1] >= nums[i]))
                throw new IllegalArgumentException("unique ascending values required");
        }
        return IterativeBinarySearch.closed(nums, 0, nums.length, target);
    }
}
