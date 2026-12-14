package atlas.prefix;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PrefixSumTest {
    @Test
    void buildStartsAtZeroAndHasOneMoreCell() {
        long[] pre = PrefixSum.build(new int[] {2, -5, 1});
        assertArrayEquals(new long[] {0, 2, -3, -2}, pre);
        assertArrayEquals(new long[] {0}, PrefixSum.build(new int[0]));
    }

    @Test
    void rangeSumIsOneSubtractionAndChecksBounds() {
        long[] pre = PrefixSum.build(new int[] {2, -5, 1, 3, -4});
        assertEquals(-1, PrefixSum.rangeSum(pre, 1, 4));
        assertEquals(0, PrefixSum.rangeSum(pre, 2, 2));
        assertThrows(IllegalArgumentException.class, () -> PrefixSum.rangeSum(pre, 3, 2));
        assertThrows(IllegalArgumentException.class, () -> PrefixSum.rangeSum(pre, 0, 6));
        assertThrows(IllegalArgumentException.class, () -> PrefixSum.rangeSum(pre, -1, 2));
    }

    @Test
    void traceIsImmutableAndKeepsExtremesIncludingTheEmptyPrefix() {
        int[] a = {-3, 2, -3, 4, 2};
        PrefixSum.Trace t = PrefixSum.trace(a);
        assertEquals(-4, t.minPrefix());
        assertEquals(2, t.maxPrefix());
        long[] copy = t.prefix();
        copy[0] = 99;
        assertEquals(0, t.prefix()[0]);
        assertEquals(0, PrefixSum.trace(new int[] {5, 1}).minPrefix());
    }

    @Test
    void largeValuesDoNotOverflowBecausePrefixesAreLong() {
        int[] a = new int[100000];
        java.util.Arrays.fill(a, 100000);
        long[] pre = PrefixSum.build(a);
        assertEquals(10_000_000_000L, pre[a.length]);
    }

    @Test
    void randomRangesMatchDirectSums() {
        Random rnd = new Random(2101);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(14);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(41) - 20;
            long[] pre = PrefixSum.build(a);
            for (int from = 0; from <= n; from++)
                for (int to = from; to <= n; to++)
                    assertEquals(PrefixSumOracle.rangeSum(a, from, to), PrefixSum.rangeSum(pre, from, to));
        }
    }

    @Test
    void minStartAndSplitMatchTheirOracles() {
        Random rnd = new Random(2102);
        for (int round = 0; round < 3000; round++) {
            int n = 2 + rnd.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(21) - 10;
            assertEquals(PrefixSumOracle.minStartValue(a), PrefixSum.minStartValue(a));
            assertEquals(PrefixSumOracle.waysToSplit(a), PrefixSum.waysToSplit(a));
        }
    }

    @Test
    void demoValuesAreFixed() {
        int[] a = {2, -5, 1, 3, -4, 6, -2};
        assertEquals(2, PrefixSum.waysToSplit(new int[] {2, 3, 1, 0}));
        assertEquals(4, PrefixSum.minStartValue(a));
        assertEquals(3, PrefixSum.waysToSplit(a));
        assertEquals(PrefixSumOracle.waysToSplit(a), PrefixSum.waysToSplit(a));
        int[] before = a.clone();
        PrefixSum.build(a);
        PrefixSum.trace(a);
        PrefixSum.minStartValue(a);
        PrefixSum.waysToSplit(a);
        PrefixSum.maxTwoNonOverlapping(new int[] {1, 2, 3}, 1, 1);
        assertArrayEquals(before, a);
    }
}
