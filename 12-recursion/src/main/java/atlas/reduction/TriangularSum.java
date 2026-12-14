package atlas.reduction;

/** Standalone solution: one call builds the array of sums of neighbors modulo 10, which is one item shorter, and calls itself on it until a single item is left, which is the answer. */
public final class TriangularSum {
    public int triangularSum(int[] nums) {
        if (nums.length == 1) return nums[0];
        int[] next = new int[nums.length - 1];
        for (int i = 0; i < next.length; i++) next[i] = (nums[i] + nums[i + 1]) % 10;
        return triangularSum(next);
    }
}
