package atlas.greedy;

/**
 * Finds the largest profit from at most k trades on one share.
 *
 * <p>Once trades are capped, the greedy sum of rises is no longer enough, because a cap forces a choice between
 * rises. What survives is a table: after each day, the best profit with j trades finished and the best profit with
 * j trades finished while holding a share. Selling adds the day's price to the first, buying subtracts it from the
 * second, and the answer is the best finished state with any number of trades up to k.</p>
 *
 * <p>The search over every buy, sell and wait choice, with the count of trades carried along, is the check.</p>
 */
public final class Q188 {

    private Q188() {
    }

    /** The largest profit from at most k trades. */
    public static int maxProfit(int k, int[] prices) {
        int n = prices.length;
        if (n == 0 || k == 0) {
            return 0;
        }
        int limit = Math.min(k, n / 2);
        int[] cash = new int[limit + 1];
        int[] hold = new int[limit + 1];
        for (int j = 0; j <= limit; j++) {
            hold[j] = Integer.MIN_VALUE / 2;
        }
        for (int price : prices) {
            for (int j = limit; j >= 1; j--) {
                cash[j] = Math.max(cash[j], hold[j] + price);
                hold[j] = Math.max(hold[j], cash[j - 1] - price);
            }
        }
        int best = 0;
        for (int j = 0; j <= limit; j++) {
            best = Math.max(best, cash[j]);
        }
        return best;
    }

    /** The same answer by searching every choice, carrying the number of trades made. */
    public static int brute(int k, int[] prices) {
        return search(prices, 0, false, 0, k);
    }

    private static int search(int[] prices, int day, boolean holding, int used, int k) {
        if (day == prices.length) {
            return 0;
        }
        int best = search(prices, day + 1, holding, used, k);
        if (holding) {
            best = Math.max(best, prices[day] + search(prices, day + 1, false, used, k));
        } else if (used < k) {
            best = Math.max(best, -prices[day] + search(prices, day + 1, true, used + 1, k));
        }
        return best;
    }
}
