package atlas.longestsum;

import java.util.Arrays;

/** Direct checks that look at every window or every subset, used only by tests and the demo. */
public final class LongestSubarrayOracle {
    private LongestSubarrayOracle() { }

    public static int longestWithSum(int[] a, long k) {
        int best = 0;
        for (int i = 0; i < a.length; i++) {
            long s = 0;
            for (int j = i; j < a.length; j++) {
                s += a[j];
                if (s == k) best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }

    /** Tries every subset of positions, keeping order, and checks its sum. Only for small arrays. */
    public static int[] answerLimitedSumQueries(int[] nums, int[] queries) {
        int[] answer = new int[queries.length];
        for (int mask = 0; mask < (1 << nums.length); mask++) {
            long sum = 0;
            int size = 0;
            for (int i = 0; i < nums.length; i++) if ((mask & (1 << i)) != 0) { sum += nums[i]; size++; }
            for (int q = 0; q < queries.length; q++) if (sum <= queries[q]) answer[q] = Math.max(answer[q], size);
        }
        return answer;
    }

    public static int longestWellPerforming(int[] hours) {
        int best = 0;
        for (int i = 0; i < hours.length; i++) {
            int balance = 0;
            for (int j = i; j < hours.length; j++) {
                balance += hours[j] > 8 ? 1 : -1;
                if (balance > 0) best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }

    /** Sorts a copy of every subarray and reads the left-middle element. */
    public static int countMedianK(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) for (int j = i + 1; j <= nums.length; j++) {
            int[] w = Arrays.copyOfRange(nums, i, j);
            Arrays.sort(w);
            if (w[(w.length - 1) / 2] == k) count++;
        }
        return count;
    }
}
