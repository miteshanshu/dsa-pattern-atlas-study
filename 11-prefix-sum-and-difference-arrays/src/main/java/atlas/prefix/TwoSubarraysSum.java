package atlas.prefix;

/** Standalone solution: the best sum of two non-overlapping subarrays of fixed lengths, from prefix sums in both orders. */
public final class TwoSubarraysSum {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        int[] pre = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) pre[i + 1] = pre[i] + nums[i];
        return Math.max(best(pre, firstLen, secondLen), best(pre, secondLen, firstLen));
    }

    private int best(int[] pre, int a, int b) {
        int bestFirst = 0, best = 0;
        for (int end = a + b; end < pre.length; end++) {
            bestFirst = Math.max(bestFirst, pre[end - b] - pre[end - b - a]);
            best = Math.max(best, bestFirst + pre[end] - pre[end - b]);
        }
        return best;
    }
}
