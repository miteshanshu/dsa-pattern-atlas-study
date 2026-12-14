package atlas.imos;

/** Standalone solution: the smallest highest-scoring rotation, from one cyclic Imos range mark per element. */
public final class SmallestRotation {
    public int bestRotation(int[] nums) {
        int n = nums.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            if (x == 0) continue;
            int l = (i - x + 1 + n) % n, r = i;
            if (l <= r) {
                diff[l]++;
                diff[r + 1]--;
            } else {
                diff[l]++;
                diff[n]--;
                diff[0]++;
                diff[r + 1]--;
            }
        }
        int best = 0, run = 0, bestLose = Integer.MAX_VALUE;
        for (int k = 0; k < n; k++) {
            run += diff[k];
            if (run < bestLose) { bestLose = run; best = k; }
        }
        return best;
    }
}
