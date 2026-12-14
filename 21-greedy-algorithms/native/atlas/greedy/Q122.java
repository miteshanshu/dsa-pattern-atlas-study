package atlas.greedy;

import java.util.ArrayList;
import java.util.List;

/**
 * Finds the largest profit from unlimited trades on one share, where each day has one price.
 *
 * <p>The profit is the sum of the positive day-to-day changes, because a trade earns the changes inside its own
 * stretch and no strategy can collect a change twice.</p>
 */
public final class Q122 {

    private Q122() {
    }

    /** The largest profit from unlimited trades. */
    public static int maxProfit(int[] prices) {
        return StockProfit.maxProfit(prices);
    }

    /** The same profit from the valley and peak walk. */
    public static int byPeaks(int[] prices) {
        return StockProfit.maxProfitByPeaks(prices);
    }

    /** The same profit by search. */
    public static int brute(int[] prices) {
        return StockProfit.brute(prices);
    }
}
