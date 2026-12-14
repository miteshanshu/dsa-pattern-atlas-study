package atlas.intervals;

/** LeetCode 53 Maximum Subarray: keep the best sum ending here and the best sum seen. */
public final class Q53 {

    private Q53() {
    }

    /** The largest sum of a non-empty contiguous stretch. */
    public static int maxSubArray(int[] nums) {
        int best = nums[0];
        int endingHere = nums[0];
        for (int i = 1; i < nums.length; i++) {
            endingHere = Math.max(nums[i], endingHere + nums[i]);
            best = Math.max(best, endingHere);
        }
        return best;
    }
}
