package atlas.greedy;

import java.util.Arrays;

/**
 * Makes an amount with the fewest coins, by taking the largest coin that fits where the system allows it and
 * by filling a table where it does not.
 *
 * <p>Taking the largest coin that fits is the reading people reach for first, and it is right on the systems
 * money uses: 1, 5, 10 and 25 answer 63 with six coins and no other combination beats six. It is wrong in
 * general, and the smallest counterexample is the system 1, 3 and 4 for 6, where the largest coin that fits
 * is 4 and the rest needs two more coins for three, while 3 and 3 needs two.</p>
 *
 * <p>So the row reads the same problem twice. The greedy walk is one pass over the sorted coins per coin
 * taken, and it is only offered as an answer when the system is one where it is exact. The table fills the
 * fewest coins for every amount from one upwards, each amount asking every coin, so it is right on any
 * system and costs the amount times the number of coins.</p>
 */
public final class MinimumCoins {

    private MinimumCoins() {
    }

    /** The coins the greedy walk takes and the coins the table takes, with the work each spent. */
    public static final class Run {

        private final int greedy;
        private final int fewest;
        private final int steps;

        Run(int greedy, int fewest, int steps) {
            this.greedy = greedy;
            this.fewest = fewest;
            this.steps = steps;
        }

        /** The coins the greedy walk takes, or minus one when it cannot make the amount. */
        public int greedy() {
            return greedy;
        }

        /** The fewest coins the table finds, or minus one when the amount cannot be made. */
        public int fewest() {
            return fewest;
        }

        /** How many times a coin was tried by the table. */
        public int steps() {
            return steps;
        }
    }

    /** Takes the largest coin that fits until the amount is gone, which is exact only on some systems. */
    public static int greedy(int[] coins, int amount) {
        int[] sorted = Arrays.copyOf(coins, coins.length);
        Arrays.sort(sorted);
        int left = amount;
        int taken = 0;
        for (int at = sorted.length - 1; at >= 0 && left > 0; at--) {
            while (left >= sorted[at]) {
                left -= sorted[at];
                taken++;
            }
        }
        return left == 0 ? taken : -1;
    }

    /** The fewest coins for the amount, by filling a table from one upwards. */
    public static int minimum(int[] coins, int amount) {
        return table(coins, amount).fewest();
    }

    /** The fewest coins for the amount together with the work the table spent. */
    public static Run table(int[] coins, int amount) {
        int[] fewest = new int[amount + 1];
        Arrays.fill(fewest, Integer.MAX_VALUE);
        fewest[0] = 0;
        int steps = 0;
        for (int reach = 1; reach <= amount; reach++) {
            for (int coin : coins) {
                steps++;
                if (coin <= reach && fewest[reach - coin] != Integer.MAX_VALUE
                        && fewest[reach - coin] + 1 < fewest[reach]) {
                    fewest[reach] = fewest[reach - coin] + 1;
                }
            }
        }
        int answer = fewest[amount] == Integer.MAX_VALUE ? -1 : fewest[amount];
        return new Run(greedy(coins, amount), answer, steps);
    }

    /**
     * The fewest coins by trying every first coin at every step.
     *
     * <p>Each call takes one coin of some denomination and asks the same question for what is left, so the
     * answer is the smallest number of coins over every order of taking them. It is exponential and meant
     * for small amounts only, which is what makes it a check rather than an answer.</p>
     */
    public static int brute(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }
        int best = Integer.MAX_VALUE;
        for (int coin : coins) {
            if (coin <= amount) {
                int rest = brute(coins, amount - coin);
                if (rest >= 0 && rest + 1 < best) {
                    best = rest + 1;
                }
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
