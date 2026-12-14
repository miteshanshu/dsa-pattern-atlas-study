package atlas.imos;

/** Standalone solution: minimum moves to one common pair sum, from two Imos range marks per pair on the sum axis. */
public final class MinimumMovesComplementary {
    public int minMoves(int[] nums, int limit) {
        int n = nums.length;
        int[] diff = new int[2 * limit + 3];
        for (int i = 0; i < n / 2; i++) {
            int a = nums[i], b = nums[n - 1 - i];
            int lo = Math.min(a, b) + 1, hi = Math.max(a, b) + limit, s = a + b;
            diff[lo]--;
            diff[hi + 1]++;
            diff[s]--;
            diff[s + 1]++;
        }
        int best = Integer.MAX_VALUE, run = 0;
        for (int s = 2; s <= 2 * limit; s++) {
            run += diff[s];
            best = Math.min(best, n + run);
        }
        return best;
    }
}
