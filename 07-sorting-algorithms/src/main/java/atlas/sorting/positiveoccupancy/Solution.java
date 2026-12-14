package atlas.sorting.positiveoccupancy;

public final class Solution {
    public int firstMissingPositive(int[] nums) {
        java.util.Objects.requireNonNull(nums);
        int n = nums.length;
        if (n == Integer.MAX_VALUE) throw new IllegalArgumentException("answer outside int");
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int destination = nums[i] - 1;
                int displaced = nums[destination];
                nums[destination] = nums[i];
                nums[i] = displaced;
            }
        }
        for (int i = 0; i < n; i++) if (nums[i] != i + 1) return i + 1;
        return n + 1;
    }
}
