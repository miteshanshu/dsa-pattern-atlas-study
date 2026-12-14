package atlas.searching;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.ArrayList;

class RotatedSearchTest {
    private static int[] rotate(int[] sorted, int offset) {
        int[] result = new int[sorted.length];
        for (int i = 0; i < sorted.length; i++) result[i] = sorted[(i + offset) % sorted.length];
        return result;
    }
    private static int probes(int n) {
        int count = 0;
        while (n > 0) { count++; n /= 2; }
        return count;
    }
    private static void trace(int[] values, int target, RotatedSearch.Trace trace) {
        int low = 0, high = values.length - 1;
        for (RotatedSearch.Step step : trace.steps()) {
            assertEquals(low, step.low()); assertEquals(high, step.high());
            assertEquals(low + (high - low) / 2, step.mid());
            assertEquals(values[step.mid()], step.value());
            if (step.decision().equals("found")) {
                assertEquals(target, step.value()); assertEquals(step.mid(), trace.index());
                assertEquals(low, step.nextLow()); assertEquals(high, step.nextHigh());
                return;
            }
            assertTrue(step.nextLow() > low || step.nextHigh() < high);
            assertTrue(step.nextHigh() - step.nextLow() < high - low);
            assertTrue(step.nextLow() >= low && step.nextHigh() <= high);
            for (int i = low; i <= high; i++) if (values[i] == target)
                assertTrue(i >= step.nextLow() && i <= step.nextHigh());
            low = step.nextLow(); high = step.nextHigh();
        }
        assertTrue(low > high); assertEquals(-1, trace.index());
    }

    @Test void everySmallDistinctSubsetRotationTargetAndTrace() {
        for (int mask = 0; mask < (1 << 9); mask++) {
            int[] sorted = new int[Integer.bitCount(mask)]; int at = 0;
            for (int j = 0; j < 9; j++) if ((mask & (1 << j)) != 0) sorted[at++] = (j - 4) * 2;
            for (int offset = 0; offset < Math.max(1, sorted.length); offset++) {
                int[] values = rotate(sorted, offset), before = values.clone();
                for (int target = -10; target <= 10; target++) {
                    int expected = RotatedSearch.linear(values, target);
                    assertEquals(expected, RotatedSearch.distinct(values, target));
                    assertEquals(expected, RotatedSearch.checkedDistinct(values, target));
                    assertEquals(expected, RotatedSearch.viaPivot(values, target));
                    RotatedSearch.Trace result = RotatedSearch.inspect(values, target);
                    assertEquals(expected, result.index()); trace(values, target, result);
                    assertTrue(result.steps().size() <= probes(values.length));
                }
                assertArrayEquals(before, values);
            }
        }
    }

    private static void duplicateArrays(int[] a, int at, int minimum) {
        if (at < a.length) {
            for (int value = minimum; value <= 2; value++) { a[at] = value; duplicateArrays(a, at + 1, value); }
            return;
        }
        for (int offset = 0; offset < Math.max(1, a.length); offset++) {
            int[] values = rotate(a, offset), before = values.clone();
            for (int target = -1; target <= 3; target++) {
                int expected = RotatedSearch.linear(values, target);
                int answer = RotatedSearch.withDuplicates(values, target);
                assertEquals(expected >= 0, answer >= 0);
                assertEquals(expected >= 0, RotatedSearch.checkedDuplicates(values, target) >= 0);
                if (answer >= 0) assertEquals(target, values[answer]);
            }
            assertArrayEquals(before, values);
        }
    }
    @Test void everySmallNondecreasingMultisetAndRotation() {
        for (int n = 0; n <= 9; n++) duplicateArrays(new int[n], 0, 0);
        int[] hidden = new int[100000]; Arrays.fill(hidden, 1); hidden[73451] = 0;
        assertEquals(73451, RotatedSearch.checkedDuplicates(hidden, 0));
        assertEquals(-1, RotatedSearch.withDuplicates(hidden, 2));
    }

    @Test void certifiesStructureNotJustOneInternalDrop() {
        assertThrows(NullPointerException.class, () -> RotatedSearch.distinct(null, 0));
        assertThrows(NullPointerException.class, () -> RotatedSearch.viaPivot(null, 0));
        assertThrows(NullPointerException.class, () -> RotatedSearch.withDuplicates(null, 0));
        assertThrows(IllegalArgumentException.class, () -> RotatedSearch.checkedDistinct(new int[]{2, 1, 3}, 1));
        assertThrows(IllegalArgumentException.class, () -> RotatedSearch.checkedDistinct(new int[]{1, 1}, 1));
        assertThrows(IllegalArgumentException.class, () -> RotatedSearch.checkedDistinct(new int[]{2, 1, 2}, 1));
        assertThrows(IllegalArgumentException.class, () -> RotatedSearch.checkedDuplicates(new int[]{2, 1, 3}, 1));
        assertEquals(0, RotatedSearch.checkedDuplicates(new int[]{1, 1}, 1));
        int[] extremes = {0, Integer.MAX_VALUE, Integer.MIN_VALUE, -1};
        assertEquals(2, RotatedSearch.checkedDistinct(extremes, Integer.MIN_VALUE));
        assertEquals(1, RotatedSearch.viaPivot(extremes, Integer.MAX_VALUE));
        assertEquals(-1, RotatedSearch.distinct(extremes, 1));
    }

    @Test void snapshotsAndLargeIterativeShape() {
        int[] values = {4, 5, 6, 7, 0, 1, 2};
        RotatedSearch.Trace saved = RotatedSearch.inspect(values, 0);
        assertEquals(4, saved.index()); assertEquals(3, saved.steps().size());
        assertThrows(UnsupportedOperationException.class, () -> saved.steps().clear());
        var mutable = new ArrayList<RotatedSearch.Step>(saved.steps());
        var copied = new RotatedSearch.Trace(4, mutable); mutable.clear();
        assertEquals(3, copied.steps().size());
        values[3] = 999; assertEquals(7, saved.steps().get(0).value());
        int n = 100000, offset = 73451; int[] big = new int[n];
        for (int i = 0; i < n; i++) big[i] = (i + offset) % n;
        for (int target : new int[]{-1, 0, 1, 73450, 73451, 99999, 100000}) {
            assertEquals(RotatedSearch.linear(big, target), RotatedSearch.checkedDistinct(big, target));
            assertEquals(RotatedSearch.linear(big, target), RotatedSearch.viaPivot(big, target));
            assertTrue(RotatedSearch.inspect(big, target).steps().size() <= probes(n));
        }
    }
}
