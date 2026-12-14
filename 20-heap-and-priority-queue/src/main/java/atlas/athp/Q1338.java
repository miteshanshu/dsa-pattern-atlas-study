package atlas.athp;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/** LeetCode 1338. Reduce Array Size to The Half. */
public final class Q1338 {

    private Q1338() {
    }

    /**
     * The fewest distinct values that together account for at least half of the array.
     *
     * <p>Each value is worth as many positions as it occurs, so the set that removes the most with
     * the fewest members takes the values in order of how often they occur, which is a max heap of
     * the counts.</p>
     */
    public static int minSetSize(int[] arr) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : arr) {
            counts.merge(value, 1, Integer::sum);
        }
        PriorityQueue<Integer> largest = new PriorityQueue<>((x, y) -> y - x);
        largest.addAll(counts.values());
        int removed = 0;
        int taken = 0;
        int half = arr.length / 2;
        while (removed < half) {
            removed += largest.poll();
            taken++;
        }
        return taken;
    }
}
