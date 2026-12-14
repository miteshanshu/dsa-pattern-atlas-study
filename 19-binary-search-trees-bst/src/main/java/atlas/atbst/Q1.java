package atlas.atbst;

import java.util.HashMap;
import java.util.Map;

/**
 * 1. Two Sum.
 *
 * <p>The array is not sorted, so the order cannot be used. Each value asks whether the value that
 * would complete the pair has already been read, which a map of the values seen answers in one
 * lookup.</p>
 */
public final class Q1 {

    private Q1() {
    }

    /** The two positions, counted from zero, whose values add to the target. */
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer other = seen.get(target - nums[i]);
            if (other != null) {
                return new int[] {other, i};
            }
            seen.put(nums[i], i);
        }
        return new int[0];
    }
}
