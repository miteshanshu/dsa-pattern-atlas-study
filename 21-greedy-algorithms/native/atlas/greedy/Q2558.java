package atlas.greedy;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Takes gifts from the fullest pile each second, leaving the square root behind.
 *
 * <p>Every second the pile that gives the most is the one with the most gifts, and the replacement is the
 * floor of its square root, so taking from the largest each time is the choice that removes the most. A heap
 * of piles keeps the largest on top, and the answer is what is left after the given number of seconds.</p>
 */
public final class Q2558 {

    private Q2558() {
    }

    /** The gifts left after the given number of seconds. */
    public static long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int pile : gifts) {
            heap.add(pile);
        }
        for (int second = 0; second < k && !heap.isEmpty(); second++) {
            int top = heap.poll();
            heap.add((int) Math.sqrt(top));
        }
        long left = 0;
        for (int pile : heap) {
            left += pile;
        }
        return left;
    }

    /** The gifts left by rescanning the piles each second instead of keeping a heap. */
    public static long simulate(int[] gifts, int k) {
        int[] piles = gifts.clone();
        for (int second = 0; second < k; second++) {
            int biggest = 0;
            for (int at = 1; at < piles.length; at++) {
                if (piles[at] > piles[biggest]) {
                    biggest = at;
                }
            }
            piles[biggest] = (int) Math.sqrt(piles[biggest]);
        }
        long left = 0;
        for (int pile : piles) {
            left += pile;
        }
        return left;
    }
}
