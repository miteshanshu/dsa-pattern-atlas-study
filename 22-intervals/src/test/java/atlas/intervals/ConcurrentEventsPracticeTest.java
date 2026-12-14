package atlas.intervals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class ConcurrentEventsPracticeTest {

    @Test
    void q121FirstExample() {
        assertEquals(5, Q121.maxProfit(new int[] {7, 1, 5, 3, 6, 4}));
    }

    @Test
    void q121SecondExample() {
        assertEquals(0, Q121.maxProfit(new int[] {7, 6, 4, 3, 1}));
    }

    @Test
    void q121WithOnePrice() {
        assertEquals(0, Q121.maxProfit(new int[] {5}));
    }

    @Test
    void q121WithTheBestBuyLast() {
        assertEquals(4, Q121.maxProfit(new int[] {2, 6, 1, 5}));
    }

    @Test
    void q121MatchesABruteForceOnRandomCases() {
        Random random = new Random(121);
        for (int i = 0; i < 150; i++) {
            int size = 1 + random.nextInt(7);
            int[] prices = new int[size];
            for (int j = 0; j < size; j++) {
                prices[j] = random.nextInt(12);
            }
            int expected = 0;
            for (int buy = 0; buy < size; buy++) {
                for (int sell = buy + 1; sell < size; sell++) {
                    expected = Math.max(expected, prices[sell] - prices[buy]);
                }
            }
            assertEquals(expected, Q121.maxProfit(prices), java.util.Arrays.toString(prices));
        }
    }

    @Test
    void q53FirstExample() {
        assertEquals(6, Q53.maxSubArray(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    }

    @Test
    void q53SecondExample() {
        assertEquals(1, Q53.maxSubArray(new int[] {1}));
    }

    @Test
    void q53WithEveryValueNegative() {
        assertEquals(-1, Q53.maxSubArray(new int[] {-3, -1, -2}));
    }

    @Test
    void q53WithEveryValuePositive() {
        assertEquals(10, Q53.maxSubArray(new int[] {1, 2, 3, 4}));
    }

    @Test
    void q53MatchesABruteForceOnRandomCases() {
        Random random = new Random(53);
        for (int i = 0; i < 150; i++) {
            int size = 1 + random.nextInt(7);
            int[] nums = new int[size];
            for (int j = 0; j < size; j++) {
                nums[j] = random.nextInt(11) - 5;
            }
            int expected = Integer.MIN_VALUE;
            for (int from = 0; from < size; from++) {
                int sum = 0;
                for (int to = from; to < size; to++) {
                    sum += nums[to];
                    expected = Math.max(expected, sum);
                }
            }
            assertEquals(expected, Q53.maxSubArray(nums), java.util.Arrays.toString(nums));
        }
    }
}
