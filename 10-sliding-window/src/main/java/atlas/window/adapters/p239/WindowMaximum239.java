package atlas.window.adapters.p239;

import java.util.ArrayDeque;

public final class WindowMaximum239 {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] result = new int[nums.length - k + 1];
        ArrayDeque<Integer> pending = new ArrayDeque<>();
        for (int right = 0; right < nums.length; right++) {
            while (!pending.isEmpty() && pending.peekFirst() <= right - k) pending.removeFirst();
            while (!pending.isEmpty() && nums[pending.peekLast()] <= nums[right]) pending.removeLast();
            pending.addLast(right);
            if (right >= k - 1) result[right - k + 1] = nums[pending.peekFirst()];
        }
        return result;
    }
}
