package atlas.prefix;

/** Direct checks with no prefix array, used only by tests and the demo. */
public final class PrefixSumOracle {
    private PrefixSumOracle() { }

    public static long rangeSum(int[] a, int from, int to) {
        long s = 0;
        for (int i = from; i < to; i++) s += a[i];
        return s;
    }

    public static int minStartValue(int[] nums) {
        for (int start = 1; ; start++) {
            long run = start;
            boolean ok = true;
            for (int v : nums) {
                run += v;
                if (run < 1) { ok = false; break; }
            }
            if (ok) return start;
        }
    }

    public static int waysToSplit(int[] nums) {
        int count = 0;
        for (int i = 1; i < nums.length; i++) if (rangeSum(nums, 0, i) >= rangeSum(nums, i, nums.length)) count++;
        return count;
    }

    public static int maxTwoNonOverlapping(int[] nums, int x, int y) {
        int n = nums.length;
        long best = 0;
        for (int i = 0; i + x <= n; i++) {
            long left = rangeSum(nums, i, i + x);
            for (int j = 0; j + y <= n; j++) {
                if (j + y <= i || i + x <= j) best = Math.max(best, left + rangeSum(nums, j, j + y));
            }
        }
        return (int) best;
    }
}
