package atlas.suffix;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SuffixSumPracticeTest {
    @Test
    void officialExamples() {
        assertEquals(5, SuffixSum.maxSplitScore("011101"));
        assertEquals(5, SuffixSum.maxSplitScore("00111"));
        assertEquals(3, SuffixSum.maxSplitScore("1111"));
        assertEquals(5, new ScoreAfterSplit().maxScore("011101"));
        assertEquals(2, SuffixSum.bestClosingHour("YYNY"));
        assertEquals(0, SuffixSum.bestClosingHour("NNNNN"));
        assertEquals(4, SuffixSum.bestClosingHour("YYYY"));
        assertEquals(2, new ShopClosing().bestClosingTime("YYNY"));
        assertEquals(6, SuffixSum.maxProfitTwoTrades(new int[] {3, 3, 5, 0, 0, 3, 1, 4}));
        assertEquals(4, SuffixSum.maxProfitTwoTrades(new int[] {1, 2, 3, 4, 5}));
        assertEquals(0, SuffixSum.maxProfitTwoTrades(new int[] {7, 6, 4, 3, 1}));
        assertEquals(6, new StockTwoTrades().maxProfit(new int[] {3, 3, 5, 0, 0, 3, 1, 4}));
    }

    @Test
    void splitScoreMatchesTheOracleAndTheStandaloneClass() {
        Random rnd = new Random(2303);
        for (int round = 0; round < 3000; round++) {
            int n = 2 + rnd.nextInt(14);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append(rnd.nextBoolean() ? '1' : '0');
            String s = sb.toString();
            int expected = SuffixSumOracle.maxSplitScore(s);
            assertEquals(expected, SuffixSum.maxSplitScore(s));
            assertEquals(expected, new ScoreAfterSplit().maxScore(s));
        }
        assertThrows(IllegalArgumentException.class, () -> SuffixSum.maxSplitScore("1"));
    }

    @Test
    void closingHourMatchesTheOracleAndPicksTheEarliestTie() {
        Random rnd = new Random(2304);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(14);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append(rnd.nextBoolean() ? 'Y' : 'N');
            String c = sb.toString();
            int expected = SuffixSumOracle.bestClosingHour(c);
            assertEquals(expected, SuffixSum.bestClosingHour(c));
            assertEquals(expected, new ShopClosing().bestClosingTime(c));
        }
        assertEquals(0, SuffixSum.bestClosingHour("N"));
    }

    @Test
    void twoTradeProfitMatchesTheOracleAndLargeInputsRun() {
        Random rnd = new Random(2305);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(12);
            int[] p = new int[n];
            for (int i = 0; i < n; i++) p[i] = rnd.nextInt(10);
            int expected = SuffixSumOracle.maxProfitTwoTrades(p);
            assertEquals(expected, SuffixSum.maxProfitTwoTrades(p));
            assertEquals(expected, new StockTwoTrades().maxProfit(p));
        }
        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++) big[i] = i % 2 == 0 ? 0 : 100000;
        assertEquals(200000, SuffixSum.maxProfitTwoTrades(big));
        assertEquals(200000, new StockTwoTrades().maxProfit(big));
    }
}
