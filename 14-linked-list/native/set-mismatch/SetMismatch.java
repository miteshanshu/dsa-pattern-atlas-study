public final class SetMismatch {
    public int[] findErrorNums(int[] nums) {
        int duplicate = -1;
        int missing = -1;
        for (int i = 0; i < nums.length; i++) {
            int at = Math.abs(nums[i]) - 1;
            if (nums[at] < 0) duplicate = Math.abs(nums[i]);
            else nums[at] = -nums[at];
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) missing = i + 1;
        }
        return new int[] {duplicate, missing};
    }
}
