package atlas.nextgreater;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem 2289, Steps to Make Array Non-decreasing.
 * A decreasing stack of positions carries, for each position, the number of steps it needs; a greater value to the
 * right pops the positions it beats and takes one more step than each of them needed.
 */
public final class Q2289 {
    private Q2289() {
    }

    public static int totalSteps(int[] nums) {
        int n = nums.length;
        int[] steps = new int[n];
        Deque<Integer> waiting = new ArrayDeque<>();
        int best = 0;
        for (int i = n - 1; i >= 0; i--) {
            int need = 0;
            while (!waiting.isEmpty() && nums[waiting.peek()] < nums[i]) {
                need = Math.max(need + 1, steps[waiting.peek()]);
                waiting.pop();
            }
            steps[i] = need;
            best = Math.max(best, need);
            waiting.push(i);
        }
        return best;
    }
}
