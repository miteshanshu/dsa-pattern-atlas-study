package atlas.subarraysum;

/** Direct checks that add every window again, used only by tests and the demo. */
public final class SubarraySumOracle {
    private SubarraySumOracle() { }

    private static long sum(int[] a, int from, int to) {
        long s = 0;
        for (int i = from; i < to; i++) s += a[i];
        return s;
    }

    public static long countWithSum(int[] a, long k) {
        long count = 0;
        for (int i = 0; i < a.length; i++) for (int j = i + 1; j <= a.length; j++) if (sum(a, i, j) == k) count++;
        return count;
    }

    public static int oddSumSubarrays(int[] a) {
        long count = 0;
        for (int i = 0; i < a.length; i++) for (int j = i + 1; j <= a.length; j++) if (Math.floorMod(sum(a, i, j), 2L) == 1) count++;
        return (int) (count % 1_000_000_007L);
    }

    /** A dynamic program over the length of the prefix: skip the value, or end a subarray here that starts at any earlier cut. */
    public static int maxNonOverlapping(int[] a, long target) {
        int[] dp = new int[a.length + 1];
        for (int i = 1; i <= a.length; i++) {
            dp[i] = dp[i - 1];
            for (int j = 0; j < i; j++) if (sum(a, j, i) == target) dp[i] = Math.max(dp[i], dp[j] + 1);
        }
        return dp[a.length];
    }

    /** Tries every pair of windows that do not overlap. */
    public static int minTwoLengths(int[] a, long target) {
        int n = a.length, best = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) for (int j = i + 1; j <= n; j++) {
            if (sum(a, i, j) != target) continue;
            for (int p = j; p < n; p++) for (int q = p + 1; q <= n; q++) {
                if (sum(a, p, q) == target) best = Math.min(best, (j - i) + (q - p));
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
