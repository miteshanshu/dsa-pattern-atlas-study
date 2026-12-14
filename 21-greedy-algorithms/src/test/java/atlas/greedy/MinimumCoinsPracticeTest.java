package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MinimumCoinsPracticeTest {

    @Test
    void theFirstChipExampleCostsOne() {
        assertEquals(1, Q1217.minCostToMoveChips(new int[] {1, 2, 3}));
        assertEquals(1, Q1217.brute(new int[] {1, 2, 3}));
    }

    @Test
    void theSecondChipExampleCostsTwo() {
        assertEquals(2, Q1217.minCostToMoveChips(new int[] {2, 2, 2, 3, 3}));
        assertEquals(2, Q1217.brute(new int[] {2, 2, 2, 3, 3}));
    }

    @Test
    void twoChipsOfDifferentParityCostOne() {
        assertEquals(1, Q1217.minCostToMoveChips(new int[] {1, 1000000000}));
        assertEquals(1, Q1217.brute(new int[] {1, 1000000000}));
    }

    @Test
    void oneChipCostsNothing() {
        assertEquals(0, Q1217.minCostToMoveChips(new int[] {7}));
        assertEquals(0, Q1217.brute(new int[] {7}));
    }

    @Test
    void theChipsAgreeWithTheBruteOnSmallRows() {
        Random random = new Random(2114);
        for (int trial = 0; trial < 200; trial++) {
            int size = random.nextInt(7) + 1;
            int[] positions = new int[size];
            for (int i = 0; i < size; i++) {
                positions[i] = random.nextInt(20) + 1;
            }
            assertEquals(Q1217.brute(positions), Q1217.minCostToMoveChips(positions), "size " + size);
        }
    }

    @Test
    void theFirstFruitExampleCostsFour() {
        assertEquals(4, Q2944.minimumCoins(new int[] {3, 1, 2}));
        assertEquals(4, Q2944.brute(new int[] {3, 1, 2}));
    }

    @Test
    void theSecondFruitExampleCostsTwo() {
        assertEquals(2, Q2944.minimumCoins(new int[] {1, 10, 1, 1}));
        assertEquals(2, Q2944.brute(new int[] {1, 10, 1, 1}));
    }

    @Test
    void theThirdFruitExampleCostsTwo() {
        assertEquals(2, Q2944.minimumCoins(new int[] {1, 10, 1, 1, 1}));
        assertEquals(2, Q2944.brute(new int[] {1, 10, 1, 1, 1}));
    }

    @Test
    void oneFruitCostsItsPrice() {
        assertEquals(5, Q2944.minimumCoins(new int[] {5}));
        assertEquals(5, Q2944.brute(new int[] {5}));
    }

    @Test
    void buyingTheFirstFruitCoversTheSecond() {
        assertEquals(3, Q2944.minimumCoins(new int[] {3, 9}));
        assertEquals(3, Q2944.brute(new int[] {3, 9}));
    }

    @Test
    void theFruitsAgreeWithTheBruteOnSmallRows() {
        Random random = new Random(2115);
        for (int trial = 0; trial < 150; trial++) {
            int size = random.nextInt(6) + 1;
            int[] prices = new int[size];
            for (int i = 0; i < size; i++) {
                prices[i] = random.nextInt(12) + 1;
            }
            assertEquals(Q2944.brute(prices), Q2944.minimumCoins(prices), "size " + size);
        }
    }
}
