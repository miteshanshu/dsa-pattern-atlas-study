package atlas.advsearch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** Checks the two practice problems against their official examples and against a second reading. */
class FeasibilitySearchPracticeTest {

    @Test
    void candiesAnswerTheirExamples() {
        assertEquals(5, Q2226.maximumCandies(new int[] {5, 8, 6}, 3));
        assertEquals(0, Q2226.maximumCandies(new int[] {2, 5}, 11));
        assertEquals(1, Q2226.maximumCandies(new int[] {1, 1, 1}, 3));
        assertEquals(2, Q2226.maximumCandies(new int[] {4}, 2));
        assertEquals(0, Q2226.maximumCandies(new int[] {1}, 2));
    }

    @Test
    void candiesAgreeWithAScanOverEveryPileSize() {
        Random random = new Random(2301L);
        for (int trial = 0; trial < 200; trial++) {
            int count = 1 + random.nextInt(4);
            int[] candies = new int[count];
            for (int i = 0; i < count; i++) {
                candies[i] = 1 + random.nextInt(12);
            }
            long k = 1 + random.nextInt(12);
            int expected = 0;
            for (int size = 1; size <= 12; size++) {
                long served = 0;
                for (int pile : candies) {
                    served += pile / size;
                }
                if (served >= k) {
                    expected = size;
                }
            }
            assertEquals(expected, Q2226.maximumCandies(candies, k), Arrays.toString(candies) + " " + k);
        }
    }

    @Test
    void productsAnswerTheirExamples() {
        assertEquals(3, Q2064.minimizedMaximum(6, new int[] {11, 6}));
        assertEquals(5, Q2064.minimizedMaximum(7, new int[] {15, 10, 10}));
        assertEquals(100000, Q2064.minimizedMaximum(1, new int[] {100000}));
        assertEquals(1, Q2064.minimizedMaximum(4, new int[] {1, 1, 1, 1}));
        assertEquals(2, Q2064.minimizedMaximum(3, new int[] {4}));
    }

    @Test
    void productsAgreeWithAScanOverEveryLoad() {
        Random random = new Random(2302L);
        for (int trial = 0; trial < 200; trial++) {
            int types = 1 + random.nextInt(3);
            int[] quantities = new int[types];
            int stores = 0;
            for (int i = 0; i < types; i++) {
                quantities[i] = 1 + random.nextInt(10);
                stores += quantities[i];
            }
            int n = types + random.nextInt(stores - types + 1);
            int expected = 0;
            for (int load = 1; load <= 10; load++) {
                long needed = 0;
                for (int quantity : quantities) {
                    needed += (quantity + load - 1) / load;
                }
                if (needed <= n) {
                    expected = load;
                    break;
                }
            }
            assertEquals(expected, Q2064.minimizedMaximum(n, quantities), Arrays.toString(quantities) + " " + n);
        }
    }
}
