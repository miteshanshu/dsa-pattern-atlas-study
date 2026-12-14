package atlas.sorting;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RangeMergeTest {
    private static int cases;
    @Test void exhaustiveAndSignedArrays() {
        cases = 0;
        for (int n = 0; n <= 8; n++) enumerate(new int[n], 0);
        assertEquals(9841, cases);
        Random random = new Random(704);
        for (int trial = 0; trial < 3000; trial++) {
            int[] a = new int[random.nextInt(201)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
            check(a);
        }
        check(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, -1, 0, Integer.MIN_VALUE});
    }
    private static void enumerate(int[] a, int i) {
        if (i == a.length) { check(a); cases++; return; }
        for (int value = -1; value <= 1; value++) { a[i] = value; enumerate(a, i + 1); }
    }
    private static void check(int[] input) {
        int[] savedInput = input.clone();
        int[] expected = input.clone(); Arrays.sort(expected);
        int[] detached = RangeMergeTemplates.divideAndConquer(input);
        assertNotSame(input, detached);
        assertArrayEquals(expected, detached);
        assertArrayEquals(savedInput, input);
        int mid = input.length / 2;
        int[] left = Arrays.copyOfRange(input, 0, mid), right = Arrays.copyOfRange(input, mid, input.length);
        Arrays.sort(left); Arrays.sort(right);
        int[] savedLeft = left.clone(), savedRight = right.clone();
        int[] merged = RangeMergeTemplates.mergeSorted(left, right);
        assertNotSame(left, merged); assertNotSame(right, merged);
        assertArrayEquals(expected, merged);
        assertArrayEquals(savedLeft, left); assertArrayEquals(savedRight, right);
        int[] a = input.clone(), b = input.clone(), c = input.clone();
        var top = RangeMerge.topDown(a);
        var bottom = RangeMerge.bottomUp(b);
        var adaptive = RangeMerge.adaptive(c);
        assertArrayEquals(expected, a); assertArrayEquals(expected, b); assertArrayEquals(expected, c);
        assertEquals(top.bufferWrites(), top.arrayWrites());
        assertEquals(bottom.bufferWrites(), bottom.arrayWrites());
        assertEquals(adaptive.bufferWrites(), adaptive.arrayWrites());
        assertEquals(Math.max(0, input.length - 1), top.merges());
        assertEquals(top.merges(), bottom.merges());
        assertEquals(top.merges(), adaptive.merges() + adaptive.skippedMerges());
    }
    @Test void stableOriginalIdentitiesAndDetachedArray() {
        Random random = new Random(705);
        for (int trial = 0; trial < 1500; trial++) {
            var input = new RangeMerge.Tagged[random.nextInt(150)];
            for (int i = 0; i < input.length; i++) input[i] = new RangeMerge.Tagged(random.nextInt(9) - 4, i);
            var before = input.clone(); var expected = input.clone();
            Arrays.sort(expected, Comparator.comparingInt(RangeMerge.Tagged::key));
            var actual = RangeMerge.stableCopy(input);
            assertNotSame(input, actual); assertArrayEquals(before, input);
            for (int i = 0; i < actual.length; i++) assertSame(expected[i], actual[i]);
        }
    }
    @Test void exactPowerOfTwoWorkAndAdaptiveBestCase() {
        for (int power = 0; power <= 14; power++) {
            int n = 1 << power;
            int[] a = new int[n]; Arrays.setAll(a, i -> i);
            var plain = RangeMerge.topDown(a);
            assertEquals((long) n * power, plain.arrayWrites());
            assertEquals((long) n * power / 2, plain.comparisons());
            var skipped = RangeMerge.adaptive(a);
            assertEquals(n - 1L, skipped.comparisons());
            assertEquals(n - 1L, skipped.skippedMerges());
            assertEquals(0, skipped.arrayWrites());
        }
        int[] a = {4, 1, 3, 2}; var work = RangeMerge.topDown(a);
        assertEquals(new RangeMerge.Work(5, 8, 8, 3, 0), work);
    }
    @Test void actualTraceReplaysSortedHalvesAndUntouchedOutside() {
        Random random = new Random(706);
        for (int trial = 0; trial < 500; trial++) {
            int[] a = new int[random.nextInt(65)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt(11) - 5;
            int[] current = a.clone(); var trace = RangeMerge.trace(a);
            for (var step : trace.steps()) {
                assertEquals(Arrays.stream(current).boxed().toList(), step.before());
                int lo = step.lo(), mid = step.mid(), hi = step.hi();
                assertTrue(lo < mid && mid < hi && hi <= a.length);
                for (int i = lo + 1; i < mid; i++) assertTrue(current[i - 1] <= current[i]);
                for (int i = mid + 1; i < hi; i++) assertTrue(current[i - 1] <= current[i]);
                Arrays.sort(current, lo, hi);
                assertEquals(Arrays.stream(current).boxed().toList(), step.after());
            }
            assertArrayEquals(current, a); assertEquals(trace.result(), Arrays.stream(a).boxed().toList());
            if (!trace.steps().isEmpty()) {
                var step = trace.steps().get(0);
                assertThrows(UnsupportedOperationException.class, () -> step.before().add(99));
                assertThrows(UnsupportedOperationException.class, () -> step.after().clear());
            }
            List<Integer> result = trace.result(); Arrays.fill(a, 991);
            assertEquals(Arrays.stream(current).boxed().toList(), result);
            assertThrows(UnsupportedOperationException.class, () -> trace.steps().clear());
            assertThrows(UnsupportedOperationException.class, () -> result.add(2));
        }
    }
    @Test void invalidCallsBeforeMutationAndSnapshotConstructorOwnership() {
        assertThrows(NullPointerException.class, () -> RangeMergeTemplates.divideAndConquer(null));
        assertThrows(NullPointerException.class, () -> RangeMergeTemplates.mergeSorted(null, new int[0]));
        assertThrows(NullPointerException.class, () -> RangeMergeTemplates.mergeSorted(new int[0], null));
        assertThrows(NullPointerException.class, () -> RangeMerge.topDown(null));
        assertThrows(NullPointerException.class, () -> RangeMerge.bottomUp(null));
        assertThrows(NullPointerException.class, () -> RangeMerge.adaptive(null));
        assertThrows(NullPointerException.class, () -> RangeMerge.trace(null));
        assertThrows(NullPointerException.class, () -> RangeMerge.stableCopy(null));
        int[] a = new int[65]; Arrays.setAll(a, i -> 65 - i); int[] before = a.clone();
        assertThrows(IllegalArgumentException.class, () -> RangeMerge.trace(a));
        assertArrayEquals(before, a);
        var tagged = new RangeMerge.Tagged[]{new RangeMerge.Tagged(2, 0), null, new RangeMerge.Tagged(1, 1)};
        var saved = tagged.clone(); assertThrows(NullPointerException.class, () -> RangeMerge.stableCopy(tagged));
        assertArrayEquals(saved, tagged);
        var values = new java.util.ArrayList<>(List.of(2, 1));
        var step = new RangeMerge.Step(0, 1, 2, values, values, false);
        values.clear(); assertEquals(List.of(2, 1), step.before()); assertEquals(step.before(), step.after());
    }
    @Test void largeOddTailAndAllEqualBoundaries() {
        int[] a = new int[200003]; Arrays.setAll(a, i -> a.length - i);
        int[] b = a.clone(); RangeMerge.topDown(a); RangeMerge.bottomUp(b);
        assertArrayEquals(a, b);
        for (int i = 0; i < a.length; i++) assertEquals(i + 1, a[i]);
        Arrays.fill(a, Integer.MIN_VALUE); var work = RangeMerge.adaptive(a);
        assertEquals(a.length - 1L, work.skippedMerges()); assertEquals(0, work.arrayWrites());
    }
}
