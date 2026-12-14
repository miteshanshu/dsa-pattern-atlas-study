package atlas.window;

/** Standalone solution: the best minimum power, by binary search on the answer with a greedy scan that tracks the stations added in range. */
public final class PoweredCityWindow {
    private static boolean canReach(long[] power, int r, long k, long target) {
        int n = power.length;
        long[] added = new long[n];
        long inRange = 0, used = 0;
        for (int i = 0; i < n; i++) {
            if (i - r - 1 >= 0) inRange -= added[i - r - 1];
            long need = target - (power[i] + inRange);
            if (need > 0) {
                used += need;
                if (used > k) return false;
                added[Math.min(n - 1, i + r)] += need;
                inRange += need;
            }
        }
        return true;
    }

    public long maxPower(int[] stations, int r, int k) {
        int n = stations.length;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + stations[i];
        long[] power = new long[n];
        long lowest = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            power[i] = pre[Math.min(n, i + r + 1)] - pre[Math.max(0, i - r)];
            lowest = Math.min(lowest, power[i]);
        }
        long lo = lowest, hi = pre[n] + k;
        while (lo < hi) {
            long mid = lo + (hi - lo + 1) / 2;
            if (canReach(power, r, k, mid)) lo = mid; else hi = mid - 1;
        }
        return lo;
    }
}
