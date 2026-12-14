package atlas.prefixextreme;

/** Standalone solution: smallest mountain triplet sum from the smallest value left of each peak and right of it. */
public final class MountainTripletSum {
    public int minimumSum(int[] nums) {
        int n = nums.length;
        int[] leftMin = new int[n];
        int[] rightMin = new int[n];
        leftMin[0] = nums[0];
        for (int i = 1; i < n; i++) leftMin[i] = Math.min(leftMin[i - 1], nums[i]);
        rightMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) rightMin[i] = Math.min(rightMin[i + 1], nums[i]);
        int best = Integer.MAX_VALUE;
        for (int j = 1; j < n - 1; j++) {
            int left = leftMin[j - 1], right = rightMin[j + 1];
            if (left < nums[j] && right < nums[j]) best = Math.min(best, left + nums[j] + right);
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
