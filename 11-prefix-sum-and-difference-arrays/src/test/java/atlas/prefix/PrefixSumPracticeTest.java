package atlas.prefix;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefixSumPracticeTest {
    @Test
    void officialExamples() {
        assertEquals(5, PrefixSum.minStartValue(new int[] {-3, 2, -3, 4, 2}));
        assertEquals(1, PrefixSum.minStartValue(new int[] {1, 2}));
        assertEquals(5, PrefixSum.minStartValue(new int[] {1, -2, -3}));
        assertEquals(2, PrefixSum.waysToSplit(new int[] {10, 4, -8, 7}));
        assertEquals(2, PrefixSum.waysToSplit(new int[] {2, 3, 1, 0}));
        assertEquals(20, PrefixSum.maxTwoNonOverlapping(new int[] {0, 6, 5, 2, 2, 5, 1, 9, 4}, 1, 2));
        assertEquals(29, PrefixSum.maxTwoNonOverlapping(new int[] {3, 8, 1, 3, 2, 1, 8, 9, 0}, 3, 2));
        assertEquals(31, PrefixSum.maxTwoNonOverlapping(new int[] {2, 1, 5, 6, 0, 9, 5, 0, 3, 8}, 4, 3));
    }

    @Test
    void twoSubarraysMatchBruteForceInBothOrders() {
        Random rnd = new Random(2103);
        for (int round = 0; round < 3000; round++) {
            int n = 2 + rnd.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(10);
            int x = 1 + rnd.nextInt(n - 1);
            int y = 1 + rnd.nextInt(n - x);
            assertEquals(PrefixSumOracle.maxTwoNonOverlapping(a, x, y), PrefixSum.maxTwoNonOverlapping(a, x, y));
            assertEquals(PrefixSum.maxTwoNonOverlapping(a, x, y), PrefixSum.maxTwoNonOverlapping(a, y, x));
        }
    }

    @Test
    void largeSplitUsesLongSums() {
        int[] a = new int[100000];
        java.util.Arrays.fill(a, 100000);
        assertEquals(50000, PrefixSum.waysToSplit(a));
        assertEquals(50000, new SplitArrayWays().waysToSplitArray(a));
        int[] full = new int[1000];
        java.util.Arrays.fill(full, 1000);
        assertEquals(1_000_000, PrefixSum.maxTwoNonOverlapping(full, 1, 999));
        assertEquals(1_000_000, new TwoSubarraysSum().maxSumTwoNoOverlap(full, 500, 500));
        assertThrows(IllegalArgumentException.class, () -> PrefixSum.maxTwoNonOverlapping(new int[] {1, 2}, 2, 1));
        assertThrows(IllegalArgumentException.class, () -> PrefixSum.maxTwoNonOverlapping(new int[] {1, -2, 3}, 1, 1));
    }

    @Test
    void standaloneClassesAgreeWithTheMainClassOnRandomCases() {
        Random rnd = new Random(2104);
        for (int round = 0; round < 3000; round++) {
            int n = 2 + rnd.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(21) - 10;
            assertEquals(PrefixSumOracle.minStartValue(a), new StepByStepSum().minStartValue(a));
            assertEquals(PrefixSumOracle.waysToSplit(a), new SplitArrayWays().waysToSplitArray(a));
            int[] b = new int[n];
            for (int i = 0; i < n; i++) b[i] = rnd.nextInt(10);
            int x = 1 + rnd.nextInt(n - 1);
            int y = 1 + rnd.nextInt(n - x);
            assertEquals(PrefixSumOracle.maxTwoNonOverlapping(b, x, y), new TwoSubarraysSum().maxSumTwoNoOverlap(b, x, y));
        }
        assertEquals(5, new StepByStepSum().minStartValue(new int[] {-3, 2, -3, 4, 2}));
        assertEquals(31, new TwoSubarraysSum().maxSumTwoNoOverlap(new int[] {2, 1, 5, 6, 0, 9, 5, 0, 3, 8}, 4, 3));
    }
}
