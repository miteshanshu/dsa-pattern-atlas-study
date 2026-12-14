package atlas.atmin;

import java.util.Arrays;

/** 1984. Minimum Difference Between Highest and Lowest of K Scores: sort, then slide a window of k. */
public final class Q1984 {
    public int minimumDifference(int[] nums, int k) {
        if (k <= 1) {
            return 0;
        }
        int[] scores = nums.clone();
        Arrays.sort(scores);
        int best = Integer.MAX_VALUE;
        for (int start = 0; start + k <= scores.length; start++) {
            best = Math.min(best, scores[start + k - 1] - scores[start]);
        }
        return best;
    }
}
