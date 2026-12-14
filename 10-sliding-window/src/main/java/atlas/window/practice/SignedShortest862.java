package atlas.window.practice;

import java.util.ArrayDeque;
import java.util.Deque;

public class SignedShortest862 {
    public int shortestSubarray(int[] nums, int k) {
        long[] prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) prefix[i + 1] = prefix[i] + nums[i];
        Deque<Integer> starts = new ArrayDeque<>();
        int best = Integer.MAX_VALUE;
        for (int end = 0; end < prefix.length; end++) {
            while (!starts.isEmpty() && prefix[end] - prefix[starts.peekFirst()] >= k) {
                best = Math.min(best, end - starts.removeFirst());
            }
            while (!starts.isEmpty() && prefix[starts.peekLast()] >= prefix[end]) {
                starts.removeLast();
            }
            starts.addLast(end);
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
