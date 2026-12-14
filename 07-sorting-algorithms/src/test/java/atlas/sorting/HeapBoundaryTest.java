package atlas.sorting;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class HeapBoundaryTest {
    @Test void exhaustiveRangesMatchIndependentLibrarySort() {
        for (int n = 0; n <= 8; n++) {
            int count = (int) Math.pow(3, n);
            for (int code = 0; code < count; code++) {
                int[] source = new int[n]; int x = code;
                for (int i = 0; i < n; i++) { source[i] = x % 3 - 1; x /= 3; }
                for (int lo = 0; lo <= n; lo++) for (int hi = lo; hi <= n; hi++) {
                    int[] got = source.clone(), expected = source.clone();
                    Arrays.sort(expected, lo, hi); HeapBoundary.sortRange(got, lo, hi);
                    assertArrayEquals(expected, got);
                }
            }
        }
    }
    @Test void traceProvesHeapSuffixAndPermutationAfterEveryExtraction() {
        Random r = new Random(706);
        for (int repeat = 0; repeat < 3000; repeat++) {
            int[] input = r.ints(r.nextInt(65), -20, 21).toArray(), sorted = input.clone();
            Arrays.sort(sorted); HeapBoundary.Trace t = HeapBoundary.trace(input);
            int previous = sorted.length;
            for (HeapBoundary.Frame f : t.frames()) {
                int[] a = f.values().stream().mapToInt(Integer::intValue).toArray();
                assertTrue(f.active() <= previous); previous = f.active();
                for (int child = 1; child < f.active(); child++) assertTrue(a[(child - 1) / 2] >= a[child]);
                for (int i = f.active(); i + 1 < a.length; i++) assertTrue(a[i] <= a[i + 1]);
                for (int i = 0; i < f.active(); i++) for (int j = f.active(); j < a.length; j++) assertTrue(a[i] <= a[j]);
                Arrays.sort(a); assertArrayEquals(sorted, a);
                assertThrows(UnsupportedOperationException.class, () -> f.values().add(1));
            }
            assertArrayEquals(sorted, input);
            assertThrows(UnsupportedOperationException.class, () -> t.frames().clear());
            Arrays.fill(input, 123456); // retained snapshots must remain detached
            for (HeapBoundary.Frame f : t.frames()) assertFalse(f.values().contains(123456));
        }
    }
    @Test void linearConstructionBoundAndEarlyEqualStopAreMeasured() {
        Random r = new Random(1706);
        for (int n : new int[]{0, 1, 2, 3, 7, 31, 100, 1024, 100003}) {
            int[] a = r.ints(n).toArray(); HeapBoundary.Work w = HeapBoundary.sort(a);
            assertTrue(w.buildComparisons() <= 2L * n); assertTrue(w.buildSwaps() <= n);
            long levels = n <= 1 ? 0 : 32 - Integer.numberOfLeadingZeros(n);
            assertTrue(w.drainComparisons() <= 2L * n * levels);
            int[] equal = new int[n]; HeapBoundary.Work e = HeapBoundary.sort(equal);
            assertEquals(0, e.buildSwaps());
            assertTrue(e.drainComparisons() <= 2L * n);
            assertEquals(Math.max(0, n - 1), e.drainSwaps());
        }
    }
    @Test void contractsRejectBeforeWritingAndExtremesWork() {
        int[] a = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, Integer.MAX_VALUE};
        int[] before = a.clone();
        for (int[] range : new int[][]{{-1, 2}, {3, 2}, {0, 6}}) {
            assertThrows(IllegalArgumentException.class, () -> HeapBoundary.sortRange(a, range[0], range[1]));
            assertArrayEquals(before, a);
        }
        assertThrows(NullPointerException.class, () -> HeapBoundary.sort(null));
        assertThrows(IllegalArgumentException.class, () -> HeapBoundary.trace(new int[65]));
        Arrays.sort(before); HeapBoundary.sort(a); assertArrayEquals(before, a);
    }
    @Test void mixedOwnedFrontierOperationsMatchTreeMapMultiset() {
        for (ExtremumFrontier.Order order : ExtremumFrontier.Order.values()) {
            int[] initial = {7, -2, Integer.MIN_VALUE, Integer.MAX_VALUE, 7};
            ExtremumFrontier q = new ExtremumFrontier(initial, order);
            TreeMap<Integer, Integer> ref = new TreeMap<>(); for (int x : initial) ref.merge(x, 1, Integer::sum);
            Arrays.fill(initial, 999); Random r = new Random(7062); int count = 5;
            for (int i = 0; i < 100000; i++) {
                if (ref.isEmpty() || r.nextInt(3) != 0) {
                    int x = r.nextInt(); q.offer(x); ref.merge(x, 1, Integer::sum); count++;
                } else {
                    int x = order == ExtremumFrontier.Order.MIN ? ref.firstKey() : ref.lastKey();
                    assertEquals(x, q.peek()); assertEquals(x, q.poll());
                    ref.compute(x, (key, times) -> times == 1 ? null : times - 1); count--;
                }
                assertEquals(count, q.size());
                if (i % 1000 == 0) {
                    int[] snap = q.snapshot();
                    for (int child = 1; child < snap.length; child++)
                        assertTrue(order == ExtremumFrontier.Order.MIN ? snap[(child-1)/2] <= snap[child] : snap[(child-1)/2] >= snap[child]);
                    Arrays.fill(snap, 999);
                }
            }
            while (!ref.isEmpty()) {
                int x = order == ExtremumFrontier.Order.MIN ? ref.firstKey() : ref.lastKey();
                assertEquals(x, q.poll()); ref.compute(x, (key, times) -> times == 1 ? null : times - 1);
            }
            assertEquals(0, q.size()); assertThrows(NoSuchElementException.class, q::poll);
            assertThrows(NoSuchElementException.class, q::peek);
        }
        assertThrows(NullPointerException.class, () -> new ExtremumFrontier(null, ExtremumFrontier.Order.MIN));
        assertThrows(NullPointerException.class, () -> new ExtremumFrontier(new int[0], null));
    }
}
