package atlas.athp;

import java.util.Collections;
import java.util.PriorityQueue;

/** LeetCode 1962. Remove Stones to Minimize the Total. */
public final class Q1962 {

    private Q1962() {
    }

    /**
     * The smallest total left after removing half of one pile, k times.
     *
     * <p>Halving the largest pile always removes at least as much as halving any other, so a max heap
     * of the piles gives the largest one in constant time and the halved pile goes back for the next
     * round.</p>
     */
    public static int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> largest = new PriorityQueue<>(Collections.reverseOrder());
        for (int pile : piles) {
            largest.add(pile);
        }
        for (int round = 0; round < k; round++) {
            int top = largest.poll();
            largest.add(top - top / 2);
        }
        int total = 0;
        for (int pile : largest) {
            total += pile;
        }
        return total;
    }
}
