package atlas.greedy;

import java.util.Arrays;

/**
 * Takes the largest sum of pair minimums, by sorting and pairing neighbours.
 *
 * <p>Every number ends up in a pair and each pair contributes its smaller member. Sorting and pairing
 * neighbours gives up only every other value: the smallest number is a minimum whatever it is paired with,
 * and pairing it with the second smallest leaves the largest values free to be minimums themselves.</p>
 *
 * <p>The reading is one pass after the sort: the sum of the even positions. Any pairing that gives up a
 * larger value has to bury a smaller one beside it, which costs at least as much, so the sorted pairing is
 * the best there is.</p>
 */
public final class Q561 {

    private Q561() {
    }

    /** The largest possible sum of the smaller member of every pair. */
    public static int arrayPairSum(int[] nums) {
        int[] sorted = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sorted);
        int total = 0;
        for (int i = 0; i < sorted.length; i += 2) {
            total += sorted[i];
        }
        return total;
    }

    /** The largest sum by trying every pairing, for small rows only. */
    public static int brute(int[] nums) {
        int[] sorted = Arrays.copyOf(nums, nums.length);
        Arrays.sort(sorted);
        return pair(sorted, 0, new boolean[sorted.length]);
    }

    private static int pair(int[] sorted, int taken, boolean[] used) {
        int first = -1;
        for (int i = 0; i < sorted.length; i++) {
            if (!used[i]) {
                first = i;
                break;
            }
        }
        if (first < 0) {
            return 0;
        }
        used[first] = true;
        int best = Integer.MIN_VALUE;
        for (int j = first + 1; j < sorted.length; j++) {
            if (!used[j]) {
                used[j] = true;
                best = Math.max(best, sorted[first] + pair(sorted, taken + 2, used));
                used[j] = false;
            }
        }
        used[first] = false;
        return best;
    }
}
