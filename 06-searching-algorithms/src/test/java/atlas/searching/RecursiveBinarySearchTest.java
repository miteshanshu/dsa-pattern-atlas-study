package atlas.searching;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class RecursiveBinarySearchTest {
    @Test void allShortSortedSelectedRangesMatchIndependentLinearOracle() {
        int cases = 0;
        for (int n = 0; n <= 7; n++) {
            int arrays = 1; for (int i = 0; i < n; i++) arrays *= 3;
            for (int mask = 0; mask < arrays; mask++) {
                int[] a = new int[n]; int m = mask;
                for (int i = 0; i < n; i++) { a[i] = m % 3 - 1; m /= 3; }
                Arrays.sort(a); int[] before = a.clone();
                for (int from = 0; from <= n; from++) for (int to = from; to <= n; to++) {
                    for (int target = -2; target <= 2; target++) {
                        boolean exists = false;
                        for (int i = from; i < to; i++) if (a[i] == target) exists = true;
                        int closed = RecursiveBinarySearch.closed(a, from, to, target);
                        int half = RecursiveBinarySearch.halfOpen(a, from, to, target);
                        for (int answer : new int[]{closed, half}) {
                            assertEquals(exists, answer >= 0);
                            if (answer >= 0) { assertTrue(answer >= from && answer < to); assertEquals(target, a[answer]); }
                        }
                        assertEquals(closed, RecursiveBinarySearch.checked(a, from, to, target));
                        var trace = RecursiveBinarySearch.inspect(a, from, to, target);
                        assertEquals(closed, trace.index()); int low = from, high = to - 1, depth = 1;
                        for (var s : trace.steps()) {
                            assertEquals(low, s.low()); assertEquals(high, s.high());
                            assertEquals(depth++, s.depth());
                            assertEquals(low + (high - low) / 2, s.middle()); assertEquals(a[s.middle()], s.value());
                            if (s.value() == target) assertEquals(RecursiveBinarySearch.Branch.FOUND, s.branch());
                            else {
                                int oldLength = high - low + 1;
                                if (s.value() < target) { assertEquals(RecursiveBinarySearch.Branch.RIGHT, s.branch()); low = s.middle() + 1; }
                                else { assertEquals(RecursiveBinarySearch.Branch.LEFT, s.branch()); high = s.middle() - 1; }
                                assertTrue(high - low + 1 <= oldLength / 2);
                                for (int i = from; i < to; i++) if (a[i] == target) assertTrue(i >= low && i <= high);
                            }
                        }
                        if (!exists) assertTrue(low > high);
                        assertEquals(exists ? 0 : 1, trace.emptyCalls());
                        assertEquals(trace.steps().size() + (exists ? 0 : 1), trace.helperCalls());
                        int length = to - from;
                        assertTrue(trace.steps().size() <= (length == 0 ? 0 : 32 - Integer.numberOfLeadingZeros(length)));
                        cases++;
                    }
                }
                assertArrayEquals(before, a);
            }
        }
        assertEquals(528980, cases);
    }
    @Test void exactUnwindingTraceEmptyBaseAndRangeIsolation() {
        int[] a = {99, -8, -3, 0, 5, 12, -99};
        assertEquals(5, RecursiveBinarySearch.checked(a, 1, 6, 12));
        assertEquals(-1, RecursiveBinarySearch.closed(a, 1, 6, 99));
        assertEquals(-1, RecursiveBinarySearch.halfOpen(a, 1, 6, -99));
        assertEquals(new RecursiveBinarySearch.Trace(-1, List.of(
                new RecursiveBinarySearch.Step(1, 5, 3, 0, 1, RecursiveBinarySearch.Branch.RIGHT),
                new RecursiveBinarySearch.Step(4, 5, 4, 5, 2, RecursiveBinarySearch.Branch.LEFT)), 1),
                RecursiveBinarySearch.inspect(a, 1, 6, 4));
        var empty = RecursiveBinarySearch.inspect(a, 2, 2, 99);
        assertEquals(-1, empty.index()); assertTrue(empty.steps().isEmpty()); assertEquals(1, empty.helperCalls());
        assertEquals(-1, RecursiveBinarySearch.closed(a, 7, 7, 0));
        assertEquals(-1, RecursiveBinarySearch.halfOpen(a, 0, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> RecursiveBinarySearch.checked(a, 0, 7, 0));
    }
    @Test void contractsExtremeValuesAndOwnedDiagnosticSnapshots() {
        for (int method = 0; method < 4; method++) {
            final int choice = method;
            assertThrows(NullPointerException.class, () -> invoke(choice, null, 0, 0));
            for (int[] bounds : new int[][]{{-1,0},{0,3},{2,1},{3,3}})
                assertThrows(IndexOutOfBoundsException.class, () -> invoke(choice, new int[2], bounds[0], bounds[1]));
        }
        int[] a = {Integer.MIN_VALUE, 0, Integer.MAX_VALUE};
        assertEquals(0, RecursiveBinarySearch.closed(a, 0, 3, Integer.MIN_VALUE));
        assertEquals(2, RecursiveBinarySearch.halfOpen(a, 0, 3, Integer.MAX_VALUE));
        List<RecursiveBinarySearch.Step> mutable = new ArrayList<>();
        var trace = new RecursiveBinarySearch.Trace(-1, mutable, 1);
        mutable.add(new RecursiveBinarySearch.Step(0,0,0,3,1,RecursiveBinarySearch.Branch.FOUND));
        assertTrue(trace.steps().isEmpty()); assertThrows(UnsupportedOperationException.class, () -> trace.steps().clear());
        var observed = RecursiveBinarySearch.inspect(a, 0, 3, 0); a[1] = 80;
        assertEquals(0, observed.steps().get(0).value());
        int low = 1_500_000_000, high = 2_000_000_000;
        assertEquals(1_750_000_000, low + (high - low) / 2); assertTrue((low + high) / 2 < 0);
    }
    @Test void maximumProbeAndEmptyFrameCountsAreActuallyAttained() {
        for (int n = 1; n <= 1024; n++) {
            int[] a = new int[n]; for (int i = 0; i < n; i++) a[i] = 2 * i;
            var trace = RecursiveBinarySearch.inspect(a, 0, n, 2 * n);
            int probes = 32 - Integer.numberOfLeadingZeros(n);
            assertEquals(probes, trace.steps().size()); assertEquals(probes + 1, trace.helperCalls());
            assertEquals(-1, trace.index());
        }
        int[] large = new int[1_000_000]; for (int i = 0; i < large.length; i++) large[i] = i;
        assertEquals(999_999, RecursiveBinarySearch.closed(large, 0, large.length, 999_999));
        assertEquals(-1, RecursiveBinarySearch.halfOpen(large, 0, large.length, 1_000_000));
    }
    private void invoke(int method, int[] a, int from, int to) {
        switch (method) {
            case 0 -> RecursiveBinarySearch.closed(a, from, to, 0);
            case 1 -> RecursiveBinarySearch.halfOpen(a, from, to, 0);
            case 2 -> RecursiveBinarySearch.checked(a, from, to, 0);
            default -> RecursiveBinarySearch.inspect(a, from, to, 0);
        }
    }
}
