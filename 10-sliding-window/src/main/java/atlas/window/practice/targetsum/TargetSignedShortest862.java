package atlas.window.practice.targetsum;

public final class TargetSignedShortest862 {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
        int[] deque = new int[n + 1];
        int head = 0, tail = 0, best = -1;
        for (int end = 0; end <= n; end++) {
            while (head < tail && prefix[end] - prefix[deque[head]] >= k) {
                int length = end - deque[head++];
                if (best < 0 || length < best) best = length;
            }
            while (head < tail && prefix[deque[tail - 1]] >= prefix[end]) tail--;
            deque[tail++] = end;
        }
        return best;
    }
}
