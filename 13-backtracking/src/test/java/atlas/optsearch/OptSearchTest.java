package atlas.optsearch;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class OptSearchTest {
    private static final int[] W3 = {10, 20, 30};
    private static final int[] V3 = {60, 100, 120};
    private static final int[] W9 = {2, 3, 4, 5, 6, 7, 8, 9, 10};
    private static final int[] V9 = {6, 5, 8, 7, 12, 9, 14, 11, 16};
    private static final int[] W10 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    private static final int[] V10 = {2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
    private static final int[] W6 = {12, 7, 11, 8, 9, 15};
    private static final int[] V6 = {24, 13, 23, 15, 16, 28};

    @Test
    void theSmallCaseKeepsItsCounters() {
        Knapsack plain = new Knapsack();
        assertEquals(220, plain.plain(W3, V3, 50));
        assertEquals(14, plain.calls());
        assertEquals(6, plain.takes());
        assertEquals(3, plain.deepest());
        Knapsack bounded = new Knapsack();
        assertEquals(220, bounded.bounded(W3, V3, 50));
        assertEquals(12, bounded.calls());
        assertEquals(1, bounded.pruned());
    }

    @Test
    void theNineItemCaseShowsTheGap() {
        Knapsack plain = new Knapsack();
        assertEquals(47, plain.plain(W9, V9, 25));
        assertEquals(629, plain.calls());
        assertEquals(225, plain.takes());
        Knapsack bounded = new Knapsack();
        assertEquals(47, bounded.bounded(W9, V9, 25));
        assertEquals(476, bounded.calls());
        assertEquals(52, bounded.pruned());
        Knapsack ordered = new Knapsack();
        assertEquals(47, ordered.ordered(W9, V9, 25));
        assertEquals(151, ordered.calls());
        assertEquals(37, ordered.pruned());
    }

    @Test
    void theTenItemCaseIsWhereTheOrderPays() {
        Knapsack plain = new Knapsack();
        assertEquals(37, plain.plain(W10, V10, 30));
        assertEquals(1551, plain.calls());
        Knapsack ordered = new Knapsack();
        assertEquals(37, ordered.ordered(W10, V10, 30));
        assertEquals(81, ordered.calls());
        assertEquals(29, ordered.pruned());
        assertEquals(10, ordered.deepest());
    }

    @Test
    void theOrderCanCostAsWell() {
        Knapsack bounded = new Knapsack();
        assertEquals(106, bounded.bounded(W6, V6, 60));
        assertEquals(54, bounded.calls());
        Knapsack ordered = new Knapsack();
        assertEquals(106, ordered.ordered(W6, V6, 60));
        assertEquals(62, ordered.calls());
    }

    @Test
    void theThreeWalksAgreeWithTheTable() {
        Random random = new Random(4082);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(10);
            int[] weights = new int[n];
            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                weights[i] = 1 + random.nextInt(12);
                values[i] = 1 + random.nextInt(20);
            }
            int limit = random.nextInt(30);
            int reference = KnapsackOracle.table(weights, values, limit);
            assertEquals(reference, new Knapsack().plain(weights, values, limit));
            assertEquals(reference, new Knapsack().bounded(weights, values, limit));
            assertEquals(reference, new Knapsack().ordered(weights, values, limit));
        }
    }

    @Test
    void theEnumerationAgreesOnShortLists() {
        Random random = new Random(4083);
        for (int round = 0; round < 150; round++) {
            int n = 1 + random.nextInt(8);
            int[] weights = new int[n];
            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                weights[i] = 1 + random.nextInt(9);
                values[i] = 1 + random.nextInt(15);
            }
            int limit = random.nextInt(25);
            int reference = KnapsackOracle.enumerate(weights, values, limit);
            assertEquals(reference, new Knapsack().ordered(weights, values, limit));
        }
    }

    @Test
    void everyRefusedInputAnswersZero() {
        assertEquals(0, new Knapsack().plain(null, V3, 50));
        assertEquals(0, new Knapsack().bounded(W3, null, 50));
        assertEquals(0, new Knapsack().ordered(new int[]{1, 2}, new int[]{5}, 5));
        assertEquals(0, new Knapsack().plain(new int[0], new int[0], 5));
        assertEquals(0, new Knapsack().ordered(W3, V3, -1));
        assertEquals(0, new Knapsack().plain(new int[]{5}, new int[]{7}, 4));
    }

    @Test
    void aCallersArraysComeBackUnchanged() {
        int[] weights = W9.clone();
        int[] values = V9.clone();
        new Knapsack().ordered(weights, values, 25);
        assertArrayEquals(W9, weights);
        assertArrayEquals(V9, values);
    }

    @Test
    void theOrderedWalkNeverAnswersLessThanThePlainOne() {
        Random random = new Random(4084);
        for (int round = 0; round < 100; round++) {
            int n = 2 + random.nextInt(9);
            int[] weights = new int[n];
            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                weights[i] = 1 + random.nextInt(10);
                values[i] = 1 + random.nextInt(18);
            }
            int limit = random.nextInt(28);
            int plain = new Knapsack().plain(weights, values, limit);
            assertEquals(plain, new Knapsack().bounded(weights, values, limit));
            assertEquals(plain, new Knapsack().ordered(weights, values, limit));
        }
    }
}
