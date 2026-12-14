package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MinimumCoinsTest {

    @Test
    void theLessonTakesSixCoinsEitherWay() {
        MinimumCoins.Run run = MinimumCoins.table(new int[] {1, 5, 10, 25}, 63);
        assertEquals(6, run.greedy());
        assertEquals(6, run.fewest());
        assertEquals(252, run.steps());
        assertEquals(6, MinimumCoins.brute(new int[] {1, 5, 10, 25}, 63));
    }

    @Test
    void theSmallestCounterexampleTakesTwoNotThree() {
        MinimumCoins.Run run = MinimumCoins.table(new int[] {1, 3, 4}, 6);
        assertEquals(3, run.greedy());
        assertEquals(2, run.fewest());
        assertEquals(18, run.steps());
        assertEquals(2, MinimumCoins.brute(new int[] {1, 3, 4}, 6));
    }

    @Test
    void theSameSystemLosesOnTenToo() {
        MinimumCoins.Run run = MinimumCoins.table(new int[] {1, 3, 4}, 10);
        assertEquals(4, run.greedy());
        assertEquals(3, run.fewest());
        assertEquals(3, MinimumCoins.brute(new int[] {1, 3, 4}, 10));
    }

    @Test
    void anAmountNobodyCanMakeIsMinusOne() {
        MinimumCoins.Run run = MinimumCoins.table(new int[] {5}, 3);
        assertEquals(-1, run.greedy());
        assertEquals(-1, run.fewest());
        assertEquals(-1, MinimumCoins.brute(new int[] {5}, 3));
    }

    @Test
    void anAmountOfZeroTakesNoCoins() {
        MinimumCoins.Run run = MinimumCoins.table(new int[] {1, 5, 10, 25}, 0);
        assertEquals(0, run.greedy());
        assertEquals(0, run.fewest());
    }

    @Test
    void oneCoinIsEnoughWhenItFits() {
        assertEquals(1, MinimumCoins.minimum(new int[] {7}, 7));
        assertEquals(1, MinimumCoins.greedy(new int[] {7}, 7));
    }

    @Test
    void theTableMatchesTheBruteOnSmallAmounts() {
        Random random = new Random(2112);
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(3) + 1;
            int[] coins = new int[size];
            for (int i = 0; i < size; i++) {
                coins[i] = random.nextInt(5) + 1;
            }
            int amount = random.nextInt(24);
            assertEquals(MinimumCoins.brute(coins, amount), MinimumCoins.minimum(coins, amount),
                    "amount " + amount);
        }
    }

    @Test
    void theGreedyAgreesOnTheMoneySystem() {
        Random random = new Random(2113);
        int[] coins = {1, 2, 5, 10, 20};
        for (int trial = 0; trial < 500; trial++) {
            int amount = random.nextInt(200);
            assertEquals(MinimumCoins.minimum(coins, amount), MinimumCoins.greedy(coins, amount),
                    "amount " + amount);
        }
    }

    @Test
    void theGreedyLosesOnTheOddSystem() {
        assertNotEquals(MinimumCoins.minimum(new int[] {1, 3, 4}, 6), MinimumCoins.greedy(new int[] {1, 3, 4}, 6));
        assertNotEquals(MinimumCoins.minimum(new int[] {1, 3, 4}, 10), MinimumCoins.greedy(new int[] {1, 3, 4}, 10));
    }

    @Test
    void theStepsAreTheAmountTimesTheCoins() {
        assertEquals(4 * 25, MinimumCoins.table(new int[] {1, 5, 10, 25}, 25).steps());
        assertEquals(3 * 0, MinimumCoins.table(new int[] {1, 3, 4}, 0).steps());
    }

    @Test
    void aLargeAmountFillsTheTableOnce() {
        MinimumCoins.Run run = MinimumCoins.table(new int[] {1, 5, 10, 25}, 1000);
        assertEquals(40, run.fewest());
        assertEquals(40, run.greedy());
        assertEquals(4000, run.steps());
    }

    @Test
    void theCoinsAreNotModified() {
        int[] coins = {4, 1, 3};
        int[] copy = coins.clone();
        MinimumCoins.greedy(coins, 6);
        MinimumCoins.table(coins, 6);
        assertEquals(copy.length, coins.length);
        assertEquals(4, coins[0]);
        assertEquals(1, coins[1]);
        assertEquals(3, coins[2]);
    }

    @Test
    void aSingleCoinSystemCountsTheCoins() {
        assertEquals(4, MinimumCoins.minimum(new int[] {3}, 12));
        assertEquals(4, MinimumCoins.greedy(new int[] {3}, 12));
        assertEquals(-1, MinimumCoins.minimum(new int[] {3}, 11));
    }
}
