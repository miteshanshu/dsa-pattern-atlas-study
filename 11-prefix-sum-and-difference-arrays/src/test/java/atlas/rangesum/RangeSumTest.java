package atlas.rangesum;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RangeSumTest {
    @Test
    void prefixArrayHasLengthNPlusOneAndStartsAtZero() {
        long[] pre = RangeSum.build(new int[] {3, -1, 4, 1, -5, 9, 2});
        assertArrayEquals(new long[] {0, 3, 2, 6, 7, 2, 11, 13}, pre);
        assertArrayEquals(new long[] {0}, RangeSum.build(new int[0]));
    }

    @Test
    void inclusiveRangeIsOneSubtraction() {
        int[] a = {3, -1, 4, 1, -5, 9, 2};
        long[] pre = RangeSum.build(a);
        assertEquals(9, RangeSum.inclusive(pre, 2, 5));
        assertEquals(13, RangeSum.inclusive(pre, 0, 6));
        assertEquals(1, RangeSum.inclusive(pre, 3, 3));
    }

    @Test
    void everyRangeMatchesTheDirectLoop() {
        Random rnd = new Random(2201);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(15);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(41) - 20;
            long[] pre = RangeSum.build(a);
            for (int l = 0; l < n; l++) for (int r = l; r < n; r++) assertEquals(RangeSumOracle.inclusive(a, l, r), RangeSum.inclusive(pre, l, r));
        }
    }

    @Test
    void badRangesAreRejected() {
        long[] pre = RangeSum.build(new int[] {1, 2, 3});
        assertThrows(IllegalArgumentException.class, () -> RangeSum.inclusive(pre, -1, 1));
        assertThrows(IllegalArgumentException.class, () -> RangeSum.inclusive(pre, 2, 1));
        assertThrows(IllegalArgumentException.class, () -> RangeSum.inclusive(pre, 0, 3));
        assertThrows(NullPointerException.class, () -> RangeSum.build(null));
    }

    @Test
    void flagCountsAddOnePerTrueFlag() {
        assertArrayEquals(new int[] {0, 1, 1, 2, 3, 4}, RangeSum.countFlags(new boolean[] {true, false, true, true, true}));
        assertArrayEquals(new int[] {0}, RangeSum.countFlags(new boolean[0]));
    }

    @Test
    void oddLengthWindowsAndLinearFormulaMatchTheOracle() {
        assertEquals(58, RangeSum.sumOddLengthWindows(new int[] {1, 4, 2, 5, 3}));
        Random rnd = new Random(2202);
        for (int round = 0; round < 2000; round++) {
            int n = 1 + rnd.nextInt(30);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rnd.nextInt(1000);
            long expected = RangeSumOracle.sumOddLength(a);
            assertEquals(expected, RangeSum.sumOddLengthWindows(a));
            assertEquals(expected, RangeSum.sumOddLengthLinear(a));
        }
    }

    @Test
    void buildingDoesNotChangeTheInput() {
        int[] a = {5, -2, 7};
        RangeSum.build(a);
        RangeSum.sumOddLengthWindows(a);
        RangeSum.sumOddLengthLinear(a);
        assertArrayEquals(new int[] {5, -2, 7}, a);
    }
}
