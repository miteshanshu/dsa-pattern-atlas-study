package atlas.searching;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PeakElementTest {
    private static List<Integer> peaks(int[] a) {
        List<Integer> out = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            boolean valid = true;
            if (i > 0 && a[i] <= a[i - 1]) valid = false;
            if (i + 1 < a.length && a[i] <= a[i + 1]) valid = false;
            if (valid) out.add(i);
        }
        return out;
    }
    private static void verify(int[] a) {
        int[] before = a.clone(); List<Integer> expected = peaks(a);
        assertEquals(expected.isEmpty() ? -1 : expected.get(0), PeakElement.linearIndex(a));
        for (int i = -1; i <= a.length; i++) assertEquals(expected.contains(i), PeakElement.isStrictPeak(a, i));
        boolean domain = true;
        for (int i = 1; i < a.length; i++) if (a[i] == a[i - 1]) domain = false;
        if (domain) {
            int found = PeakElement.index(a);
            assertEquals(found, PeakElement.checkedIndex(a));
            PeakElement.Trace trace = PeakElement.trace(a); assertEquals(found, trace.index());
            if (a.length == 0) assertEquals(-1, found); else assertTrue(expected.contains(found));
            int low = 0, high = a.length - 1;
            for (PeakElement.Step step : trace.steps()) {
                assertEquals(low, step.low()); assertEquals(high, step.high());
                assertTrue(low <= step.mid() && step.mid() < high);
                assertEquals(a[step.mid()], step.value()); assertEquals(a[step.mid() + 1], step.rightValue());
                boolean up = step.value() < step.rightValue();
                assertEquals(up ? step.mid() + 1 : low, step.nextLow());
                assertEquals(up ? high : step.mid(), step.nextHigh());
                assertTrue(step.nextHigh() - step.nextLow() < high - low);
                low = step.nextLow(); high = step.nextHigh();
                assertTrue(low == 0 || a[low - 1] < a[low]);
                assertTrue(high == a.length - 1 || a[high] > a[high + 1]);
                boolean retained = false;
                for (int p : expected) if (low <= p && p <= high) retained = true;
                assertTrue(retained);
            }
            if (a.length > 0) assertEquals(low, high);
            int bound = a.length <= 1 ? 0 : 32 - Integer.numberOfLeadingZeros(a.length - 1);
            assertTrue(trace.steps().size() <= bound);
        } else assertThrows(IllegalArgumentException.class, () -> PeakElement.checkedIndex(a));
        assertArrayEquals(before, a);
    }
    @Test void everyTernaryArrayUpToNineSeparatesStrictPeaksAndFastDomain() {
        for (int n = 0, count = 1; n <= 9; n++, count *= 3) {
            for (int mask = 0; mask < count; mask++) {
                int[] a = new int[n]; int code = mask;
                for (int i = 0; i < n; i++) { a[i] = code % 3 - 1; code /= 3; }
                verify(a);
            }
        }
    }
    @Test void seededFullIntegerArraysAndAlternatingExtremes() {
        Random random = new Random(611162852L);
        for (int trial = 0; trial < 3000; trial++) {
            int[] a = new int[random.nextInt(300)];
            for (int i = 0; i < a.length; i++) {
                do { a[i] = random.nextInt(); } while (i > 0 && a[i] == a[i - 1]);
            }
            verify(a);
        }
        verify(new int[]{Integer.MIN_VALUE});
        verify(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE});
        verify(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE});
    }
    @Test void risingFallingAndManyPeaksAtLargeLength() {
        for (int n : new int[]{1, 2, 3, 31, 32, 33, 1000, 100001}) {
            int[] up = new int[n], down = new int[n], saw = new int[n];
            for (int i = 0; i < n; i++) { up[i] = i; down[i] = -i; saw[i] = i % 2; }
            assertEquals(n - 1, PeakElement.index(up)); assertEquals(0, PeakElement.index(down));
            assertTrue(PeakElement.isStrictPeak(saw, PeakElement.index(saw)));
            int bound = n <= 1 ? 0 : 32 - Integer.numberOfLeadingZeros(n - 1);
            assertTrue(PeakElement.trace(up).steps().size() <= bound);
            assertTrue(PeakElement.trace(down).steps().size() <= bound);
        }
    }
    @Test void notTheGlobalMaximumOrFirstPeakAndNoMonotoneSlopePromise() {
        int[] a = {1, 9, 1, 2, 3, 2};
        assertEquals(1, PeakElement.linearIndex(a)); assertEquals(4, PeakElement.index(a));
        assertEquals(List.of(1, 4), peaks(a));
        assertEquals(-1, PeakElement.linearIndex(new int[]{1, 2, 2, 1}));
        assertEquals(0, PeakElement.linearIndex(new int[]{3, 1, 1, 2}));
        assertEquals(1, PeakElement.index(new int[]{1, 2, 2, 1}));
        assertFalse(PeakElement.isStrictPeak(new int[]{1, 2, 2, 1}, 1));
    }
    @Test void traceIsOwnedAndNullRejected() {
        assertThrows(NullPointerException.class, () -> PeakElement.index(null));
        assertThrows(NullPointerException.class, () -> PeakElement.trace(null));
        assertThrows(NullPointerException.class, () -> PeakElement.linearIndex(null));
        assertThrows(NullPointerException.class, () -> PeakElement.checkedIndex(null));
        assertThrows(NullPointerException.class, () -> PeakElement.isStrictPeak(null, 0));
        List<PeakElement.Step> source = new ArrayList<>(PeakElement.trace(new int[]{1,3,2}).steps());
        PeakElement.Trace trace = new PeakElement.Trace(1, source); source.clear();
        assertThrows(UnsupportedOperationException.class, () -> trace.steps().add(null));
        assertEquals(2, trace.steps().size());
        int[] input = {1,3,2}; PeakElement.Trace owned = PeakElement.trace(input);
        input[1] = 99; assertEquals(3, owned.steps().get(0).value());
        assertEquals(List.of(), PeakElement.trace(new int[]{}).steps());
    }
}
