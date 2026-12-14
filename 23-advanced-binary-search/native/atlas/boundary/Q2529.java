package atlas.boundary;

/**
 * 2529. Maximum Count of Positive Integer and Negative Integer.
 *
 * <p>The array is sorted, so the negatives are a prefix and the positives are a suffix, and zero sits
 * between them. The count of negatives is the first index that is not negative, which is the first true of
 * {@code value >= 0}; the count of positives is the number of entries after the last entry that is not
 * positive, which is the first true of {@code value > 0}. The two strictnesses are what keep zero out of
 * both counts.
 */
public final class Q2529 {
    private Q2529() { }

    public static int maximumCount(int[] nums) {
        int negatives = BoundarySearch.firstAtLeast(nums, 0);
        int firstPositive = BoundarySearch.firstTrue(0, nums.length - 1, i -> nums[i] > 0);
        int positives = nums.length - firstPositive;
        return Math.max(negatives, positives);
    }
}
