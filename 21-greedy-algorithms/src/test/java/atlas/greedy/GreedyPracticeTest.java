package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class GreedyPracticeTest {

    @Test
    void lemonadeChangeAllowsTheFirstExample() {
        assertTrue(Q860.lemonadeChange(new int[] {5, 5, 5, 10, 20}));
    }

    @Test
    void lemonadeChangeRefusesTheSecondExample() {
        assertFalse(Q860.lemonadeChange(new int[] {5, 5, 10, 10, 20}));
    }

    @Test
    void lemonadeChangeMatchesAPlainTill() {
        Random random = new Random(860);
        for (int trial = 0; trial < 100; trial++) {
            int n = 1 + random.nextInt(8);
            int[] bills = new int[n];
            for (int i = 0; i < n; i++) {
                bills[i] = new int[] {5, 10, 20}[random.nextInt(3)];
            }
            assertEquals(plainTill(bills, 0, 0, 0, 0), Q860.lemonadeChange(bills),
                    java.util.Arrays.toString(bills));
        }
    }

    @Test
    void twoCitySchedCostMatchesTheFirstExample() {
        int[][] costs = {{10, 20}, {30, 200}, {400, 50}, {30, 20}};
        assertEquals(110, Q1029.twoCitySchedCost(costs));
    }

    @Test
    void twoCitySchedCostMatchesTheSecondExample() {
        int[][] costs = {{259, 770}, {448, 54}, {926, 667}, {184, 139}, {840, 118}, {577, 469}};
        assertEquals(1859, Q1029.twoCitySchedCost(costs));
    }

    @Test
    void twoCitySchedCostTakesTheCheaperOfOnePair() {
        assertEquals(15, Q1029.twoCitySchedCost(new int[][] {{10, 20}, {1, 5}}));
    }

    @Test
    void twoCitySchedCostMatchesEverySplit() {
        Random random = new Random(1029);
        for (int trial = 0; trial < 60; trial++) {
            int n = 1 + random.nextInt(3);
            int[][] costs = new int[2 * n][2];
            for (int i = 0; i < 2 * n; i++) {
                costs[i] = new int[] {1 + random.nextInt(50), 1 + random.nextInt(50)};
            }
            assertEquals(everySplit(costs), Q1029.twoCitySchedCost(costs), java.util.Arrays.deepToString(costs));
        }
    }

    private static boolean plainTill(int[] bills, int at, int fives, int tens, int twenties) {
        if (at == bills.length) {
            return true;
        }
        if (bills[at] == 5) {
            return plainTill(bills, at + 1, fives + 1, tens, twenties);
        }
        if (bills[at] == 10) {
            return fives > 0 && plainTill(bills, at + 1, fives - 1, tens + 1, twenties);
        }
        boolean withTen = tens > 0 && fives > 0
                && plainTill(bills, at + 1, fives - 1, tens - 1, twenties + 1);
        boolean withFives = fives >= 3 && plainTill(bills, at + 1, fives - 3, tens, twenties + 1);
        return withTen || withFives;
    }

    private static int everySplit(int[][] costs) {
        int n = costs.length / 2;
        int best = Integer.MAX_VALUE;
        for (int mask = 0; mask < (1 << costs.length); mask++) {
            if (Integer.bitCount(mask) != n) {
                continue;
            }
            int total = 0;
            for (int i = 0; i < costs.length; i++) {
                total += (mask & (1 << i)) != 0 ? costs[i][0] : costs[i][1];
            }
            best = Math.min(best, total);
        }
        return best;
    }
}
