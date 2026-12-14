package atlas.equilibrium;

/** Standalone solution: prefix cells and the total, then for each first cut a binary search finds the range of good second cuts. */
public final class ThreePartSplits {
    public int waysToSplit(int[] nums) {
        int n = nums.length;
        if (n < 3) return 0;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + nums[i];
        long total = pre[n], count = 0;
        for (int i = 1; i <= n - 2; i++) {
            int lo = i + 1, hi = n;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (pre[mid] >= 2 * pre[i]) hi = mid; else lo = mid + 1;
            }
            int first = lo;
            lo = i + 1;
            hi = n;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (2 * pre[mid] > total + pre[i]) hi = mid; else lo = mid + 1;
            }
            int past = Math.min(lo, n);
            if (past > first) count += past - first;
        }
        return (int) (count % 1_000_000_007L);
    }
}
