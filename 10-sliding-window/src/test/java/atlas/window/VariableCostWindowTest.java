package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import org.junit.jupiter.api.Test;

class VariableCostWindowTest {
    private static VariableCostWindow.Range longest(int[] a, long budget) {
        var best = new VariableCostWindow.Range(0, 0, 0);
        for (int size = a.length; size > 0; size--) {
            for (int start = 0; start + size <= a.length; start++) {
                long sum = 0;
                for (int i = start; i < start + size; i++) sum += a[i];
                if (sum <= budget) return new VariableCostWindow.Range(start, start + size, sum);
            }
        }
        return best;
    }
    private static Optional<VariableCostWindow.Range> shortest(int[] a, long target) {
        for (int size = 1; size <= a.length; size++) {
            for (int start = 0; start + size <= a.length; start++) {
                long sum = 0;
                for (int i = start; i < start + size; i++) sum += a[i];
                if (sum >= target) return Optional.of(new VariableCostWindow.Range(start, start + size, sum));
            }
        }
        return Optional.empty();
    }
    private static long count(int[] a, long budget) {
        long answer = 0;
        for (int size = 1; size <= a.length; size++) {
            for (int start = 0; start + size <= a.length; start++) {
                long sum = 0;
                for (int i = start; i < start + size; i++) sum += a[i];
                if (sum <= budget) answer++;
            }
        }
        return answer;
    }
    private static void check(int[] a, long budget, long target) {
        int[] before = a.clone();
        assertEquals(longest(a, budget), VariableCostWindow.longestAtMost(a, budget));
        assertEquals(longest(a, budget), VariableCostWindow.quadraticLongest(a, budget));
        assertEquals(shortest(a, target), VariableCostWindow.shortestAtLeast(a, target));
        assertEquals(shortest(a, target), VariableCostWindow.quadraticShortest(a, target));
        assertEquals(count(a, budget), VariableCostWindow.countAtMost(a, budget));
        assertEquals(count(a, budget), VariableCostWindow.quadraticCount(a, budget));
        assertArrayEquals(before, a);
    }
    @Test void fullSearchAcrossSmallArrays() {
        for (int n = 0; n <= 6; n++) {
            int cases = 1 << (2 * n);
            for (int mask = 0; mask < cases; mask++) {
                int[] a = new int[n]; int bits = mask;
                for (int i = 0; i < n; i++) { a[i] = bits & 3; bits >>>= 2; }
                check(a, mask % 11 - 1, mask % 17 + 1);
            }
        }
    }
    @Test void randomIndependentLengthFirstOracle() {
        Random r = new Random(1007);
        for (int i = 0; i < 2500; i++) {
            int[] a = new int[r.nextInt(18)];
            for (int j = 0; j < a.length; j++) a[j] = r.nextInt(30);
            check(a, r.nextInt(130) - 1, r.nextInt(200) + 1);
        }
    }
    @Test void zerosEqualityAndEarliestTies() {
        check(new int[]{0, 0, 0}, 0, 1);
        check(new int[]{2, 0, 3, 1, 0, 4}, 4, 4);
        assertEquals(new VariableCostWindow.Range(1, 5, 4), VariableCostWindow.longestAtMost(new int[]{2,0,3,1,0,4}, 4));
        assertEquals(Optional.of(new VariableCostWindow.Range(5, 6, 4)), VariableCostWindow.shortestAtLeast(new int[]{2,0,3,1,0,4}, 4));
        assertEquals(new VariableCostWindow.Range(0, 2, 2), VariableCostWindow.longestAtMost(new int[]{1,1,9,1,1}, 2));
        assertEquals(Optional.of(new VariableCostWindow.Range(0,1,4)), VariableCostWindow.shortestAtLeast(new int[]{4,4}, 4));
    }
    @Test void longSumsCountsAndNoFit() {
        int m = Integer.MAX_VALUE;
        check(new int[]{m,m,0,m}, 2L*m, 2L*m+1);
        check(new int[]{m}, -1, Long.MAX_VALUE);
        check(new int[]{}, Long.MAX_VALUE, 1);
        int[] a = new int[100000];
        assertEquals(5000050000L, VariableCostWindow.countAtMost(a, 0));
        assertEquals(100000, VariableCostWindow.longestAtMost(a, 0).length());
    }
    @Test void validateWholeInputBeforeNoAnswer() {
        int[] bad = {0, 9, -1};
        assertThrows(NullPointerException.class, () -> VariableCostWindow.longestAtMost(null, 0));
        assertThrows(IllegalArgumentException.class, () -> VariableCostWindow.longestAtMost(bad, -1));
        assertThrows(IllegalArgumentException.class, () -> VariableCostWindow.countAtMost(bad, -1));
        assertThrows(IllegalArgumentException.class, () -> VariableCostWindow.shortestAtLeast(bad, 1));
        assertThrows(IllegalArgumentException.class, () -> VariableCostWindow.traceLongest(bad, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> VariableCostWindow.shortestAtLeast(new int[]{}, 0));
        assertThrows(IllegalArgumentException.class, () -> VariableCostWindow.quadraticShortest(new int[]{}, -1));
        assertThrows(IllegalArgumentException.class, () -> VariableCostWindow.traceLongest(new int[]{}, -1, 0));
        assertThrows(IllegalArgumentException.class, () -> VariableCostWindow.traceLongest(new int[]{}, 0, -1));
    }
    @Test void traceIsSettledBoundedAndDetached() {
        int[] a = {2,0,3,1,0,4};
        var rows = VariableCostWindow.traceLongest(a, 4, 100);
        assertEquals(6, rows.size());
        int previousLeft = 0;
        for (var row : rows) {
            long sum = 0;
            for (int i = row.left(); i <= row.right(); i++) sum += a[i];
            assertEquals(sum, row.sum()); assertTrue(sum <= 4);
            assertEquals(row.left() - previousLeft, row.removed());
            if (row.left() > 0) assertTrue(sum + a[row.left()-1] > 4);
            int[] prefix = java.util.Arrays.copyOf(a, row.right()+1);
            assertEquals(longest(prefix, 4), row.best());
            previousLeft = row.left();
        }
        assertEquals(rows.subList(0,2), VariableCostWindow.traceLongest(a,4,2));
        assertEquals(List.of(), VariableCostWindow.traceLongest(a,4,0));
        a[0] = 999;
        assertEquals(2, rows.get(0).sum());
        assertThrows(UnsupportedOperationException.class, () -> rows.clear());
    }
    @Test void recordsValidateShapeNotProvenance() {
        assertThrows(IllegalArgumentException.class, () -> new VariableCostWindow.Range(-1,0,0));
        assertThrows(IllegalArgumentException.class, () -> new VariableCostWindow.Range(2,1,0));
        assertThrows(IllegalArgumentException.class, () -> new VariableCostWindow.Range(0,0,1));
        assertThrows(IllegalArgumentException.class, () -> new VariableCostWindow.Step(0,2,0,0,new VariableCostWindow.Range(0,0,0)));
        assertThrows(NullPointerException.class, () -> new VariableCostWindow.Step(0,0,0,0,null));
        assertEquals(99, new VariableCostWindow.Range(0,1,99).sum());
    }
}
