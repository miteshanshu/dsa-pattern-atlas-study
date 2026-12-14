package atlas.window.practice.flips;

public final class FlipBudget1004 {
    public int longestOnes(int[] nums, int k) {
        // Jump beyond the oldest forbidden zero when a new one exhausts the budget.
        int[] zeroAt = new int[nums.length];
        int head = 0, tail = 0, left = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeroAt[tail++] = right;
            if (tail - head > k) left = zeroAt[head++] + 1;
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
