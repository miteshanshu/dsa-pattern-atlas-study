package atlas.suffix;

/** Standalone solution: the best trade up to each day from the left, plus the best trade after it from the right. */
public final class StockTwoTrades {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        if (n == 0) return 0;
        int[] fromRight = new int[n + 1];
        int highest = prices[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            highest = Math.max(highest, prices[i]);
            fromRight[i] = Math.max(fromRight[i + 1], highest - prices[i]);
        }
        int lowest = prices[0], bestLeft = 0, best = 0;
        for (int i = 0; i < n; i++) {
            lowest = Math.min(lowest, prices[i]);
            bestLeft = Math.max(bestLeft, prices[i] - lowest);
            best = Math.max(best, bestLeft + fromRight[i]);
        }
        return best;
    }
}
