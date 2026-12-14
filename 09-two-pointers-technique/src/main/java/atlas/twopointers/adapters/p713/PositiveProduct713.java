package atlas.twopointers.adapters.p713;

public final class PositiveProduct713 {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) return 0;
        int left = 0;
        long product = 1, total = 0;
        for (int right = 0; right < nums.length; right++) {
            product *= nums[right];
            while (product >= k) product /= nums[left++];
            total += (long) right - left + 1;
        }
        return Math.toIntExact(total);
    }
}
