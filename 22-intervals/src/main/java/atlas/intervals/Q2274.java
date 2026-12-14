package atlas.intervals;

import java.util.Arrays;

/**
 * Finds the longest run of floors with no special floor, by sorting the special floors.
 *
 * <p>The special floors divide the rented range into gaps: before the first one, between each neighbouring pair,
 * and after the last. Sorting the special floors is what turns the gaps into neighbours, and the answer is the
 * largest gap. Sorting on the value rather than on the floor number is the same choice of key as sorting intervals
 * on an endpoint: the order among the special floors is what the answer depends on.</p>
 *
 * <p>Marking every floor is the check.</p>
 */
public final class Q2274 {

    private Q2274() {
    }

    /** The largest number of consecutive floors without a special floor. */
    public static int maxConsecutive(int bottom, int top, int[] special) {
        int[] sorted = special.clone();
        Arrays.sort(sorted);
        int best = 0;
        int previous = bottom - 1;
        for (int floor : sorted) {
            best = Math.max(best, floor - previous - 1);
            previous = floor;
        }
        best = Math.max(best, top - previous);
        return best;
    }

    /** The same answer, by marking every special floor. */
    public static int brute(int bottom, int top, int[] special) {
        boolean[] marked = new boolean[top - bottom + 1];
        for (int floor : special) {
            marked[floor - bottom] = true;
        }
        int best = 0;
        int run = 0;
        for (boolean on : marked) {
            if (on) {
                run = 0;
            } else {
                run++;
                best = Math.max(best, run);
            }
        }
        return best;
    }
}
