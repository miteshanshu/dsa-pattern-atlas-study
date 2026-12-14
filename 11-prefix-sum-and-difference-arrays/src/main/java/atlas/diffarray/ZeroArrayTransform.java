package atlas.diffarray;

/** Standalone solution: an index can fall to zero exactly when its coverage reaches its value. */
public final class ZeroArrayTransform {
    public boolean isZeroArray(int[] nums, int[][] queries) {
        int n = nums.length;
        long[] diff = new long[n + 1];
        for (int[] q : queries) {
            diff[q[0]]++;
            diff[q[1] + 1]--;
        }
        long run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            if (run < nums[i]) return false;
        }
        return true;
    }
}
