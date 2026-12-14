package atlas.window;

import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import atlas.window.MinimumTargetWindow.*;

class MinimumTargetWindowTest {
    private static Optional<Range> oracle(int[] a, long target) {
        Range best = null;
        for (int width = 1; width <= a.length; width++) {
            for (int start = 0; start + width <= a.length; start++) {
                long sum = 0;
                for (int p = start; p < start + width; p++) sum += a[p];
                if (sum >= target) return Optional.of(new Range(start, start + width, sum));
            }
        }
        return Optional.empty();
    }
    @Test void allFourMethodsMatchIndependentWidthEnumeration() {
        Random r = new Random(1012209);
        for (int z = 0; z < 2400; z++) {
            int[] a = new int[r.nextInt(11)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(8);
            long target = r.nextInt(40);
            Optional<Range> want = oracle(a, target);
            assertEquals(want, MinimumTargetWindow.shortest(a, target));
            assertEquals(want, MinimumTargetWindow.quadratic(a, target));
            assertEquals(want, MinimumTargetWindow.prefixBinary(a, target));
            assertEquals(want, MinimumTargetWindow.lengthBinary(a, target));
        }
    }
    @Test void nonemptyZeroTargetAndRepeatedPrefixBounds() {
        assertEquals(Optional.empty(), MinimumTargetWindow.shortest(new int[0], 0));
        for (long target : new long[] {0, 1, 4, 5}) {
            int[] a = {0, 0, 4, 0, 1};
            assertEquals(oracle(a, target), MinimumTargetWindow.shortest(a, target));
            assertEquals(oracle(a, target), MinimumTargetWindow.prefixBinary(a, target));
            assertEquals(oracle(a, target), MinimumTargetWindow.lengthBinary(a, target));
        }
        assertEquals(Optional.of(new Range(0, 1, 0)), MinimumTargetWindow.shortest(new int[] {0, 0}, 0));
        assertEquals(Optional.of(new Range(1, 2, 4)), MinimumTargetWindow.shortest(new int[] {0, 4, 4}, 4));
    }
    @Test void longTargetsSumsAndMissingAnswers() {
        int[] a = {Integer.MAX_VALUE, Integer.MAX_VALUE, 0};
        for (long target : new long[] {Integer.MAX_VALUE, 4294967294L, 4294967295L, Long.MAX_VALUE}) {
            Optional<Range> want = oracle(a, target);
            assertEquals(want, MinimumTargetWindow.shortest(a, target));
            assertEquals(want, MinimumTargetWindow.prefixBinary(a, target));
            assertEquals(want, MinimumTargetWindow.lengthBinary(a, target));
        }
        assertEquals(Optional.empty(), MinimumTargetWindow.shortest(new int[] {0, 0}, 1));
    }
    @Test void candidateTraceCapsFullExecutionAndKeepsImmutablePrefix() {
        int[] a = {0, 2, 0, 3, 1, 0, 4};
        Trace full = MinimumTargetWindow.trace(a, 4, 20);
        assertEquals(Optional.of(new Range(6, 7, 4)), full.best());
        assertEquals(7, full.candidateCount());
        assertEquals(7, full.inspected());
        for (int cap = 0; cap <= 9; cap++) {
            Trace t = MinimumTargetWindow.trace(a, 4, cap);
            assertEquals(full.best(), t.best());
            assertEquals(full.candidateCount(), t.candidateCount());
            assertEquals(full.candidates().subList(0, Math.min(cap, 7)), t.candidates());
            assertEquals(cap < 7, t.truncated());
        }
        assertThrows(UnsupportedOperationException.class, () -> full.candidates().clear());
        assertEquals(7, MinimumTargetWindow.trace(a, 0, 0).candidateCount());
    }
    @Test void validatesWholeInputBeforeConvenientResults() {
        int[] a = {9, -1};
        assertThrows(IllegalArgumentException.class, () -> MinimumTargetWindow.shortest(a, 0));
        assertThrows(IllegalArgumentException.class, () -> MinimumTargetWindow.lengthBinary(a, 1));
        assertThrows(IllegalArgumentException.class, () -> MinimumTargetWindow.prefixBinary(a, Long.MAX_VALUE));
        assertThrows(IllegalArgumentException.class, () -> MinimumTargetWindow.quadratic(a, 1));
        assertThrows(IllegalArgumentException.class, () -> MinimumTargetWindow.trace(a, 1, 0));
        assertThrows(NullPointerException.class, () -> MinimumTargetWindow.shortest(null, 1));
        assertThrows(IllegalArgumentException.class, () -> MinimumTargetWindow.shortest(new int[0], -1));
        assertThrows(IllegalArgumentException.class, () -> MinimumTargetWindow.trace(new int[0], 1, -1));
        assertThrows(IllegalArgumentException.class, () -> new Range(0, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> new Range(1, 0, 0));
        assertThrows(IllegalArgumentException.class, () -> new Range(0, 1, -1));
    }
    @Test void doesNotSortOrMutateCallerAndResultDoesNotAlias() {
        int[] a = {3, 0, 1, 4, 2};
        int[] saved = a.clone();
        Range result = MinimumTargetWindow.shortest(a, 5).orElseThrow();
        assertArrayEquals(saved, a);
        a[0] = 0;
        assertEquals(new Range(2, 4, 5), result);
        List<Candidate> candidates = new ArrayList<>();
        candidates.add(new Candidate(0, 1, 5, true));
        Trace t = new Trace(Optional.of(new Range(0, 1, 5)), candidates, 1, 1);
        candidates.clear();
        assertEquals(1, t.candidates().size());
    }
}
