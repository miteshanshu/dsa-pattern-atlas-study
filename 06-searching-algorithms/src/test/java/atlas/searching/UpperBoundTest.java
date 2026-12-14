package atlas.searching;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class UpperBoundTest {
    @Test void everySmallSortedArraySubrangeAndThresholdMatchesIndependentCounts() {
        for (int n = 0; n <= 7; n++) enumerate(new int[n], 0, -2);
    }
    private void enumerate(int[] a, int position, int least) {
        if (position < a.length) {
            for (int value = least; value <= 2; value++) {
                a[position] = value;
                enumerate(a, position + 1, value);
            }
            return;
        }
        int[] before = a.clone();
        long[] targets = {Long.MIN_VALUE,Integer.MIN_VALUE,-3,-2,-1,0,1,2,3,Integer.MAX_VALUE,Long.MAX_VALUE};
        for (int from = 0; from <= a.length; from++) {
            for (int to = from; to <= a.length; to++) {
                for (long target : targets) {
                    int expected = from;
                    for (int i = from; i < to; i++) if (a[i] <= target) expected++;
                    assertEquals(expected, UpperBound.iterative(a, from, to, target));
                    assertEquals(expected, UpperBound.recursive(a, from, to, target));
                    assertEquals(expected, UpperBound.linear(a, from, to, target));
                    assertEquals(expected, UpperBound.checked(a, from, to, target));
                    verifyTrace(a, from, to, target, expected);
                }
            }
        }
        assertArrayEquals(before, a);
    }
    private void verifyTrace(int[] a, int from, int to, long target, int expected) {
        UpperBound.Trace trace = UpperBound.inspect(a, from, to, target);
        assertEquals(expected, trace.index());
        int low = from, high = to;
        for (UpperBound.Step step : trace.steps()) {
            assertEquals(low, step.low()); assertEquals(high, step.high());
            assertTrue(low <= step.middle() && step.middle() < high);
            for (int i = from; i < low; i++) assertTrue(a[i] <= target);
            for (int i = high; i < to; i++) assertTrue(a[i] > target);
            assertEquals(a[step.middle()] > target, step.greater());
            int old = high - low;
            if (step.greater()) high = step.middle(); else low = step.middle() + 1;
            assertTrue(high - low < old);
        }
        assertEquals(low, high); assertEquals(expected, low);
        int length = to - from;
        int maxSteps = length == 0 ? 0 : 32 - Integer.numberOfLeadingZeros(length);
        assertTrue(trace.steps().size() <= maxSteps);
    }
    @Test void extremesDoNotNeedTargetPlusOneAndEmptySentinelIsNotRead() {
        int[] a = {Integer.MIN_VALUE,Integer.MIN_VALUE,0,Integer.MAX_VALUE,Integer.MAX_VALUE};
        assertEquals(2, UpperBound.iterative(a,0,5,Integer.MIN_VALUE));
        assertEquals(5, UpperBound.iterative(a,0,5,Integer.MAX_VALUE));
        assertEquals(0, UpperBound.iterative(a,0,5,Long.MIN_VALUE));
        assertEquals(5, UpperBound.iterative(a,0,5,Long.MAX_VALUE));
        assertEquals(3, UpperBound.iterative(a,3,3,0));
        assertEquals(0, UpperBound.recursive(new int[0],0,0,0));
        int[] large = new int[1000000];Arrays.fill(large,7);
        assertEquals(1000000, UpperBound.recursive(large,0,large.length,7));
        assertEquals(0, UpperBound.iterative(large,0,large.length,6));
    }
    @Test void selectedRangeValidationAndTraceOwnershipAreExplicit() {
        assertThrows(NullPointerException.class,()->UpperBound.iterative(null,0,0,0));
        assertThrows(IndexOutOfBoundsException.class,()->UpperBound.iterative(new int[2],-1,2,0));
        assertThrows(IndexOutOfBoundsException.class,()->UpperBound.recursive(new int[2],2,1,0));
        assertThrows(IndexOutOfBoundsException.class,()->UpperBound.linear(new int[2],0,3,0));
        assertThrows(IndexOutOfBoundsException.class,()->UpperBound.checked(new int[2],3,3,0));
        assertThrows(IllegalArgumentException.class,()->UpperBound.checked(new int[]{2,1},0,2,0));
        assertEquals(3,UpperBound.checked(new int[]{99,1,2,-99},1,3,2));
        List<UpperBound.Step> source = new ArrayList<>();
        source.add(new UpperBound.Step(0,1,0,true));
        UpperBound.Trace trace = new UpperBound.Trace(0,source);source.clear();
        assertEquals(1,trace.steps().size());
        assertThrows(UnsupportedOperationException.class,()->trace.steps().clear());
        assertThrows(NullPointerException.class,()->new UpperBound.Trace(0,null));
    }
}
