package atlas.searching;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RotatedMinimumTest {
    private static int[] rotate(int[] input, int cut) {
        int[] out = new int[input.length];
        for (int i = 0; i < input.length; i++) out[i] = input[(i + cut) % input.length];
        return out;
    }
    private static int minimum(int[] input) {
        return Arrays.stream(input).min().orElseThrow();
    }
    private static void assertTrace(int[] input, RotatedMinimum.Trace trace) {
        int low = 0, high = input.length - 1;
        for (RotatedMinimum.Step step : trace.steps()) {
            assertEquals(low, step.low()); assertEquals(high, step.high());
            assertTrue(low <= step.mid() && step.mid() < high);
            assertEquals(input[step.mid()], step.middleValue());
            assertEquals(input[high], step.rightValue());
            assertTrue(step.nextLow() >= low && step.nextHigh() <= high);
            assertTrue(step.nextHigh() - step.nextLow() < high - low);
            low = step.nextLow(); high = step.nextHigh();
            assertEquals(minimum(input), minimum(Arrays.copyOfRange(input, low, high + 1)));
        }
        assertEquals(low, high); assertEquals(low, trace.index());
    }

    @Test void exhaustiveSortedMultisetsAndAllRotations() {
        for (int length = 1; length <= 8; length++) {
            int combinations = (int) Math.pow(3, length);
            for (int code = 0; code < combinations; code++) {
                int[] base = new int[length]; int x = code;
                for (int i = 0; i < length; i++, x /= 3) base[i] = x % 3 - 1;
                Arrays.sort(base);
                boolean unique = true;
                for (int i = 1; i < length; i++) if (base[i] == base[i-1]) unique = false;
                for (int cut = 0; cut < length; cut++) {
                    int[] a = rotate(base, cut), before = a.clone();
                    int index = RotatedMinimum.checkedDuplicateIndex(a);
                    assertEquals(base[0], a[index]);
                    assertEquals(base[0], RotatedMinimum.duplicateValue(a).orElseThrow());
                    assertTrace(a, RotatedMinimum.inspectDuplicates(a));
                    if (unique) {
                        assertEquals(index, RotatedMinimum.checkedDistinctIndex(a));
                        assertEquals(index, RotatedMinimum.fixedLastIndex(a));
                        assertTrace(a, RotatedMinimum.inspectDistinct(a));
                    }
                    assertArrayEquals(before, a);
                }
            }
        }
    }

    @Test void seededDistinctRotationsFullIntAndLogarithmicSteps() {
        Random random = new Random(610153);
        for (int trial = 0; trial < 8000; trial++) {
            int n = 1 + random.nextInt(500);
            int[] sorted = random.ints(n, -1000000, 1000000).distinct().sorted().toArray();
            int[] a = rotate(sorted, random.nextInt(sorted.length));
            RotatedMinimum.Trace trace = RotatedMinimum.inspectDistinct(a);
            assertEquals(minimum(a), a[trace.index()]);
            assertEquals(trace.index(), RotatedMinimum.fixedLastIndex(a));
            int ceilLog = 32 - Integer.numberOfLeadingZeros(a.length - 1);
            assertTrue(trace.steps().size() <= ceilLog);
            assertTrace(a, trace);
        }
        int[] extremes = {Integer.MAX_VALUE,Integer.MIN_VALUE,-1,0};
        assertEquals(1, RotatedMinimum.checkedDistinctIndex(extremes));
        assertEquals(Integer.MIN_VALUE, RotatedMinimum.distinctValue(extremes).orElseThrow());
    }

    @Test void ambiguityMinimumWitnessIsNotTheSortedSplit() {
        int[] a = {1,1,1,2,1};
        assertEquals(0, RotatedMinimum.duplicateIndex(a));
        assertEquals(1, a[4]); assertTrue(a[3] > a[4]);
        int[] equal = new int[5000]; Arrays.fill(equal, 7);
        assertEquals(4999, RotatedMinimum.inspectDuplicates(equal).steps().size());
        assertEquals(0, RotatedMinimum.duplicateIndex(equal));
        equal[0] = -1;
        assertEquals(-1, RotatedMinimum.duplicateValue(equal).orElseThrow());
        for (int[] hidden : new int[][]{{1,0,1,1,1},{1,1,1,0,1},{2,2,2,0,2}})
            assertEquals(0, RotatedMinimum.duplicateValue(hidden).orElseThrow());
    }

    @Test void emptyNullInvalidDomainAndTraceOwnership() {
        assertEquals(-1, RotatedMinimum.linearIndex(new int[0]));
        assertEquals(-1, RotatedMinimum.distinctIndex(new int[0]));
        assertEquals(-1, RotatedMinimum.duplicateIndex(new int[0]));
        assertEquals(-1, RotatedMinimum.fixedLastIndex(new int[0]));
        assertTrue(RotatedMinimum.distinctValue(new int[0]).isEmpty());
        assertTrue(RotatedMinimum.duplicateValue(new int[0]).isEmpty());
        assertEquals(-1, RotatedMinimum.inspectDistinct(new int[0]).index());
        assertThrows(NullPointerException.class, () -> RotatedMinimum.distinctIndex(null));
        assertThrows(NullPointerException.class, () -> RotatedMinimum.checkedDuplicateIndex(null));
        for (int[] invalid : new int[][]{{2,1,3},{3,1,4,2},{2,3,1,4}}) {
            int[] before = invalid.clone();
            assertThrows(IllegalArgumentException.class, () -> RotatedMinimum.checkedDistinctIndex(invalid));
            assertThrows(IllegalArgumentException.class, () -> RotatedMinimum.checkedDuplicateIndex(invalid));
            assertArrayEquals(before, invalid);
        }
        assertThrows(IllegalArgumentException.class, () -> RotatedMinimum.checkedDistinctIndex(new int[]{1,1}));
        assertThrows(IllegalArgumentException.class, () -> RotatedMinimum.checkedDistinctIndex(new int[]{1,2,1}));
        List<RotatedMinimum.Step> steps = new ArrayList<>();
        RotatedMinimum.Trace trace = new RotatedMinimum.Trace(-1, steps);
        steps.add(new RotatedMinimum.Step(0,1,0,2,1,"test",1,1));
        assertTrue(trace.steps().isEmpty());
        assertThrows(UnsupportedOperationException.class, () -> trace.steps().add(steps.get(0)));
    }
}
