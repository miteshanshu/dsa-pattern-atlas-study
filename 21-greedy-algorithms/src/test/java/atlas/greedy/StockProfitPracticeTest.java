package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class StockProfitPracticeTest {

    @Test
    void theOwnProblemMatchesTheLesson() {
        int[] prices = {7, 1, 5, 3, 6, 4};
        assertEquals(7, Q122.maxProfit(prices));
        assertEquals(7, Q122.byPeaks(prices));
        assertEquals(7, Q122.brute(prices));
    }

    @Test
    void theOwnProblemEarnsNothingWhenPricesOnlyFall() {
        assertEquals(0, Q122.maxProfit(new int[] {7, 6, 4, 3, 1}));
    }

    @Test
    void theOwnProblemAgreesWithTheSearchOnRandomSeries() {
        Random random = new Random(2121);
        for (int trial = 0; trial < 100; trial++) {
            int count = 1 + random.nextInt(8);
            int[] prices = new int[count];
            for (int i = 0; i < count; i++) {
                prices[i] = 1 + random.nextInt(10);
            }
            assertEquals(Q122.brute(prices), Q122.maxProfit(prices));
        }
    }

    @Test
    void theAlternatingExamplesMatchTheStatement() {
        assertEquals(7, Q1911.maxAlternatingSum(new int[] {4, 2, 5, 3}));
        assertEquals(8, Q1911.maxAlternatingSum(new int[] {5, 6, 7, 8}));
        assertEquals(10, Q1911.maxAlternatingSum(new int[] {6, 2, 1, 2, 4, 5}));
    }

    @Test
    void theAlternatingSumOfOneElementIsThatElement() {
        assertEquals(5, Q1911.maxAlternatingSum(new int[] {5}));
        assertEquals(5, Q1911.brute(new int[] {5}));
    }

    @Test
    void theAlternatingAnswerAgreesWithEverySubsequence() {
        Random random = new Random(2121);
        for (int trial = 0; trial < 100; trial++) {
            int count = 1 + random.nextInt(9);
            int[] nums = new int[count];
            for (int i = 0; i < count; i++) {
                nums[i] = 1 + random.nextInt(9);
            }
            assertEquals(Q1911.brute(nums), Q1911.maxAlternatingSum(nums));
        }
    }

    @Test
    void aRisingAlternatingArrayCountsItsFirstValueAndItsSteps() {
        assertEquals(5, Q1911.maxAlternatingSum(new int[] {1, 2, 3, 4, 5}));
        assertEquals(5, Q1911.brute(new int[] {1, 2, 3, 4, 5}));
    }

    @Test
    void theTwoTradeExampleEarnsSeven() {
        int[] prices = {3, 2, 6, 5, 0, 3};
        assertEquals(7, Q188.maxProfit(2, prices));
        assertEquals(7, Q188.brute(2, prices));
    }

    @Test
    void theOneTradeExampleEarnsOne() {
        assertEquals(1, Q188.maxProfit(1, new int[] {1, 2}));
        assertEquals(1, Q188.brute(1, new int[] {1, 2}));
    }

    @Test
    void theShortExampleEarnsTwo() {
        assertEquals(2, Q188.maxProfit(2, new int[] {2, 4, 1}));
        assertEquals(2, Q188.brute(2, new int[] {2, 4, 1}));
    }

    @Test
    void noTradesEarnNothing() {
        assertEquals(0, Q188.maxProfit(0, new int[] {1, 5, 2, 8}));
        assertEquals(0, Q188.brute(0, new int[] {1, 5, 2, 8}));
    }

    @Test
    void theCappedAnswerAgreesWithTheSearch() {
        Random random = new Random(2121);
        for (int trial = 0; trial < 100; trial++) {
            int count = 1 + random.nextInt(7);
            int[] prices = new int[count];
            for (int i = 0; i < count; i++) {
                prices[i] = 1 + random.nextInt(9);
            }
            int k = random.nextInt(4);
            assertEquals(Q188.brute(k, prices), Q188.maxProfit(k, prices));
        }
    }

    @Test
    void aCapAboveHalfTheDaysEqualsUnlimitedTrades() {
        int[] prices = {3, 2, 6, 5, 0, 3};
        assertEquals(StockProfit.maxProfit(prices), Q188.maxProfit(prices.length, prices));
    }
}
