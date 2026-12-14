package atlas.halving;

/** Standalone solution: before the single element every pair starts at an even index, and after it every pair starts at an odd index, so one call looks at the even index at or below the middle and keeps the half that holds the single element. The range always starts and ends at even indexes. */
public final class SingleSortedElement {
    public int singleNonDuplicate(int[] nums) {
        return find(nums, 0, nums.length - 1);
    }

    private int find(int[] nums, int low, int high) {
        if (low == high) return nums[low];
        int mid = (low + high) / 2;
        if (mid % 2 == 1) mid--;
        if (nums[mid] == nums[mid + 1]) return find(nums, mid + 2, high);
        return find(nums, low, mid);
    }
}
