package atlas.sorting;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class PivotPartitionTest {
    private static void check(int[] input) {
        int[] expected = input.clone(); Arrays.sort(expected);
        for (var policy : PivotPartition.Policy.values()) {
            int[] a = input.clone(); var work = PivotPartition.sort(a, policy, 91);
            assertArrayEquals(expected, a);
            assertTrue(work.maxFrames() <= 1 + floorLog(Math.max(1, a.length)));
            assertEquals(work.examined() + (policy == PivotPartition.Policy.MEDIAN_OF_THREE
                    ? 3 * work.partitions() : 0), work.keyComparisons());
            assertTrue(work.swaps() <= work.examined());
        }
        int[] b = input.clone(); PivotPartitionTemplates.sort(b); assertArrayEquals(expected, b);
    }
    private static int floorLog(int n) { return 31 - Integer.numberOfLeadingZeros(n); }
    @Test void exhaustiveTernaryInputsThroughTen() {
        int cases = 0;
        for (int n = 0; n <= 10; n++) {
            int variants = (int) Math.pow(3, n);
            for (int code = 0; code < variants; code++) {
                int[] a = new int[n]; int x = code;
                for (int i = 0; i < n; i++) { a[i] = x % 3 - 1; x /= 3; }
                check(a); cases++;
            }
        }
        assertEquals(88573, cases);
    }
    @Test void seededFullSignedValuesAndStructuredInputs() {
        Random r = new Random(7505);
        for (int trial = 0; trial < 1500; trial++) check(r.ints(r.nextInt(121)).toArray());
        for (int n : new int[] {1, 2, 3, 31, 128, 1023, 4096}) {
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = i; check(a);
            for (int i = 0; i < n; i++) a[i] = n - i; check(a);
            for (int i = 0; i < n; i++) a[i] = Math.min(i, n - i); check(a);
        }
        check(new int[] {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, -1, Integer.MAX_VALUE});
    }
    @Test void everyPivotEverySubrangeRetainsOccurrencesAndOutsideBytes() {
        Random r = new Random(705);
        int checked = 0;
        for (int n = 1; n <= 18; n++) {
            int[] input = r.ints(n, -4, 5).toArray();
            for (int lo = 0; lo < n; lo++) for (int hi = lo + 1; hi <= n; hi++) {
                for (int p = lo; p < hi; p++) {
                    int[] a = input.clone(); var b = PivotPartition.partition(a, lo, hi, p);
                    assertEquals(input[p], b.pivot()); assertTrue(lo <= b.lessEnd());
                    assertTrue(b.lessEnd() < b.greaterStart()); assertTrue(b.greaterStart() <= hi);
                    for (int i = 0; i < n; i++) {
                        if (i < lo || i >= hi) assertEquals(input[i], a[i]);
                        else if (i < b.lessEnd()) assertTrue(a[i] < b.pivot());
                        else if (i < b.greaterStart()) assertEquals(b.pivot(), a[i]);
                        else assertTrue(a[i] > b.pivot());
                    }
                    int[] before = Arrays.copyOfRange(input, lo, hi);
                    int[] after = Arrays.copyOfRange(a, lo, hi);
                    Arrays.sort(before); Arrays.sort(after); assertArrayEquals(before, after);
                    int[] t = input.clone(); var tb = PivotPartitionTemplates.partition(t, lo, hi, p);
                    assertArrayEquals(a, t); assertEquals(b.lessEnd(), tb.lessEnd());
                    assertEquals(b.greaterStart(), tb.greaterStart()); checked++;
                }
            }
        }
        assertEquals(5985, checked);
    }
    @Test void sortRangeIsolationAndRejectBeforeMutation() {
        int[] input = {777, 8, 2, 8, -1, 666};
        for (var policy : PivotPartition.Policy.values()) {
            int[] a = input.clone(); PivotPartition.sortRange(a, 1, 5, policy, 8);
            assertArrayEquals(new int[] {777, -1, 2, 8, 8, 666}, a);
        }
        for (int[] range : new int[][] {{-1, 3}, {2, 1}, {0, 7}}) {
            int[] a = input.clone();
            assertThrows(IllegalArgumentException.class,
                    () -> PivotPartition.sortRange(a, range[0], range[1], PivotPartition.Policy.FIRST, 1));
            assertArrayEquals(input, a);
        }
        int[] a = input.clone();
        assertThrows(IllegalArgumentException.class, () -> PivotPartition.partition(a, 1, 5, 5));
        assertThrows(IllegalArgumentException.class, () -> PivotPartition.partition(a, 2, 2, 2));
        assertThrows(NullPointerException.class, () -> PivotPartition.sort(a, null, 1));
        assertArrayEquals(input, a);
        assertThrows(NullPointerException.class, () -> PivotPartition.sort(null, PivotPartition.Policy.FIRST, 1));
        assertThrows(NullPointerException.class, () -> PivotPartitionTemplates.sort(null));
        assertThrows(IllegalArgumentException.class, () -> PivotPartitionTemplates.partition(a, 0, 0, 0));
        assertEquals(new PivotPartition.Work(0, 0, 0, 0, 0),
                PivotPartition.sortRange(a, 2, 2, PivotPartition.Policy.RANDOM, 1));
    }
    @Test void duplicateLinearWorkAndQuadraticTimeWithOneFrame() {
        int n = 2000; int[] equal = new int[n]; Arrays.fill(equal, 4);
        assertEquals(new PivotPartition.Work(n, n, 0, 1, 1),
                PivotPartition.sort(equal, PivotPartition.Policy.FIRST, 1));
        int[] descending = new int[n];
        for (int i = 0; i < n; i++) descending[i] = n - i;
        var w = PivotPartition.sort(descending, PivotPartition.Policy.FIRST, 1);
        assertEquals((long) n * (n + 1) / 2 - 1, w.examined());
        assertEquals(n - 1, w.partitions()); assertEquals(1, w.maxFrames());
        for (int i = 0; i < n; i++) assertEquals(i + 1, descending[i]);
    }
    @Test void largeInputsBoundStackAndTraceIsDetached() {
        int[] big = new Random(507).ints(200003).toArray(), expected = big.clone(); Arrays.sort(expected);
        var w = PivotPartition.sort(big, PivotPartition.Policy.RANDOM, 52);
        assertArrayEquals(expected, big); assertTrue(w.maxFrames() <= 18);
        int[] a = {3, 1, 3, 5, 2, 3};
        var trace = PivotPartition.trace(a, PivotPartition.Policy.FIRST, 17);
        assertEquals(List.of(1, 2, 3, 3, 3, 5), trace.result());
        assertEquals(List.of(3, 1, 3, 5, 2, 3), trace.steps().get(0).before());
        assertEquals(new PivotPartition.Band(2, 5, 3), trace.steps().get(0).band());
        a[0] = 99; assertEquals(1, trace.result().get(0));
        assertThrows(UnsupportedOperationException.class, () -> trace.steps().clear());
        assertThrows(UnsupportedOperationException.class, () -> trace.steps().get(0).after().clear());
        int[] longTrace = new int[65]; Arrays.fill(longTrace, 8);
        assertThrows(IllegalArgumentException.class,
                () -> PivotPartition.trace(longTrace, PivotPartition.Policy.FIRST, 1));
        assertEquals(8, longTrace[0]);
    }
    @Test void parityAndColorsIndependentOraclesAndOfficialExamples() {
        var parity = new atlas.sorting.adapters.paritypartition.Solution();
        var colors = new atlas.sorting.adapters.colorpartition.Solution();
        int cases = 0;
        for (int n = 0; n <= 9; n++) {
            int variants = (int) Math.pow(3, n);
            for (int code = 0; code < variants; code++) {
                int[] a = new int[n]; int x = code;
                for (int i = 0; i < n; i++) { a[i] = x % 3; x /= 3; }
                int[] expected = a.clone(); Arrays.sort(expected);
                int[] p = a.clone(); assertSame(p, parity.sortArrayByParity(p));
                boolean odd = false;
                for (int value : p) { if ((value & 1) == 1) odd = true; else assertFalse(odd); }
                Arrays.sort(p); assertArrayEquals(expected, p);
                colors.sortColors(a); assertArrayEquals(expected, a); cases++;
            }
        }
        assertEquals(29524, cases);
        int[] a = {2, 0, 2, 1, 1, 0}; colors.sortColors(a);
        assertArrayEquals(new int[] {0, 0, 1, 1, 2, 2}, a);
        int[] b = {2, 0, 1}; colors.sortColors(b); assertArrayEquals(new int[] {0, 1, 2}, b);
        int[] p = {3, 1, 2, 4}; parity.sortArrayByParity(p);
        assertEquals(0, p[0] & 1); assertEquals(0, p[1] & 1);
        assertArrayEquals(new int[] {0}, parity.sortArrayByParity(new int[] {0}));
    }
    private static List<Integer> smallerOracle(int[] a) {
        Integer[] result = new Integer[a.length];
        for (int i = 0; i < a.length; i++) {
            int count = 0; for (int j = i + 1; j < a.length; j++) if (a[j] < a[i]) count++;
            result[i] = count;
        }
        return Arrays.asList(result);
    }
    @Test void smallerRightStablePartitionAgainstQuadraticOracle() {
        var solution = new atlas.sorting.adapters.smallerrightpartition.Solution();
        int cases = 0;
        for (int n = 0; n <= 9; n++) {
            int variants = (int) Math.pow(3, n);
            for (int code = 0; code < variants; code++) {
                int[] a = new int[n]; int x = code;
                for (int i = 0; i < n; i++) { a[i] = x % 3 - 1; x /= 3; }
                int[] before = a.clone(); assertEquals(smallerOracle(a), solution.countSmaller(a));
                assertArrayEquals(before, a); cases++;
            }
        }
        assertEquals(29524, cases);
        Random r = new Random(315);
        for (int i = 0; i < 1500; i++) {
            int[] a = r.ints(r.nextInt(121)).toArray();
            assertEquals(smallerOracle(a), solution.countSmaller(a));
        }
        assertEquals(List.of(2, 1, 1, 0), solution.countSmaller(new int[] {5, 2, 6, 1}));
        assertEquals(List.of(0), solution.countSmaller(new int[] {-1}));
        assertEquals(List.of(0, 0), solution.countSmaller(new int[] {-1, -1}));
        assertEquals(List.of(2, 0, 0), solution.countSmaller(new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, 0}));
    }
    @Test void judgeMaximumConstraintsAndAllEqualCounts() {
        var solution = new atlas.sorting.adapters.smallerrightpartition.Solution();
        int[] descending = new int[100000];
        for (int i = 0; i < descending.length; i++) descending[i] = 10000 - i % 20001;
        var result = solution.countSmaller(descending);
        // Independent fixed-domain frequency oracle, deliberately not partitioning.
        int[] frequency = new int[20001];
        for (int i = descending.length - 1; i >= 0; i--) {
            int rank = descending[i] + 10000, sum = 0;
            for (int k = 0; k < rank; k++) sum += frequency[k];
            assertEquals(sum, result.get(i)); frequency[rank]++;
        }
        int[] equal = new int[100000];
        for (int count : solution.countSmaller(equal)) assertEquals(0, count);
        int[] color = new int[300]; for (int i = 0; i < 300; i++) color[i] = (299 - i) % 3;
        new atlas.sorting.adapters.colorpartition.Solution().sortColors(color);
        for (int i = 1; i < 300; i++) assertTrue(color[i - 1] <= color[i]);
        int[] parity = new int[5000]; Arrays.fill(parity, 5000);
        assertSame(parity, new atlas.sorting.adapters.paritypartition.Solution().sortArrayByParity(parity));
    }
}
