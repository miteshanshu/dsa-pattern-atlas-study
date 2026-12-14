package atlas.greedy;

import java.util.Arrays;

/**
 * Buys every fruit at the least cost, where buying a fruit also gives the next ones free.
 *
 * <p>Buying the fruit at index j costs its price and covers every fruit after it up to index 2j + 1. The
 * table records the least cost to have every fruit up to each index, and each index either buys itself on top
 * of the row before it or is covered by an earlier purchase, so the row keeps the smallest total over the
 * purchases that reach it.</p>
 */
public final class Q2944 {

    private Q2944() {
    }

    /** The least coins needed to have every fruit. */
    public static int minimumCoins(int[] prices) {
        int size = prices.length;
        int[] best = new int[size];
        Arrays.fill(best, Integer.MAX_VALUE);
        for (int at = 0; at < size; at++) {
            int before = at == 0 ? 0 : best[at - 1];
            if (before != Integer.MAX_VALUE) {
                best[at] = Math.min(best[at], before + prices[at]);
            }
            for (int from = 0; from < at; from++) {
                if (2 * from + 1 >= at && best[from] != Integer.MAX_VALUE) {
                    int covered = from == 0 ? 0 : best[from - 1];
                    best[at] = Math.min(best[at], covered + prices[from]);
                }
            }
        }
        return best[size - 1];
    }

    /** The least coins by trying every set of fruits to buy, for small rows only. */
    public static int brute(int[] prices) {
        int best = Integer.MAX_VALUE;
        for (int mask = 1; mask < (1 << prices.length); mask++) {
            boolean covered = true;
            int cost = 0;
            for (int at = 0; at < prices.length && covered; at++) {
                if ((mask & (1 << at)) != 0) {
                    cost += prices[at];
                    continue;
                }
                boolean free = false;
                for (int from = 0; from < at; from++) {
                    if ((mask & (1 << from)) != 0 && at <= 2 * from + 1) {
                        free = true;
                        break;
                    }
                }
                covered = free;
            }
            if (covered && cost < best) {
                best = cost;
            }
        }
        return best;
    }
}
