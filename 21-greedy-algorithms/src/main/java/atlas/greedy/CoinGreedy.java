package atlas.greedy;

import java.util.Arrays;

/**
 * Makes an amount from a set of coins by taking the largest coin that still fits, and compares that
 * choice with the fewest coins any choice can use.
 *
 * <p>Two readings answer it. The first is the greedy loop: walk the coins from the largest down and
 * take as many of each as the amount still allows, which is one local choice repeated until the
 * amount is gone. The second is the search: fill a table of the fewest coins for every amount up to
 * the one asked for, which is the best any choice can do and is what shows where the local choice is
 * right and where it is not.</p>
 */
public final class CoinGreedy {

    private static final int NONE = Integer.MAX_VALUE / 4;

    private CoinGreedy() {
    }

    /** The coins used together with what the reading counted. */
    public static final class Run {

        private final int coins;
        private final int steps;
        private final int left;

        Run(int coins, int steps, int left) {
            this.coins = coins;
            this.steps = steps;
            this.left = left;
        }

        /** How many coins the reading used. */
        public int coins() {
            return coins;
        }

        /** How many coins the reading looked at. */
        public int steps() {
            return steps;
        }

        /** What the reading could not make, which is zero when the amount was made. */
        public int left() {
            return left;
        }
    }

    /** Takes the largest coin that still fits, over and over. */
    public static Run byGreedy(int[] coins, int amount) {
        int[] order = coins.clone();
        Arrays.sort(order);
        int used = 0;
        int steps = 0;
        int left = amount;
        for (int i = order.length - 1; i >= 0; i--) {
            steps++;
            int take = left / order[i];
            used += take;
            left -= take * order[i];
        }
        return new Run(used, steps, left);
    }

    /** Fills the fewest coins for every amount up to the one asked for. */
    public static Run bySearch(int[] coins, int amount) {
        int[] best = new int[amount + 1];
        Arrays.fill(best, NONE);
        best[0] = 0;
        int steps = 0;
        for (int value = 1; value <= amount; value++) {
            for (int coin : coins) {
                steps++;
                if (coin <= value && best[value - coin] + 1 < best[value]) {
                    best[value] = best[value - coin] + 1;
                }
            }
        }
        int answer = best[amount] >= NONE ? -1 : best[amount];
        return new Run(answer < 0 ? 0 : answer, steps, answer < 0 ? amount : 0);
    }
}
