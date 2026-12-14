package atlas.twopointers;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class PairDifferencesTest {
    @Test void exactCountsAgreeOnUnsortedExhaustiveInputs() {
        for (int length = 0; length <= 7; length++) {
            int cases = 1;
            for (int i = 0; i < length; i++) cases *= 3;
            for (int encoded = 0; encoded < cases; encoded++) {
                int[] a = new int[length];
                int x = encoded;
                for (int i = 0; i < length; i++) { a[i] = x % 3 - 1; x /= 3; }
                for (long distance : new long[]{0, 1, 2, 3, Long.MAX_VALUE}) check(a, distance);
            }
        }
    }

    @Test void fullIntegerRangeAndLongCounts() {
        int[] extreme = {Integer.MAX_VALUE, 0, Integer.MIN_VALUE, Integer.MIN_VALUE};
        for (long d : new long[]{0, 1, 2147483647L, 2147483648L, 4294967295L, Long.MAX_VALUE}) check(extreme, d);
        assertEquals(4294967295L, PairDifferences.kthDistance(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}, 1));
        int[] equal = new int[100000];
        assertEquals(4999950000L, PairDifferences.indexPairCount(equal, 0));
        assertEquals(4999950000L, PairDifferences.atMostCount(equal, Long.MAX_VALUE));
        assertEquals(1, PairDifferences.distinctCount(equal, 0));
        int[] runs = new int[100000];
        Arrays.fill(runs, 50000, 100000, 1);
        assertEquals(2500000000L, PairDifferences.indexPairCount(runs, 1));
    }

    @Test void rankAndAtMostMatchIndependentPairList() {
        Random random = new Random(19020);
        for (int round = 0; round < 400; round++) {
            int[] a = new int[2 + random.nextInt(10)];
            for (int i = 0; i < a.length; i++) a[i] = random.nextInt();
            List<Long> gaps = distances(a);
            for (int rank = 1; rank <= gaps.size(); rank++) {
                long expected = gaps.get(rank - 1);
                assertEquals(expected, PairDifferences.kthDistance(a, rank));
                long atMost = gaps.stream().filter(g -> g <= expected).count();
                assertEquals(atMost, PairDifferences.atMostCount(a, expected));
            }
        }
    }

    @Test void immutableResultsAndBoundedTrace() {
        int[] a = {3, 1, 1, 2, 2, 3};
        int[] before = a.clone();
        var pairs = PairDifferences.distinctPairs(a, 1);
        assertEquals(List.of(new PairDifferences.ValuePair(1, 2), new PairDifferences.ValuePair(2, 3)), pairs);
        assertThrows(UnsupportedOperationException.class, () -> pairs.clear());
        var trace = PairDifferences.traceDistinct(a, 1);
        assertEquals(8, PairDifferences.indexPairCount(a, 1));
        assertEquals(3, PairDifferences.indexPairCount(a, 0));
        assertEquals(11, PairDifferences.atMostCount(a, 1));
        assertEquals(1, PairDifferences.kthDistance(a, 4));
        assertThrows(UnsupportedOperationException.class, () -> trace.clear());
        assertTrue(trace.size() <= 2 * a.length);
        for (var step : trace) {
            assertTrue(step.left() < step.right());
            assertEquals((long) step.upper() - step.lower(), step.gap());
            assertEquals(Long.compare(step.gap(), 1), step.comparison());
        }
        assertArrayEquals(before, a);
        a[0] = -100;
        assertEquals(new PairDifferences.ValuePair(2, 3), pairs.get(1));
        assertEquals(List.of(), PairDifferences.traceDistinct(new int[]{1}, 0));
        assertDoesNotThrow(() -> PairDifferences.traceDistinct(new int[64], 0));
        assertThrows(IllegalArgumentException.class, () -> PairDifferences.traceDistinct(new int[65], 0));
    }

    @Test void validatesBeforeShortcuts() {
        assertThrows(NullPointerException.class, () -> PairDifferences.distinctCount(null, 0));
        assertThrows(NullPointerException.class, () -> PairDifferences.indexPairCount(null, 0));
        assertThrows(NullPointerException.class, () -> PairDifferences.distinctPairs(null, 0));
        assertThrows(NullPointerException.class, () -> PairDifferences.traceDistinct(null, 0));
        assertThrows(NullPointerException.class, () -> PairDifferences.atMostCount(null, 0));
        assertThrows(NullPointerException.class, () -> PairDifferences.kthDistance(null, 1));
        assertThrows(IllegalArgumentException.class, () -> PairDifferences.distinctCount(new int[0], -1));
        assertThrows(IllegalArgumentException.class, () -> PairDifferences.indexPairCount(new int[0], Long.MIN_VALUE));
        assertThrows(IllegalArgumentException.class, () -> PairDifferences.atMostCount(new int[0], -1));
        assertThrows(IllegalArgumentException.class, () -> PairDifferences.kthDistance(new int[0], 1));
        assertThrows(IllegalArgumentException.class, () -> PairDifferences.kthDistance(new int[]{1}, 1));
        assertThrows(IllegalArgumentException.class, () -> PairDifferences.kthDistance(new int[]{1, 2}, 0));
        assertThrows(IllegalArgumentException.class, () -> PairDifferences.kthDistance(new int[]{1, 2}, 2));
    }

    private static void check(int[] a, long distance) {
        int[] before = a.clone();
        assertEquals(PairDifferences.quadraticDistinctCount(a, distance), PairDifferences.distinctCount(a, distance));
        assertEquals(PairDifferences.quadraticIndexPairCount(a, distance), PairDifferences.indexPairCount(a, distance));
        assertEquals(PairDifferences.distinctCount(a, distance), PairDifferences.distinctPairs(a, distance).size());
        assertEquals(distances(a).stream().filter(g -> g <= distance).count(), PairDifferences.atMostCount(a, distance));
        assertArrayEquals(before, a);
    }

    private static List<Long> distances(int[] a) {
        List<Long> gaps = new ArrayList<>();
        for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) gaps.add(Math.abs((long) a[i] - a[j]));
        gaps.sort(Long::compare);
        return gaps;
    }
}
