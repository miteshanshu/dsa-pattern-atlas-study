package atlas.searching;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class IterativeBinarySearchTest {
    @Test void everyShortSortedRangeMatchesLinearOracleAndStateTransitions() {
        int cases = 0;
        for (int n = 0; n <= 7; n++) {
            for (int mask = 0; mask < (int) Math.pow(3, n); mask++) {
                int[] a = new int[n]; int m = mask;
                for (int i = 0; i < n; i++) { a[i] = m % 3 - 1; m /= 3; }
                Arrays.sort(a); int[] before = a.clone();
                for (int from = 0; from <= n; from++) for (int to = from; to <= n; to++) {
                    for (int target = -2; target <= 2; target++) {
                        boolean exists = false;
                        for (int i = from; i < to; i++) if (a[i] == target) exists = true;
                        int c = IterativeBinarySearch.closed(a, from, to, target);
                        int h = IterativeBinarySearch.halfOpen(a, from, to, target);
                        for (int answer : new int[]{c, h}) {
                            assertEquals(exists, answer >= 0);
                            if (answer >= 0) { assertTrue(answer >= from && answer < to); assertEquals(target, a[answer]); }
                        }
                        assertEquals(c, IterativeBinarySearch.checked(a, from, to, target));
                        var trace = IterativeBinarySearch.inspect(a, from, to, target);
                        assertEquals(c, trace.index()); int low = from, high = to - 1;
                        for (var step : trace.steps()) {
                            assertEquals(low, step.low()); assertEquals(high, step.high());
                            assertEquals(low + (high - low) / 2, step.middle());
                            assertEquals(a[step.middle()], step.value());
                            if (step.value() == target) {
                                assertEquals(IterativeBinarySearch.Decision.FOUND, step.decision());
                                assertEquals(low, step.nextLow()); assertEquals(high, step.nextHigh());
                            } else {
                                if (step.value() < target) { assertEquals(IterativeBinarySearch.Decision.RIGHT, step.decision()); low = step.middle() + 1; }
                                else { assertEquals(IterativeBinarySearch.Decision.LEFT, step.decision()); high = step.middle() - 1; }
                                assertEquals(low, step.nextLow()); assertEquals(high, step.nextHigh());
                                for (int i = from; i < to; i++) if (a[i] == target) assertTrue(i >= low && i <= high);
                            }
                        }
                        if (c < 0) assertTrue(low > high);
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

    @Test void rangeIsolationAndExactMissTrace() {
        int[] a = {99, -8, -3, 0, 5, 12, -99};
        assertEquals(5, IterativeBinarySearch.checked(a, 1, 6, 12));
        assertEquals(-1, IterativeBinarySearch.closed(a, 1, 6, 99));
        assertEquals(-1, IterativeBinarySearch.halfOpen(a, 1, 6, -99));
        assertEquals(new IterativeBinarySearch.Trace(-1, List.of(
                new IterativeBinarySearch.Step(1, 5, 3, 0, IterativeBinarySearch.Decision.RIGHT, 4, 5),
                new IterativeBinarySearch.Step(4, 5, 4, 5, IterativeBinarySearch.Decision.LEFT, 4, 3))),
                IterativeBinarySearch.inspect(a, 1, 6, 4));
        assertThrows(IllegalArgumentException.class, () -> IterativeBinarySearch.checked(a, 0, 7, 0));
        assertEquals(-1, IterativeBinarySearch.checked(a, 0, 0, 99));
        assertEquals(-1, IterativeBinarySearch.checked(a, 7, 7, -99));
    }

    @Test void validationExtremeValuesAndSnapshotOwnership() {
        for (int method = 0; method < 4; method++) {
            final int choice = method;
            assertThrows(NullPointerException.class, () -> invoke(choice, null, 0, 0));
            for (int[] bounds : new int[][]{{-1,0},{0,3},{2,1},{3,3}})
                assertThrows(IndexOutOfBoundsException.class, () -> invoke(choice, new int[2], bounds[0], bounds[1]));
        }
        int[] extremes = {Integer.MIN_VALUE, 0, Integer.MAX_VALUE};
        assertEquals(0, IterativeBinarySearch.closed(extremes, 0, 3, Integer.MIN_VALUE));
        assertEquals(2, IterativeBinarySearch.halfOpen(extremes, 0, 3, Integer.MAX_VALUE));
        List<IterativeBinarySearch.Step> mutable = new ArrayList<>();
        var trace = new IterativeBinarySearch.Trace(-1, mutable); mutable.add(new IterativeBinarySearch.Step(0,0,0,3,IterativeBinarySearch.Decision.FOUND,0,0));
        assertTrue(trace.steps().isEmpty());
        assertThrows(UnsupportedOperationException.class, () -> trace.steps().clear());
        var observed = IterativeBinarySearch.inspect(extremes, 0, 3, 0); extremes[1] = 90;
        assertEquals(0, observed.steps().get(0).value());
        int low = 1_500_000_000, high = 2_000_000_000;
        assertEquals(1_750_000_000, low + (high - low) / 2);
        assertTrue((low + high) / 2 < 0);
    }
    private void invoke(int method, int[] a, int from, int to) {
        switch (method) {
            case 0 -> IterativeBinarySearch.closed(a, from, to, 0);
            case 1 -> IterativeBinarySearch.halfOpen(a, from, to, 0);
            case 2 -> IterativeBinarySearch.checked(a, from, to, 0);
            default -> IterativeBinarySearch.inspect(a, from, to, 0);
        }
    }
}
