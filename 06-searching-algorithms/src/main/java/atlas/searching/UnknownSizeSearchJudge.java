package atlas.searching;

import java.util.Objects;

/** Checked free practice adapters. Validation costs linear time. */
public final class UnknownSizeSearchJudge {
    private UnknownSizeSearchJudge() { }
    public static int binarySearch704(int[] nums, int target) {
        validate(nums, target, -9999, 9999);
        return UnknownSizeSearch.firstIndexOf(UnknownSizeSearch.checkedArray(nums), target);
    }
    public static int searchInsert35(int[] nums, int target) {
        validate(nums, target, -10000, 10000);
        return UnknownSizeSearch.lowerBound(UnknownSizeSearch.checkedArray(nums), target);
    }
    private static void validate(int[] nums, int target, int min, int max) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length < 1 || nums.length > 10000 || target < min || target > max)
            throw new IllegalArgumentException("official domain");
        for (int i = 0; i < nums.length; i++)
            if (nums[i] < min || nums[i] > max || (i > 0 && nums[i - 1] >= nums[i]))
                throw new IllegalArgumentException("official order or values");
    }
}
