package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings of the twelfth row. */
class MergeArraysPracticeTest {

    @Test
    void theMedianOfThreeValuesIsTheMiddleOne() {
        assertEquals(2.0, Q4.findMedianSortedArrays(new int[] {1, 3}, new int[] {2}), 1e-9);
    }

    @Test
    void anEvenTotalTakesTheMeanOfTheTwoMiddleValues() {
        assertEquals(2.5, Q4.findMedianSortedArrays(new int[] {1, 2}, new int[] {3, 4}), 1e-9);
    }

    @Test
    void oneArrayEmptyLeavesTheOtherWhole() {
        assertEquals(1.0, Q4.findMedianSortedArrays(new int[0], new int[] {1}), 1e-9);
        assertEquals(2.0, Q4.findMedianSortedArrays(new int[] {2}, new int[0]), 1e-9);
        assertEquals(3.0, Q4.findMedianSortedArrays(new int[0], new int[] {1, 3, 5}), 1e-9);
    }

    @Test
    void theWalkingMedianMatchesAFullMerge() {
        Random random = new Random(4);
        for (int trial = 0; trial < 200; trial++) {
            int[] first = sortedRandom(random, random.nextInt(7));
            int[] second = sortedRandom(random, random.nextInt(7));
            if (first.length + second.length == 0) {
                continue;
            }
            int[] all = new int[first.length + second.length];
            System.arraycopy(first, 0, all, 0, first.length);
            System.arraycopy(second, 0, all, first.length, second.length);
            Arrays.sort(all);
            double expected = all.length % 2 == 1
                    ? all[all.length / 2]
                    : (all[all.length / 2 - 1] + all[all.length / 2]) / 2.0;
            assertEquals(expected, Q4.findMedianSortedArrays(first, second), 1e-9, "trial " + trial);
        }
    }

    @Test
    void theFirstFractionExample() {
        assertArrayEquals(new int[] {2, 5}, Q786.kthSmallestPrimeFraction(new int[] {1, 2, 3, 5}, 3));
    }

    @Test
    void theSecondFractionExample() {
        assertArrayEquals(new int[] {1, 7}, Q786.kthSmallestPrimeFraction(new int[] {1, 7}, 1));
    }

    @Test
    void theLastPlaceOfSixFractions() {
        assertArrayEquals(new int[] {2, 3}, Q786.kthSmallestPrimeFraction(new int[] {1, 2, 3, 5}, 6));
    }

    @Test
    void theFractionsMatchEveryPairTriedByBruteForce() {
        Random random = new Random(786);
        for (int trial = 0; trial < 120; trial++) {
            int count = 2 + random.nextInt(5);
            int[] pool = {1, 2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31};
            int[] values = new int[count];
            java.util.Set<Integer> seen = new java.util.HashSet<>();
            int at = 0;
            while (at < count) {
                int value = pool[random.nextInt(pool.length)];
                if (seen.add(value)) {
                    values[at++] = value;
                }
            }
            Arrays.sort(values);
            List<int[]> fractions = new ArrayList<>();
            for (int i = 0; i < values.length; i++) {
                for (int j = i + 1; j < values.length; j++) {
                    fractions.add(new int[] {values[i], values[j]});
                }
            }
            fractions.sort((one, other) -> Long.compare((long) one[0] * other[1], (long) other[0] * one[1]));
            int k = 1 + random.nextInt(fractions.size());
            assertArrayEquals(fractions.get(k - 1), Q786.kthSmallestPrimeFraction(values, k), "trial " + trial);
        }
    }

    // The problem's array holds 1 and primes, so no two fractions can be equal; a composite pool
    // would create ties and make the kth answer ambiguous.

    private static int[] sortedRandom(Random random, int length) {
        int[] values = new int[length];
        for (int i = 0; i < length; i++) {
            values[i] = random.nextInt(25);
        }
        Arrays.sort(values);
        return values;
    }
}
