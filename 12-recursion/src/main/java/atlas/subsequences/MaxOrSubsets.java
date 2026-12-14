package atlas.subsequences;

/** Standalone solution: the largest OR of any subset is the OR of all the items, because OR never loses a bit. One call decides one item, either picks it into the OR or leaves it out, and when every item is decided the call counts 1 if the OR equals the largest. The empty subset has OR 0, which is below the largest because every item is at least 1. */
public final class MaxOrSubsets {
    public int countMaxOrSubsets(int[] nums) {
        int max = 0;
        for (int v : nums) max |= v;
        return count(nums, 0, 0, max);
    }

    private int count(int[] nums, int index, int or, int max) {
        if (index == nums.length) return or == max ? 1 : 0;
        return count(nums, index + 1, or | nums[index], max) + count(nums, index + 1, or, max);
    }
}
