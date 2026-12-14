package atlas.searching;

import java.util.Arrays;
import java.util.Objects;
import java.util.function.IntPredicate;

/** Checked official-domain wrappers. Validation costs are separate from judge algorithms. */
public final class LowerBoundJudge {
    private LowerBoundJudge() { }
    public static int searchInsert(int[] nums, int target) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length < 1 || nums.length > 10000 || target < -10000 || target > 10000)
            throw new IllegalArgumentException("official 35 domain");
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < -10000 || nums[i] > 10000 || (i > 0 && nums[i - 1] >= nums[i]))
                throw new IllegalArgumentException("official 35 array");
        }
        return LowerBound.iterative(nums, 0, nums.length, target);
    }
    /** Caller supplies the guaranteed monotonic bad-version API with at least one bad version. */
    public static int firstBadVersion(int n, IntPredicate isBadVersion) {
        Objects.requireNonNull(isBadVersion, "isBadVersion");
        if (n < 1) throw new IllegalArgumentException("n must be positive");
        // Zero-based candidates avoid constructing n+1 when n is Integer.MAX_VALUE.
        return LowerBound.firstTrue(0, n, i -> isBadVersion.test(i + 1)) + 1;
    }
    public static int[] successfulPairs(int[] spells, int[] potions, long success) {
        positive(spells); positive(potions);
        if (success < 1 || success > 10000000000L)
            throw new IllegalArgumentException("official success range");
        int[] sorted = potions.clone();
        Arrays.sort(sorted);
        int[] result = new int[spells.length];
        for (int i = 0; i < spells.length; i++) {
            int spell = spells[i];
            int boundary = LowerBound.firstTrue(0, sorted.length,
                    j -> (long) spell * sorted[j] >= success);
            result[i] = sorted.length - boundary;
        }
        return result;
    }
    private static void positive(int[] values) {
        Objects.requireNonNull(values, "values");
        if (values.length < 1 || values.length > 100000)
            throw new IllegalArgumentException("official array length");
        for (int value : values) if (value < 1 || value > 100000)
            throw new IllegalArgumentException("official positive values");
    }
}
