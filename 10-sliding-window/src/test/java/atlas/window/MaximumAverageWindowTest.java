package atlas.window;

import org.junit.jupiter.api.Test;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class MaximumAverageWindowTest {
    @Test void signedWindowsUseExactNumeratorsAndEarliestTies() {
        var a = MaximumAverageWindow.maximum(new int[]{8,-4,9,3,-2,7},3).orElseThrow();
        assertEquals(new MaximumAverageWindow.MeanRange(0,3,13), a);
        assertEquals(13.0/3, a.asDouble());
        assertEquals(new MaximumAverageWindow.MeanRange(1,3,-5),
                MaximumAverageWindow.maximum(new int[]{-9,-2,-3,-8},2).orElseThrow());
        assertEquals(0, MaximumAverageWindow.maximum(new int[]{2,2,2,2},2).orElseThrow().start());
        assertEquals(-1.5, MaximumAverageWindow.maximum(new int[]{-1,-2},2).orElseThrow().asDouble());
    }

    @Test void validationAndMissingWindowsHaveDifferentMeanings() {
        assertThrows(NullPointerException.class, () -> MaximumAverageWindow.maximum(null,1));
        assertThrows(IllegalArgumentException.class, () -> MaximumAverageWindow.maximum(new int[0],0));
        assertThrows(IllegalArgumentException.class, () -> MaximumAverageWindow.recomputedMaximum(new int[]{1},-1));
        assertThrows(IllegalArgumentException.class, () -> MaximumAverageWindow.prefixMaximum(new int[]{1},0));
        assertTrue(MaximumAverageWindow.maximum(new int[0],1).isEmpty());
        assertTrue(MaximumAverageWindow.prefixMaximum(new int[]{1},2).isEmpty());
        assertTrue(MaximumAverageWindow.recomputedMaximum(new int[]{1},2).isEmpty());
        assertThrows(IllegalArgumentException.class, () -> new MaximumAverageWindow.MeanRange(-1,2,0));
        assertThrows(IllegalArgumentException.class, () -> new MaximumAverageWindow.MeanRange(2,2,0));
    }

    @Test void fullIntUpdatesDoNotFormAnOverflowingIntDifference() {
        int hi = Integer.MAX_VALUE, lo = Integer.MIN_VALUE;
        assertEquals(new MaximumAverageWindow.MeanRange(1,3,2L*hi),
                MaximumAverageWindow.maximum(new int[]{lo,hi,hi},2).orElseThrow());
        assertEquals(2L*lo, MaximumAverageWindow.maximum(new int[]{lo,lo},2).orElseThrow().sum());
        assertEquals(hi, MaximumAverageWindow.maximum(new int[]{lo,hi},1).orElseThrow().asDouble());
        assertEquals(1, MaximumAverageWindow.countAtLeast(new int[]{hi,hi,lo},2,hi));
        assertEquals(2, MaximumAverageWindow.countAtLeast(new int[]{lo,lo,hi},2,lo));
    }

    @Test void randomIndependentBigIntegerWindowsAndThresholds() {
        Random random = new Random(10003);
        for (int trial = 0; trial < 3500; trial++) {
            int n = 1 + random.nextInt(20), width = 1 + random.nextInt(n);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = trial % 3 == 0 ? random.nextInt() : random.nextInt(31)-15;
            int[] before = values.clone();
            int threshold = random.nextInt();
            BigInteger best = null, required = BigInteger.valueOf(width).multiply(BigInteger.valueOf(threshold));
            int bestStart = -1, count = 0;
            for (int start = 0; start <= n-width; start++) {
                BigInteger sum = BigInteger.ZERO;
                for (int j = start; j < start+width; j++) sum = sum.add(BigInteger.valueOf(values[j]));
                if (best == null || sum.compareTo(best) > 0) { best=sum; bestStart=start; }
                if (sum.compareTo(required) >= 0) count++;
            }
            var expected = new MaximumAverageWindow.MeanRange(bestStart,bestStart+width,best.longValueExact());
            assertEquals(expected, MaximumAverageWindow.maximum(values,width).orElseThrow());
            assertEquals(expected, MaximumAverageWindow.recomputedMaximum(values,width).orElseThrow());
            assertEquals(expected, MaximumAverageWindow.prefixMaximum(values,width).orElseThrow());
            assertEquals(count, MaximumAverageWindow.countAtLeast(values,width,threshold));
            assertArrayEquals(before,values);
        }
    }

    @Test void centeredDivisionUsesLongWidthDetachedOutputAndSignedTruncation() {
        int[] values = {-2,-2,-1};
        int[] a = MaximumAverageWindow.centeredTruncated(values,1);
        assertArrayEquals(new int[]{-1,-1,-1},a);
        a[0]=99; assertArrayEquals(new int[]{-2,-2,-1},values);
        assertArrayEquals(new int[]{-2,-2,-1},MaximumAverageWindow.centeredTruncated(values,0));
        assertArrayEquals(new int[]{-1,-1,-1},MaximumAverageWindow.centeredTruncated(values,Integer.MAX_VALUE));
        assertArrayEquals(new int[0],MaximumAverageWindow.centeredTruncated(new int[0],0));
        assertThrows(NullPointerException.class, () -> MaximumAverageWindow.centeredTruncated(null,0));
        assertThrows(IllegalArgumentException.class, () -> MaximumAverageWindow.centeredTruncated(values,-1));
        assertEquals(0,MaximumAverageWindow.countAtLeast(values,4,0));
        assertThrows(IllegalArgumentException.class, () -> MaximumAverageWindow.countAtLeast(values,0,0));
    }

    @Test void largeSumsRetainExactSelectionBeforeFloatingPresentation() {
        int[] a = new int[100000]; Arrays.fill(a,Integer.MAX_VALUE);
        var x = MaximumAverageWindow.maximum(a,a.length).orElseThrow();
        assertEquals((long)a.length*Integer.MAX_VALUE,x.sum());
        assertEquals((double)Integer.MAX_VALUE,x.asDouble());
        assertEquals(Integer.MAX_VALUE,MaximumAverageWindow.centeredTruncated(a,49999)[49999]);
    }
}
