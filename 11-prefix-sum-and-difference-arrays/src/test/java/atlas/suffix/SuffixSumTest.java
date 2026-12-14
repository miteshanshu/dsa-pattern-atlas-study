package atlas.suffix;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SuffixSumTest {
    @Test
    void suffixArrayHasLengthNPlusOneAndEndsAtZero() {
        long[] suf = SuffixSum.build(new int[] {5, -2, 7, 1, -4, 3, 6});
        assertArrayEquals(new long[] {16, 11, 13, 6, 5, 9, 6, 0}, suf);
        assertArrayEquals(new long[] {0}, SuffixSum.build(new int[0]));
    }

    @Test
    void inclusiveRangeIsOneSubtraction() {
        int[] a = {5, -2, 7, 1, -4, 3, 6};
        long[] suf = SuffixSum.build(a);
        assertEquals(4, SuffixSum.inclusive(suf, 2, 4));
        assertEquals(16, SuffixSum.inclusive(suf, 0, 6));
        assertEquals(6, SuffixSum.inclusive(suf, 6, 6));
    }

    @Test
    void everyRangeMatchesTheDirectLoop() {
        Random rnd = new Random(2301);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(15);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(41) - 20;
            long[] suf = SuffixSum.build(a);
            for (int l = 0; l < n; l++) for (int r = l; r < n; r++) assertEquals(SuffixSumOracle.inclusive(a, l, r), SuffixSum.inclusive(suf, l, r));
        }
    }

    @Test
    void suffixCellIsTheTotalMinusTheMatchingPrefix() {
        Random rnd = new Random(2302);
        for (int round = 0; round < 2000; round++) {
            int n = rnd.nextInt(20);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(2001) - 1000;
            long[] suf = SuffixSum.build(a);
            long[] pre = atlas.rangesum.RangeSum.build(a);
            for (int i = 0; i <= n; i++) assertEquals(pre[n] - pre[i], suf[i]);
        }
    }

    @Test
    void badRangesAreRejected() {
        long[] suf = SuffixSum.build(new int[] {1, 2, 3});
        assertThrows(IllegalArgumentException.class, () -> SuffixSum.inclusive(suf, -1, 1));
        assertThrows(IllegalArgumentException.class, () -> SuffixSum.inclusive(suf, 2, 1));
        assertThrows(IllegalArgumentException.class, () -> SuffixSum.inclusive(suf, 0, 3));
        assertThrows(NullPointerException.class, () -> SuffixSum.build(null));
    }

    @Test
    void flagCountsAddOnePerTrueFlagFromTheRight() {
        assertArrayEquals(new int[] {4, 3, 3, 2, 1, 0}, SuffixSum.countFlags(new boolean[] {true, false, true, true, true}));
        assertArrayEquals(new int[] {0}, SuffixSum.countFlags(new boolean[0]));
    }

    @Test
    void buildingDoesNotChangeTheInput() {
        int[] a = {5, -2, 7};
        SuffixSum.build(a);
        SuffixSum.maxProfitTwoTrades(new int[] {3, 1, 4});
        assertArrayEquals(new int[] {5, -2, 7}, a);
        int[] prices = {3, 3, 5, 0, 0, 3, 1, 4};
        SuffixSum.maxProfitTwoTrades(prices);
        assertArrayEquals(new int[] {3, 3, 5, 0, 0, 3, 1, 4}, prices);
    }
}
