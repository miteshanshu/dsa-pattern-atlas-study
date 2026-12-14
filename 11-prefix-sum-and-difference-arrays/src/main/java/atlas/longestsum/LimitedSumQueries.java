package atlas.longestsum;

import java.util.Arrays;

/** Standalone solution: sort a copy, build prefix sums, and binary search the longest prefix that fits each query. */
public final class LimitedSumQueries {
    public int[] answerQueries(int[] nums, int[] queries) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        long[] pre = new long[sorted.length + 1];
        for (int i = 0; i < sorted.length; i++) pre[i + 1] = pre[i] + sorted[i];
        int[] answer = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int lo = 0, hi = sorted.length;
            while (lo < hi) {
                int mid = (lo + hi + 1) >>> 1;
                if (pre[mid] <= queries[q]) lo = mid; else hi = mid - 1;
            }
            answer[q] = lo;
        }
        return answer;
    }
}
