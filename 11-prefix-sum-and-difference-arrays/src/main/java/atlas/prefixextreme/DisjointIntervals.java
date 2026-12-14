package atlas.prefixextreme;

/** Standalone solution: smallest left length where the prefix maximum is at most the suffix minimum. */
public final class DisjointIntervals {
    public int partitionDisjoint(int[] nums) {
        int n = nums.length;
        int[] suffixMin = new int[n];
        suffixMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) suffixMin[i] = Math.min(suffixMin[i + 1], nums[i]);
        int prefixMax = nums[0];
        for (int k = 1; k < n; k++) {
            if (prefixMax <= suffixMin[k]) return k;
            prefixMax = Math.max(prefixMax, nums[k]);
        }
        return n;
    }
}
