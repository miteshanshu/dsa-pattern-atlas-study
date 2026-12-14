package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class StockProfitTest {

    private static final int[] LESSON = {7, 1, 5, 3, 6, 4};

    @Test
    void theLessonEarnsSeven() {
        assertEquals(7, StockProfit.maxProfit(LESSON));
        assertEquals(7, StockProfit.maxProfitByPeaks(LESSON));
        assertEquals(7, StockProfit.brute(LESSON));
    }

    @Test
    void flatPricesEarnNothing() {
        int[] flat = {3, 3, 3};
        assertEquals(0, StockProfit.maxProfit(flat));
        assertEquals(0, StockProfit.maxProfitByPeaks(flat));
    }

    @Test
    void fallingPricesEarnNothing() {
        int[] falling = {5, 4, 3};
        assertEquals(0, StockProfit.maxProfit(falling));
        assertEquals(0, StockProfit.brute(falling));
    }

    @Test
    void oneLongRiseIsOneTrade() {
        int[] rising = {1, 2, 3, 4, 5};
        assertEquals(4, StockProfit.maxProfit(rising));
        assertEquals(1, StockProfit.trades(rising).size());
    }

    @Test
    void aSingleDayEarnsNothing() {
        assertEquals(0, StockProfit.maxProfit(new int[] {5}));
        assertEquals(0, StockProfit.maxProfitByPeaks(new int[] {5}));
    }

    @Test
    void noDaysEarnNothing() {
        assertEquals(0, StockProfit.maxProfit(new int[0]));
        assertEquals(0, StockProfit.brute(new int[0]));
    }

    @Test
    void theTradesNameTheirBuyAndSellDays() {
        List<int[]> trades = StockProfit.trades(LESSON);
        assertEquals(2, trades.size());
        assertEquals(1, trades.get(0)[0]);
        assertEquals(2, trades.get(0)[1]);
        assertEquals(3, trades.get(1)[0]);
        assertEquals(4, trades.get(1)[1]);
    }

    @Test
    void aZigzagCollectsEveryRise() {
        int[] zigzag = {1, 5, 1, 5, 1, 5};
        assertEquals(12, StockProfit.maxProfit(zigzag));
        assertEquals(12, StockProfit.brute(zigzag));
    }

    @Test
    void plateausDoNotChangeTheProfit() {
        int[] flatTop = {2, 2, 5, 5, 1, 1};
        assertEquals(3, StockProfit.maxProfit(flatTop));
        assertEquals(3, StockProfit.maxProfitByPeaks(flatTop));
    }

    @Test
    void aLongRiseIsCollectedOnce() {
        int[] prices = new int[20];
        for (int i = 0; i < 20; i++) {
            prices[i] = i + 1;
        }
        assertEquals(19, StockProfit.maxProfit(prices));
        assertEquals(19, StockProfit.brute(prices));
    }

    @Test
    void theTwoReadingsAgreeOnRandomSeries() {
        Random random = new Random(2121);
        for (int trial = 0; trial < 200; trial++) {
            int[] prices = randomPrices(random);
            assertEquals(StockProfit.maxProfit(prices), StockProfit.maxProfitByPeaks(prices));
        }
    }

    @Test
    void theSearchAgreesOnRandomSeries() {
        Random random = new Random(2121);
        for (int trial = 0; trial < 200; trial++) {
            int[] prices = randomPrices(random);
            assertEquals(StockProfit.maxProfit(prices), StockProfit.brute(prices));
        }
    }

    @Test
    void everyShortSeriesAgreesWithTheSearch() {
        for (int length = 1; length <= 5; length++) {
            int total = 1;
            for (int i = 0; i < length; i++) {
                total *= 3;
            }
            for (int code = 0; code < total; code++) {
                int[] prices = new int[length];
                int left = code;
                for (int i = 0; i < length; i++) {
                    prices[i] = 1 + left % 3;
                    left /= 3;
                }
                assertEquals(StockProfit.brute(prices), StockProfit.maxProfit(prices));
            }
        }
    }

    private static int[] randomPrices(Random random) {
        int count = 1 + random.nextInt(8);
        int[] prices = new int[count];
        for (int i = 0; i < count; i++) {
            prices[i] = 1 + random.nextInt(12);
        }
        return prices;
    }
}
