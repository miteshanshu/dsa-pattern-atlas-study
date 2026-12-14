package atlas.searching;

import java.util.Objects;
import java.util.function.IntPredicate;

/** Explicit checked adapters, not the judge's logarithmic implementation boundary. */
public final class SearchInsertJudge {
    private SearchInsertJudge() { }
    public static int searchInsert35(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length < 1 || nums.length > 10000 || target < -10000 || target > 10000)
            throw new IllegalArgumentException("35 domain");
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < -10000 || nums[i] > 10000 || (i > 0 && nums[i - 1] >= nums[i]))
                throw new IllegalArgumentException("35 requires bounded strictly ascending values");
        }
        return SearchInsertPosition.position(nums, 0, nums.length, target);
    }
    /** Stable monotone callback with at least one true on [1,n] is required. */
    public static int firstBad278(int n, IntPredicate isBadVersion) {
        Objects.requireNonNull(isBadVersion, "isBadVersion");
        if (n < 1) throw new IllegalArgumentException("n");
        int low = 1, high = n;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (isBadVersion.test(middle)) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
