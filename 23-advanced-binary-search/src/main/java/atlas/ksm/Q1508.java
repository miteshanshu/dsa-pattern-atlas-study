package atlas.ksm;

/** Range sum of sorted subarray sums: two searches on a value, each counting window sums at or below it. */
public final class Q1508 {

    private static final int MOD = 1_000_000_007;

    private Q1508() {
    }

    public static int rangeSum(int[] nums, int n, int left, int right) {
        long upToRight = sumOfSmallest(nums, right);
        long upToLeft = sumOfSmallest(nums, left - 1);
        return (int) (((upToRight - upToLeft) % MOD + MOD) % MOD);
    }

    /** The sum of the smallest count subarray sums. */
    static long sumOfSmallest(int[] nums, int count) {
        if (count <= 0) {
            return 0;
        }
        int low = 1;
        int high = 0;
        for (int value : nums) {
            high += value;
        }
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (countAndSum(nums, mid)[1] >= count) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        long[] found = countAndSum(nums, low);
        return found[0] - (found[1] - count) * (long) low;
    }

    /** The sum and the count of the subarray sums at or below the candidate. */
    static long[] countAndSum(int[] nums, int candidate) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        long[] prefixOfPrefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefixOfPrefix[i + 1] = prefixOfPrefix[i] + prefix[i];
        }
        long count = 0;
        long sum = 0;
        int start = 0;
        for (int end = 1; end <= n; end++) {
            while (prefix[end] - prefix[start] > candidate) {
                start++;
            }
            int taken = end - start;
            count += taken;
            sum += (long) taken * prefix[end] - (prefixOfPrefix[end] - prefixOfPrefix[start]);
        }
        return new long[] {sum, count};
    }
}
