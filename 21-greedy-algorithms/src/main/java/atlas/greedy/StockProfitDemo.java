package atlas.greedy;

import java.util.List;
import java.util.Random;

/** Prints the cases the stock-profit row's ledger records. */
public final class StockProfitDemo {

    private StockProfitDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] lesson = {7, 1, 5, 3, 6, 4};
        List<int[]> trades = StockProfit.trades(lesson);
        StringBuilder named = new StringBuilder();
        for (int[] trade : trades) {
            named.append(trade[0]).append('-').append(trade[1]).append(' ');
        }
        System.out.println("lesson " + StockProfit.maxProfit(lesson) + " peaks " + StockProfit.maxProfitByPeaks(lesson)
                + " brute " + StockProfit.brute(lesson) + " trades " + named.toString().trim());

        int[] flat = {3, 3, 3};
        System.out.println("flat " + StockProfit.maxProfit(flat) + " peaks " + StockProfit.maxProfitByPeaks(flat));

        int[] falling = {5, 4, 3};
        System.out.println("falling " + StockProfit.maxProfit(falling) + " peaks " + StockProfit.maxProfitByPeaks(falling));

        int[] rising = {1, 2, 3, 4, 5};
        System.out.println("rising " + StockProfit.maxProfit(rising) + " peaks " + StockProfit.maxProfitByPeaks(rising)
                + " trades " + StockProfit.trades(rising).size());

        int[] oneDay = {5};
        System.out.println("one day " + StockProfit.maxProfit(oneDay) + " peaks " + StockProfit.maxProfitByPeaks(oneDay));

        int[] none = {};
        System.out.println("no days " + StockProfit.maxProfit(none) + " brute " + StockProfit.brute(none));

        Random random = new Random(2121);
        int agreed = 0;
        for (int trial = 0; trial < 200; trial++) {
            int count = 1 + random.nextInt(8);
            int[] prices = new int[count];
            for (int i = 0; i < count; i++) {
                prices[i] = 1 + random.nextInt(12);
            }
            int sum = StockProfit.maxProfit(prices);
            if (sum == StockProfit.brute(prices) && sum == StockProfit.maxProfitByPeaks(prices)) {
                agreed++;
            }
        }
        System.out.println("two hundred series agree " + agreed);

        System.out.println("q122 lesson " + Q122.maxProfit(lesson) + " brute " + Q122.brute(lesson));

        int[] first = {4, 2, 5, 3};
        int[] second = {5, 6, 7, 8};
        int[] third = {6, 2, 1, 2, 4, 5};
        System.out.println("q1911 first " + Q1911.maxAlternatingSum(first) + " brute " + Q1911.brute(first));
        System.out.println("q1911 second " + Q1911.maxAlternatingSum(second) + " brute " + Q1911.brute(second));
        System.out.println("q1911 third " + Q1911.maxAlternatingSum(third) + " brute " + Q1911.brute(third));

        int[] twoTrades = {3, 2, 6, 5, 0, 3};
        int[] oneTrade = {1, 2};
        System.out.println("q188 first " + Q188.maxProfit(2, twoTrades) + " brute " + Q188.brute(2, twoTrades));
        System.out.println("q188 second " + Q188.maxProfit(1, oneTrade) + " brute " + Q188.brute(1, oneTrade));
        System.out.println("q188 third " + Q188.maxProfit(2, new int[] {2, 4, 1}) + " brute "
                + Q188.brute(2, new int[] {2, 4, 1}));
    }
}
