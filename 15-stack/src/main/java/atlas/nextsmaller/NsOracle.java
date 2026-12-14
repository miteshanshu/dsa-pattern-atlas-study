package atlas.nextsmaller;

import java.util.ArrayList;
import java.util.List;

/** The references: plain loops that share no code with any of the compiled routes. */
public final class NsOracle {
    private NsOracle() {
    }

    public static int[] nextSmaller(int[] a) {
        int[] answers = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            answers[i] = -1;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[i]) {
                    answers[i] = j;
                    break;
                }
            }
        }
        return answers;
    }

    /** Every subarray checked against the statement's rule, which is quadratic and only used on short arrays. */
    public static long boundarySubarrays(int[] nums) {
        long total = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                int largest = 0;
                for (int k = i; k <= j; k++) {
                    largest = Math.max(largest, nums[k]);
                }
                if (nums[i] == largest && nums[j] == largest) {
                    total++;
                }
            }
        }
        return total;
    }

    /** Every subsequence of the asked length, keeping the smallest one in the order the statement compares them. */
    public static int[] mostCompetitive(int[] nums, int k) {
        int[] best = null;
        int subsets = 1 << nums.length;
        for (int mask = 0; mask < subsets; mask++) {
            if (Integer.bitCount(mask) != k) {
                continue;
            }
            List<Integer> picked = new ArrayList<>();
            for (int i = 0; i < nums.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    picked.add(nums[i]);
                }
            }
            int[] candidate = new int[k];
            for (int i = 0; i < k; i++) {
                candidate[i] = picked.get(i);
            }
            if (best == null || smaller(candidate, best)) {
                best = candidate;
            }
        }
        return best;
    }

    private static boolean smaller(int[] a, int[] b) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return a[i] < b[i];
            }
        }
        return false;
    }
}
