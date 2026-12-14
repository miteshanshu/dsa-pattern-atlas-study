package atlas.atreverse;

import java.util.Arrays;

/** 486. Predict the Winner: the best lead from a range, taken by recursion with a memo. */
public final class Q486 {
    public boolean predictTheWinner(int[] nums) {
        int[][] memo = new int[nums.length][nums.length];
        for (int[] row : memo) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }
        return best(nums, 0, nums.length - 1, memo) >= 0;
    }

    private int best(int[] nums, int left, int right, int[][] memo) {
        if (left == right) {
            return nums[left];
        }
        if (memo[left][right] != Integer.MIN_VALUE) {
            return memo[left][right];
        }
        int takeLeft = nums[left] - best(nums, left + 1, right, memo);
        int takeRight = nums[right] - best(nums, left, right - 1, memo);
        memo[left][right] = Math.max(takeLeft, takeRight);
        return memo[left][right];
    }
}
