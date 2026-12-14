package atlas.greedy;

/**
 * Finds the largest alternating sum of any subsequence, where even positions add and odd positions subtract.
 *
 * <p>The alternating sum of a subsequence is the sum of the differences between consecutive chosen values, with the
 * first value added in full, so choosing a subsequence is the same as choosing where to start and which rises to
 * collect. Adding the first value and then every positive step gives the largest possible sum, and that is the same
 * accounting as the stock row's positive rises.</p>
 *
 * <p>Trying every subsequence is the check.</p>
 */
public final class Q1911 {

    private Q1911() {
    }

    /** The largest alternating sum of any subsequence. */
    public static long maxAlternatingSum(int[] nums) {
        if (nums.length == 0) {
            return 0L;
        }
        long total = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                total += nums[i] - nums[i - 1];
            }
        }
        return total;
    }

    /** The same answer by trying every subsequence. */
    public static long brute(int[] nums) {
        if (nums.length > 14) {
            throw new IllegalArgumentException("too long to enumerate: " + nums.length);
        }
        long best = 0;
        for (int mask = 1; mask < (1 << nums.length); mask++) {
            long sum = 0;
            int picked = 0;
            for (int i = 0; i < nums.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += picked % 2 == 0 ? nums[i] : -nums[i];
                    picked++;
                }
            }
            best = Math.max(best, sum);
        }
        return best;
    }
}
