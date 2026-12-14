package atlas.atbst;

import java.util.ArrayDeque;

/** LeetCode 1475. Final Prices With a Special Discount in a Shop. */
public final class Q1475 {

    private Q1475() {
    }

    /**
     * Every price less the first later price that is not above it.
     *
     * <p>For each position the discount is the nearest value to its right that is not larger, which
     * is the same relation a predecessor answers, asked along a sequence instead of a tree. A stack
     * of positions whose discount is still unknown finds it in one pass.</p>
     */
    public static int[] finalPrices(int[] prices) {
        int[] answer = prices.clone();
        ArrayDeque<Integer> pending = new ArrayDeque<>();
        for (int i = 0; i < prices.length; i++) {
            while (!pending.isEmpty() && prices[pending.peek()] >= prices[i]) {
                int position = pending.pop();
                answer[position] = prices[position] - prices[i];
            }
            pending.push(i);
        }
        return answer;
    }
}
