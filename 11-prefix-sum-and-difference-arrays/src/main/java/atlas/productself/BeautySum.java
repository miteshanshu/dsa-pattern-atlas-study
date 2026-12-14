package atlas.productself;

/** Standalone solution: the smallest value to the right of each index is stored, the largest to the left is a running value. */
public final class BeautySum {
    public int sumOfBeauties(int[] nums) {
        int n = nums.length;
        int[] suffixMin = new int[n];
        suffixMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) suffixMin[i] = Math.min(suffixMin[i + 1], nums[i]);
        int prefixMax = nums[0];
        int total = 0;
        for (int i = 1; i <= n - 2; i++) {
            if (prefixMax < nums[i] && nums[i] < suffixMin[i + 1]) total += 2;
            else if (nums[i - 1] < nums[i] && nums[i] < nums[i + 1]) total += 1;
            prefixMax = Math.max(prefixMax, nums[i]);
        }
        return total;
    }
}
