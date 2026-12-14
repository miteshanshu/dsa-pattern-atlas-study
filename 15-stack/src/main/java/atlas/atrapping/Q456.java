package atlas.atrapping;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 456. 132 Pattern.
 *
 * <p>Walking from the right keeps the candidates for the middle value on a decreasing stack, and the largest value ever
 * popped is the best third, so a later value below it completes the pattern.
 */
public final class Q456 {
    private Q456() {
    }

    public static boolean find132pattern(int[] nums) {
        Deque<Integer> middle = new ArrayDeque<>();
        int third = Integer.MIN_VALUE;
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] < third) {
                return true;
            }
            while (!middle.isEmpty() && middle.peek() < nums[i]) {
                third = middle.pop();
            }
            middle.push(nums[i]);
        }
        return false;
    }
}
