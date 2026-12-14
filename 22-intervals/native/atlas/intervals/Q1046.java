package atlas.intervals;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * LeetCode 1046 Last Stone Weight: repeatedly smash the two heaviest stones until at most one is
 * left, and report its weight or zero.
 *
 * <p>A max heap gives the two heaviest in two reads, and the difference goes back in, so the
 * greedy choice is made from the same structure the row uses in the other direction.
 */
public final class Q1046 {

    private Q1046() {
    }

    /** The weight of the last stone, or zero when none is left. */
    public static int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int stone : stones) {
            heap.add(stone);
        }
        while (heap.size() > 1) {
            int first = heap.poll();
            int second = heap.poll();
            if (first != second) {
                heap.add(first - second);
            }
        }
        return heap.isEmpty() ? 0 : heap.peek();
    }
}
