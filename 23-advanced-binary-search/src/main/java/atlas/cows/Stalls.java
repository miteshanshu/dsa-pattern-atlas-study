package atlas.cows;

import java.util.Arrays;

/**
 * The largest gap that still fits a fixed number of cows into the stalls.
 *
 * <p>The reading is the maximum one: a gap is feasible when a greedy pass can place every cow with at least
 * that much room between neighbours, and the pass is exact because placing each cow at the first stall that
 * clears the gap leaves the most room for the cows after it. Feasibility only improves as the gap shrinks, so
 * the largest feasible gap is found by halving the range from zero to the distance between the end stalls.
 */
public final class Stalls {
    private Stalls() { }

    /**
     * Cows that fit when every pair must be at least {@code gap} apart, taking the first stall and then the
     * first stall that clears the gap each time. The stalls must be sorted.
     */
    public static int placed(int[] stalls, long gap) {
        if (stalls.length == 0) {
            return 0;
        }
        int count = 1;
        long last = stalls[0];
        for (int i = 1; i < stalls.length; i++) {
            if (stalls[i] - last >= gap) {
                count++;
                last = stalls[i];
            }
        }
        return count;
    }

    /** Whether every cow fits with at least the gap between neighbours. The stalls must be sorted. */
    public static boolean feasible(int[] stalls, int cows, long gap) {
        return placed(stalls, gap) >= cows;
    }

    /**
     * Largest gap that fits {@code cows} into the stalls, sorting a copy first, or -1 when the number of cows
     * cannot be placed at all.
     */
    public static long maximiseGap(int[] stalls, int cows) {
        if (cows < 2 || cows > stalls.length) {
            return -1;
        }
        int[] sorted = Arrays.copyOf(stalls, stalls.length);
        Arrays.sort(sorted);
        long low = 0;
        long high = sorted[sorted.length - 1] - sorted[0];
        long answer = 0;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (feasible(sorted, cows, mid)) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return answer;
    }
}
