package atlas.window;

import java.util.Arrays;

/** Standalone solution: the largest frequency after at most k increments, by binary search on the group size over the sorted values. */
public final class MostFrequentWindow {
    public int maxFrequency(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + a[i];
        int lo = 1, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            boolean fits = false;
            for (int end = mid - 1; end < n && !fits; end++) {
                long raise = (long) a[end] * mid - (pre[end + 1] - pre[end + 1 - mid]);
                fits = raise <= k;
            }
            if (fits) lo = mid; else hi = mid - 1;
        }
        return lo;
    }
}
