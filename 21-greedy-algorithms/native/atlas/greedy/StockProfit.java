package atlas.greedy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Finds the largest profit from a price series when any number of trades is allowed and each day is one price.
 *
 * <p>A trade from day a to day b earns the price at b minus the price at a, which is the sum of the day-to-day
 * changes inside that stretch. Holding at most one share means each day's change can be collected at most once, so
 * no strategy can earn more than the sum of the positive changes, and buying at the start of every rising stretch
 * and selling at its end earns exactly that. The bound and the construction meet, so the answer is that sum.</p>
 *
 * <p>The second reading walks the price curve instead: buy at each valley and sell at the next peak, which collects
 * the same rises and names the trades. The search over every buy, sell and wait choice is the check.</p>
 */
public final class StockProfit {

    private StockProfit() {
    }

    /** The largest profit from unlimited fee-free trades, from the sum of the positive daily changes. */
    public static int maxProfit(int[] prices) {
        int profit = 0;
        for (int day = 1; day < prices.length; day++) {
            if (prices[day] > prices[day - 1]) {
                profit += prices[day] - prices[day - 1];
            }
        }
        return profit;
    }

    /** The same profit from buying at each valley and selling at the next peak. */
    public static int maxProfitByPeaks(int[] prices) {
        int profit = 0;
        int day = 0;
        while (day < prices.length - 1) {
            while (day < prices.length - 1 && prices[day + 1] <= prices[day]) {
                day++;
            }
            int buy = prices[day];
            while (day < prices.length - 1 && prices[day + 1] >= prices[day]) {
                day++;
            }
            profit += prices[day] - buy;
            day++;
        }
        return profit;
    }

    /** The trades the peak reading makes, as pairs of a buy day and a sell day. */
    public static List<int[]> trades(int[] prices) {
        List<int[]> out = new ArrayList<>();
        int day = 0;
        while (day < prices.length - 1) {
            while (day < prices.length - 1 && prices[day + 1] <= prices[day]) {
                day++;
            }
            int buyDay = day;
            while (day < prices.length - 1 && prices[day + 1] >= prices[day]) {
                day++;
            }
            if (prices[day] > prices[buyDay]) {
                out.add(new int[] {buyDay, day});
            }
            day++;
        }
        return out;
    }

    /** The largest profit, by searching every choice of buying, selling or waiting on each day. */
    public static int brute(int[] prices) {
        return search(prices, 0, false, new HashMap<>());
    }

    private static int search(int[] prices, int day, boolean holding, Map<Long, Integer> memo) {
        if (day == prices.length) {
            return 0;
        }
        long key = day * 2L + (holding ? 1 : 0);
        Integer seen = memo.get(key);
        if (seen != null) {
            return seen;
        }
        int best = search(prices, day + 1, holding, memo);
        if (holding) {
            best = Math.max(best, prices[day] + search(prices, day + 1, false, memo));
        } else {
            best = Math.max(best, -prices[day] + search(prices, day + 1, true, memo));
        }
        memo.put(key, best);
        return best;
    }
}
