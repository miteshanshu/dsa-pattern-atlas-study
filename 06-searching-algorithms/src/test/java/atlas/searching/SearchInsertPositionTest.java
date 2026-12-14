package atlas.searching;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

final class SearchInsertPositionTest {
    @Test void everySmallArrayEveryRangeAndThresholdMatchesIndependentCount() {
        for (int n = 0; n <= 6; n++) {
            int configurations = (int) Math.pow(3, n);
            for (int code = 0; code < configurations; code++) {
                int[] a = new int[n]; int encoded = code;
                for (int i = 0; i < n; i++) { a[i] = encoded % 3 - 1; encoded /= 3; }
                Arrays.sort(a); int[] untouched = a.clone();
                for (int from = 0; from <= n; from++) for (int to = from; to <= n; to++) {
                    for (long target : new long[]{Long.MIN_VALUE, -2, -1, 0, 1, 2, Long.MAX_VALUE}) {
                        int expected = from;
                        for (int i = from; i < to; i++) if (a[i] < target) expected++;
                        assertEquals(expected, SearchInsertPosition.position(a, from, to, target));
                        assertEquals(expected, SearchInsertPosition.recursive(a, from, to, target));
                        assertEquals(expected, SearchInsertPosition.linear(a, from, to, target));
                        assertEquals(expected, SearchInsertPosition.checked(a, from, to, target));
                    }
                }
                for (int target = -2; target <= 2; target++) {
                    int[] expected = Arrays.copyOf(a, n + 1); expected[n] = target; Arrays.sort(expected);
                    int[] actual = SearchInsertPosition.insertCopy(a, target);
                    assertArrayEquals(expected, actual); assertNotSame(a, actual);
                    actual[0] = 99; assertArrayEquals(untouched, a);
                }
            }
        }
    }
    @Test void traceHasPartitionShrinkAndOwnedSteps() {
        int[] a = {Integer.MIN_VALUE, 2, 2, 2, Integer.MAX_VALUE};
        for (long target : new long[]{Long.MIN_VALUE, Integer.MIN_VALUE, 2, 3, Integer.MAX_VALUE, Long.MAX_VALUE}) {
            var trace = SearchInsertPosition.inspect(a, 0, a.length, target);
            int low = 0, high = a.length;
            for (var step : trace.steps()) {
                assertEquals(low, step.low()); assertEquals(high, step.high());
                assertTrue(step.middle() >= low && step.middle() < high);
                for (int i = 0; i < low; i++) assertTrue(a[i] < target);
                for (int i = high; i < a.length; i++) assertTrue(a[i] >= target);
                int oldWidth = high - low;
                if (step.beforeTarget()) low = step.middle() + 1; else high = step.middle();
                assertTrue(high - low < oldWidth);
            }
            assertEquals(low, high); assertEquals(low, trace.position());
            assertThrows(UnsupportedOperationException.class, () -> trace.steps().clear());
        }
    }
    @Test void rejectsMalformedInputsAndChecksOnlySelectedOrder() {
        assertThrows(NullPointerException.class, () -> SearchInsertPosition.position(null,0,0,1));
        assertThrows(NullPointerException.class, () -> SearchInsertPosition.insertCopy(null,1));
        int[] a = {9, 1, 2, -9};
        assertEquals(2, SearchInsertPosition.checked(a,1,3,2));
        assertThrows(IllegalArgumentException.class, () -> SearchInsertPosition.checked(a,0,4,2));
        for (int[] range : new int[][]{{-1,0},{2,1},{0,5}}) {
            assertThrows(IndexOutOfBoundsException.class, () -> SearchInsertPosition.position(a,range[0],range[1],0));
            assertThrows(IndexOutOfBoundsException.class, () -> SearchInsertPosition.recursive(a,range[0],range[1],0));
        }
        int[] large = new int[1000000]; Arrays.fill(large,4);
        assertTrue(SearchInsertPosition.inspect(large,0,large.length,4).steps().size() <= 20);
        assertEquals(0,SearchInsertPosition.position(large,0,large.length,4));
        assertEquals(large.length,SearchInsertPosition.position(large,0,large.length,5));
    }
}
