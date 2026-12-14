package atlas.cows;

import java.util.Arrays;

/**
 * 1552. Magnetic Force Between Two Balls.
 *
 * <p>The force between two balls is the distance between their baskets, and the answer is the largest force
 * that can be guaranteed for every pair. A force of {@code gap} is feasible when the greedy pass places every
 * ball in the first basket that clears the gap from the previous one, and that pass is exact because leaving
 * more room never helps a later ball less. The force only becomes feasible as it falls, so the largest feasible
 * force is a binary search from zero to the distance between the outermost baskets.
 */
public final class Q1552 {
    private Q1552() { }

    /** Largest minimum force between every pair of balls. */
    public static int maxDistance(int[] position, int m) {
        int[] sorted = Arrays.copyOf(position, position.length);
        Arrays.sort(sorted);
        long low = 0;
        long high = sorted[sorted.length - 1] - sorted[0];
        long answer = 0;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (placed(sorted, mid) >= m) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return (int) answer;
    }

    /** Balls that fit with at least the gap between neighbours. The baskets must be sorted. */
    static int placed(int[] sorted, long gap) {
        int count = 1;
        long last = sorted[0];
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i] - last >= gap) {
                count++;
                last = sorted[i];
            }
        }
        return count;
    }
}
