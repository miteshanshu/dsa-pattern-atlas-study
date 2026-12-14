package atlas.equilibrium;

/** Standalone solution: a running sum of the front and the total give the back sum, and a long keeps the sums safe. */
public final class MinAverageGap {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int v : nums) total += v;
        long front = 0, bestGap = Long.MAX_VALUE;
        int bestIndex = 0;
        for (int i = 0; i < n; i++) {
            front += nums[i];
            long frontAverage = front / (i + 1);
            long backAverage = i == n - 1 ? 0 : (total - front) / (n - i - 1);
            long gap = Math.abs(frontAverage - backAverage);
            if (gap < bestGap) {
                bestGap = gap;
                bestIndex = i;
            }
        }
        return bestIndex;
    }
}
