package atlas.athp;

import java.util.Collections;
import java.util.PriorityQueue;

/** LeetCode 2208. Minimum Operations to Halve Array Sum. */
public final class Q2208 {

    private Q2208() {
    }

    /**
     * The fewest halvings that take at least half of the total away.
     *
     * <p>Halving the largest value removes the most per operation, so a max heap of the values gives
     * the one to halve, and the halved value goes back for the next round. The total only has to be
     * tracked as what has been removed so far.</p>
     */
    public static int halveArray(int[] nums) {
        PriorityQueue<Double> largest = new PriorityQueue<>(Collections.reverseOrder());
        double total = 0;
        for (int value : nums) {
            largest.add((double) value);
            total += value;
        }
        double removed = 0;
        int operations = 0;
        while (removed < total / 2) {
            double top = largest.poll();
            double half = top / 2;
            removed += half;
            largest.add(half);
            operations++;
        }
        return operations;
    }
}
