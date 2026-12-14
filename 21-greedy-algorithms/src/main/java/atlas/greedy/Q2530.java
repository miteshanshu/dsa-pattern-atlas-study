package atlas.greedy;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Scores the most over a fixed number of operations, each taking a number and leaving a third of it behind.
 *
 * <p>An operation adds the chosen number to the score and replaces it with the ceiling of a third of itself,
 * so the number that adds the most is the largest one, and the replacement only ever shrinks. Taking the
 * largest each time is therefore the choice that scores the most, and a heap keeps it on top.</p>
 */
public final class Q2530 {

    private Q2530() {
    }

    /** The largest score after exactly the given number of operations. */
    public static long maxKelements(int[] nums, int k) {
        PriorityQueue<Long> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int value : nums) {
            heap.add((long) value);
        }
        long score = 0;
        for (int step = 0; step < k && !heap.isEmpty(); step++) {
            long top = heap.poll();
            score += top;
            heap.add((top + 2) / 3);
        }
        return score;
    }

    /** The largest score by trying every order of choices, for small rows only. */
    public static long brute(int[] nums, int k) {
        long[] values = new long[nums.length];
        for (int at = 0; at < nums.length; at++) {
            values[at] = nums[at];
        }
        return pick(values, k);
    }

    private static long pick(long[] values, int left) {
        if (left == 0) {
            return 0;
        }
        long best = Long.MIN_VALUE;
        for (int at = 0; at < values.length; at++) {
            long taken = values[at];
            long kept = values[at];
            values[at] = (taken + 2) / 3;
            long rest = pick(values, left - 1);
            values[at] = kept;
            best = Math.max(best, taken + rest);
        }
        return best;
    }
}
