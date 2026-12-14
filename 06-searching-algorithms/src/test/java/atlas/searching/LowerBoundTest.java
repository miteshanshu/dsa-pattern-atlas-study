package atlas.searching;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LowerBoundTest {
    @Test void everySmallArrayRangeTargetAgreesWithIndependentPrefixCount() {
        for (int length = 0; length <= 7; length++) {
            int variants = (int) Math.pow(4, length);
            for (int encoding = 0; encoding < variants; encoding++) {
                int[] a = new int[length]; int code = encoding;
                for (int i = 0; i < length; i++) { a[i] = code % 4 - 2; code /= 4; }
                Arrays.sort(a); int[] saved = a.clone();
                for (int from = 0; from <= length; from++) {
                    for (int to = from; to <= length; to++) {
                        for (int target = -3; target <= 2; target++) {
                            int expected = from;
                            for (int i = from; i < to; i++) if (a[i] < target) expected++;
                            assertEquals(expected, LowerBound.iterative(a, from, to, target));
                            assertEquals(expected, LowerBound.recursive(a, from, to, target));
                            assertEquals(expected, LowerBound.linear(a, from, to, target));
                            assertEquals(expected, LowerBound.checked(a, from, to, target));
                        }
                    }
                }
                assertArrayEquals(saved, a);
            }
        }
    }
    @Test void everySmallMonotonicPredicateAndItsProbeBound() {
        for (int length = 0; length <= 256; length++) {
            for (int boundary = 0; boundary <= length; boundary++) {
                int n = length, b = boundary;
                AtomicInteger calls = new AtomicInteger();
                assertEquals(b, LowerBound.firstTrue(0, n, i -> {
                    assertTrue(i >= 0 && i < n); calls.incrementAndGet(); return i >= b;
                }));
                assertTrue(calls.get() <= (n == 0 ? 0 : 32 - Integer.numberOfLeadingZeros(n)));
            }
        }
        for (int boundary : new int[]{0, 1, 1073741823, Integer.MAX_VALUE - 1, Integer.MAX_VALUE}) {
            AtomicInteger calls = new AtomicInteger();
            assertEquals(boundary, LowerBound.firstTrue(0, Integer.MAX_VALUE, i -> {
                assertTrue(i >= 0 && i < Integer.MAX_VALUE); calls.incrementAndGet(); return i >= boundary;
            }));
            assertTrue(calls.get() <= 31);
        }
    }
    @Test void traceProvesDiscardedPartitionsAndOwnsItsSteps() {
        int[] a = {1, 3, 3, 3, 8, 12};
        LowerBound.Trace t = LowerBound.inspect(a, 0, a.length, 3);
        assertEquals(1, t.index());
        assertEquals(List.of(new LowerBound.Step(0,6,3,true),
                new LowerBound.Step(0,3,1,true), new LowerBound.Step(0,1,0,false)), t.steps());
        for (int target : new int[]{Integer.MIN_VALUE, 0, 3, 4, 12, Integer.MAX_VALUE}) {
            int low = 0, high = a.length;
            LowerBound.Trace trace = LowerBound.inspect(a, low, high, target);
            for (LowerBound.Step step : trace.steps()) {
                assertEquals(low, step.low()); assertEquals(high, step.high());
                for (int i = 0; i < low; i++) assertTrue(a[i] < target);
                for (int i = high; i < a.length; i++) assertTrue(a[i] >= target);
                assertTrue(step.middle() >= low && step.middle() < high);
                int oldWidth = high - low;
                if (step.accepted()) high = step.middle(); else low = step.middle() + 1;
                assertTrue(high - low < oldWidth);
            }
            assertEquals(low, high); assertEquals(low, trace.index());
        }
        assertThrows(UnsupportedOperationException.class, () -> t.steps().clear());
        a[0] = 99; assertEquals(1, t.index());
    }
    @Test void validationCoordinatesAndExtremesStayExplicit() {
        int[] a = {99, Integer.MIN_VALUE, 0, 0, Integer.MAX_VALUE, -99};
        assertEquals(2, LowerBound.checked(a, 1, 5, 0));
        assertEquals(4, LowerBound.checked(a, 1, 5, Integer.MAX_VALUE));
        assertEquals(3, LowerBound.iterative(a, 3, 3, 1));
        assertThrows(IllegalArgumentException.class, () -> LowerBound.checked(a, 0, 6, 0));
        assertThrows(NullPointerException.class, () -> LowerBound.iterative(null, 0, 0, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> LowerBound.recursive(a, -1, 2, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> LowerBound.linear(a, 2, 1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> LowerBound.inspect(a, 0, 7, 0));
        assertThrows(NullPointerException.class, () -> LowerBound.firstTrue(0, 0, null));
        assertThrows(IllegalArgumentException.class, () -> LowerBound.firstTrue(-1, 0, i -> true));
        assertThrows(IllegalArgumentException.class, () -> LowerBound.firstTrue(2, 1, i -> true));
        assertEquals(Integer.MAX_VALUE, LowerBound.firstTrue(Integer.MAX_VALUE, Integer.MAX_VALUE,
                i -> { fail("empty range must not probe"); return true; }));
    }
}
