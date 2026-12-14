package atlas.window;

/** Standalone solution; k may exceed the length, so old indices expire by distance. */
public final class JumpScoreWindow {
    public int maxResult(int[] nums, int k) {
        int n = nums.length;
        int[] score = new int[n];
        int[] queue = new int[n];
        int head = 0, tail = 0;
        score[0] = nums[0];
        queue[tail++] = 0;
        for (int i = 1; i < n; i++) {
            while (queue[head] < i - k) head++;
            score[i] = nums[i] + score[queue[head]];
            while (tail > head && score[queue[tail - 1]] <= score[i]) tail--;
            queue[tail++] = i;
        }
        return score[n - 1];
    }
}
