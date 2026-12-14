package atlas.atheap;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * 2558. Take Gifts From the Richest Pile: the largest pile is taken every second and replaced by the square
 * root of its size, so a max heap answers the largest pile in constant time.
 */
public final class Q2558 {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> piles = new PriorityQueue<>(Collections.reverseOrder());
        for (int gift : gifts) {
            piles.add(gift);
        }
        for (int second = 0; second < k; second++) {
            if (piles.isEmpty()) {
                break;
            }
            int largest = piles.poll();
            piles.add((int) Math.sqrt(largest));
        }
        long total = 0;
        while (!piles.isEmpty()) {
            total += piles.poll();
        }
        return total;
    }
}
