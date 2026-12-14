package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class CoinGreedyTest {

    private static final int[] CANONICAL = {1, 5, 10, 25};

    @Test
    void theCanonicalSystemMatchesTheBestOnTheLessonAmounts() {
        for (int amount : new int[] {63, 30, 99}) {
            CoinGreedy.Run greedy = CoinGreedy.byGreedy(CANONICAL, amount);
            CoinGreedy.Run best = CoinGreedy.bySearch(CANONICAL, amount);
            assertEquals(best.coins(), greedy.coins(), "amount " + amount);
            assertEquals(0, greedy.left(), "amount " + amount);
        }
    }

    @Test
    void theThreeCoinSystemBreaksTheLocalChoice() {
        CoinGreedy.Run greedy = CoinGreedy.byGreedy(new int[] {1, 3, 4}, 6);
        CoinGreedy.Run best = CoinGreedy.bySearch(new int[] {1, 3, 4}, 6);
        assertEquals(3, greedy.coins());
        assertEquals(2, best.coins());
    }

    @Test
    void theThreeCoinSystemIsFineOnEight() {
        assertEquals(2, CoinGreedy.byGreedy(new int[] {1, 3, 4}, 8).coins());
        assertEquals(2, CoinGreedy.bySearch(new int[] {1, 3, 4}, 8).coins());
    }

    @Test
    void anAmountOfZeroUsesNoCoin() {
        assertEquals(0, CoinGreedy.byGreedy(CANONICAL, 0).coins());
        assertEquals(0, CoinGreedy.bySearch(CANONICAL, 0).coins());
        assertEquals(0, CoinGreedy.byGreedy(CANONICAL, 0).left());
    }

    @Test
    void theSearchAgreesWithEveryAmountOnTheCanonicalSystem() {
        for (int amount = 1; amount <= 100; amount++) {
            assertEquals(CoinGreedy.bySearch(CANONICAL, amount).coins(),
                    CoinGreedy.byGreedy(CANONICAL, amount).coins(), "amount " + amount);
        }
    }

    @Test
    void theSearchNeverUsesMoreCoinsThanGreedyOnRandomSystems() {
        Random random = new Random(2101);
        for (int trial = 0; trial < 60; trial++) {
            int[] coins = {1, 1 + random.nextInt(4), 1 + random.nextInt(9)};
            int amount = random.nextInt(30);
            CoinGreedy.Run best = CoinGreedy.bySearch(coins, amount);
            CoinGreedy.Run greedy = CoinGreedy.byGreedy(coins, amount);
            assertTrue(best.coins() <= greedy.coins() || greedy.left() > 0,
                    "coins " + coins[0] + "," + coins[1] + "," + coins[2] + " amount " + amount);
        }
    }
}
