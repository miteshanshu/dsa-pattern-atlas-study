package atlas.sorting;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrefixInsertionTest {
    private static long cases;
    @Test void exhaustiveTernaryAndSignedRandom() {
        cases = 0;
        for (int n = 0; n <= 8; n++) enumerate(new int[n], 0);
        assertEquals(9841, cases);
        Random r = new Random(703);
        for (int k = 0; k < 3000; k++) {
            int[] a = new int[r.nextInt(101)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt();
            verify(a);
        }
        verify(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, 0, -1, Integer.MIN_VALUE});
    }
    private static void enumerate(int[] a, int i) {
        if (i == a.length) { verify(a); cases++; return; }
        for (int v = -1; v <= 1; v++) { a[i] = v; enumerate(a, i + 1); }
    }
    private static long inversions(int[] a) {
        long count = 0;
        for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++)
            if (a[i] > a[j]) count++;
        return count;
    }
    private static void verify(int[] input) {
        int[] sorted = input.clone(); Arrays.sort(sorted);
        int[] template = input.clone(); PrefixInsertionTemplates.insertConsumedValues(template);
        assertArrayEquals(sorted, template);
        for (int index = 0; index < input.length; index++) {
            int[] single = input.clone(); Arrays.sort(single, 0, index);
            int key = single[index], expectedPlace = 0;
            while (expectedPlace < index && single[expectedPlace] <= key) expectedPlace++;
            int[] expected = single.clone(); Arrays.sort(expected, 0, index + 1);
            assertEquals(expectedPlace, PrefixInsertionTemplates.insertNext(single, index));
            assertArrayEquals(expected, single);
        }
        long inv = inversions(input), movedKeys = 0;
        for (int i = 1; i < input.length; i++) {
            for (int j = 0; j < i; j++) if (input[j] > input[i]) { movedKeys++; break; }
        }
        for (int variant = 0; variant < 3; variant++) {
            int[] a = input.clone();
            var stats = variant == 0 ? PrefixInsertion.sort(a)
                    : variant == 1 ? PrefixInsertion.adjacent(a) : PrefixInsertion.binary(a);
            assertArrayEquals(sorted, a);
            assertEquals(Math.max(0, input.length - 1), stats.passes());
            if (variant == 1) {
                assertEquals(inv, stats.swaps()); assertEquals(0, stats.shifts());
                assertEquals(2 * inv, stats.writes());
            } else {
                assertEquals(inv, stats.shifts()); assertEquals(0, stats.swaps());
                assertEquals(inv + movedKeys, stats.writes());
            }
            if (variant < 2) {
                assertTrue(stats.comparisons() >= inv);
                assertTrue(stats.comparisons() <= inv + Math.max(0, input.length - 1));
            } else {
                long bound = 0;
                for (int i = 1; i < input.length; i++) bound += 32 - Integer.numberOfLeadingZeros(i);
                assertTrue(stats.comparisons() <= bound);
            }
        }
    }
    @Test void immutableTraceReplaysEveryInsertionAndPrefix() {
        Random r = new Random(704);
        for (int k = 0; k < 500; k++) {
            int[] a = new int[r.nextInt(25)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(9) - 4;
            int[] original = a.clone(), oracle = a.clone();
            var trace = PrefixInsertion.trace(a);
            long comparisons = 0, shifts = 0, writes = 0;
            assertEquals(Math.max(0, a.length - 1), trace.passes().size());
            for (var p : trace.passes()) {
                int i = p.nextIndex();
                assertEquals(Arrays.stream(oracle).boxed().toList(), p.before());
                assertEquals(oracle[i], p.key());
                int pos = 0;
                while (pos < i && oracle[pos] <= p.key()) pos++;
                assertEquals(pos, p.insertionIndex()); assertEquals(i - pos, p.shifts());
                long expectedComparisons = i - pos + (pos == 0 ? 0 : 1);
                assertEquals(expectedComparisons, p.comparisons());
                comparisons += expectedComparisons; shifts += i - pos;
                if (pos < i) writes += i - pos + 1;
                System.arraycopy(oracle, pos, oracle, pos + 1, i - pos); oracle[pos] = p.key();
                assertEquals(Arrays.stream(oracle).boxed().toList(), p.after());
                int[] expectedPrefix = Arrays.copyOf(original, i + 1); Arrays.sort(expectedPrefix);
                assertArrayEquals(expectedPrefix, Arrays.copyOf(oracle, i + 1));
                assertThrows(UnsupportedOperationException.class, () -> p.before().clear());
                assertThrows(UnsupportedOperationException.class, () -> p.after().clear());
            }
            assertEquals(new PrefixInsertion.Stats(comparisons, shifts, writes, 0,
                    Math.max(0, a.length - 1)), trace.stats());
            assertArrayEquals(oracle, a);
            assertThrows(UnsupportedOperationException.class, () -> trace.passes().clear());
        }
        int[] a = {4, 2, 3, 2}; var saved = PrefixInsertion.trace(a); a[0] = 99;
        assertEquals(List.of(4, 2, 3, 2), saved.passes().get(0).before());
        assertEquals(List.of(2, 2, 3, 4), saved.passes().get(2).after());
    }
    @Test void taggedRecordsKeepExactIdentityOrderInBothSearchModes() {
        Random r = new Random(705);
        for (int k = 0; k < 1500; k++) {
            var a = new PrefixInsertion.Item[r.nextInt(50)];
            for (int i = 0; i < a.length; i++) a[i] = new PrefixInsertion.Item(r.nextInt(7) - 3, "id" + i);
            var expected = a.clone(); Arrays.sort(expected, Comparator.comparingInt(PrefixInsertion.Item::key));
            long inv = inversions(Arrays.stream(a).mapToInt(PrefixInsertion.Item::key).toArray());
            for (boolean binary : new boolean[]{false, true}) {
                var actual = a.clone(); var stats = PrefixInsertion.items(actual, binary);
                assertEquals(inv, stats.shifts());
                for (int i = 0; i < a.length; i++) assertSame(expected[i], actual[i]);
            }
        }
        var first = new PrefixInsertion.Item(2, "first"); var second = new PrefixInsertion.Item(2, "second");
        var small = new PrefixInsertion.Item(1, "small");
        for (boolean binary : new boolean[]{false, true}) {
            var a = new PrefixInsertion.Item[]{first, second, small};
            PrefixInsertion.items(a, binary);
            assertSame(small, a[0]); assertSame(first, a[1]); assertSame(second, a[2]);
        }
    }
    @Test void exactCountsAndDirectionalDisorder() {
        assertEquals(new PrefixInsertion.Stats(6, 4, 7, 0, 3), PrefixInsertion.sort(new int[]{4, 2, 3, 2}));
        assertEquals(new PrefixInsertion.Stats(6, 0, 8, 4, 3), PrefixInsertion.adjacent(new int[]{4, 2, 3, 2}));
        assertEquals(new PrefixInsertion.Stats(3, 0, 0, 0, 3), PrefixInsertion.sort(new int[]{2, 2, 2, 2}));
        assertEquals(new PrefixInsertion.Stats(6, 6, 9, 0, 3), PrefixInsertion.sort(new int[]{4, 3, 2, 1}));
        int n = 10000;
        int[] rightSmall = new int[n]; Arrays.setAll(rightSmall, i -> i + 1); rightSmall[n - 1] = 0;
        var right = PrefixInsertion.sort(rightSmall);
        assertEquals(n - 1, right.shifts()); assertEquals(n, right.writes());
        assertEquals(2L * n - 3, right.comparisons());
        int[] leftLarge = new int[n]; Arrays.setAll(leftLarge, i -> i); leftLarge[0] = n;
        var left = PrefixInsertion.sort(leftLarge);
        assertEquals(n - 1, left.shifts()); assertEquals(2L * (n - 1), left.writes());
        assertEquals(2L * n - 3, left.comparisons());
    }
    @Test void largeSortedAndReverseHavePredictedWork() {
        int[] sorted = new int[100000]; Arrays.setAll(sorted, i -> i);
        assertEquals(new PrefixInsertion.Stats(99999, 0, 0, 0, 99999), PrefixInsertion.sort(sorted));
        var binary = PrefixInsertion.binary(sorted);
        assertTrue(binary.comparisons() > 99999); assertEquals(0, binary.writes());
        int n = 10000; int[] reverse = new int[n]; Arrays.setAll(reverse, i -> n - i);
        long inv = (long) n * (n - 1) / 2;
        assertEquals(new PrefixInsertion.Stats(inv, inv, inv + n - 1, 0, n - 1), PrefixInsertion.sort(reverse));
        for (int i = 0; i < n; i++) assertEquals(i + 1, reverse[i]);
        assertEquals(2147516416L, (long) 65537 * 65536 / 2);
    }
    @Test void rejectionPrecedesMutationAndSnapshotConstructorsCopy() {
        assertThrows(NullPointerException.class, () -> PrefixInsertion.sort(null));
        assertThrows(NullPointerException.class, () -> PrefixInsertion.binary(null));
        assertThrows(NullPointerException.class, () -> PrefixInsertion.adjacent(null));
        assertThrows(NullPointerException.class, () -> PrefixInsertion.trace(null));
        assertThrows(NullPointerException.class, () -> PrefixInsertion.items(null, false));
        var a = new PrefixInsertion.Item[]{new PrefixInsertion.Item(3, "a"), null, new PrefixInsertion.Item(1, "b")};
        var copy = a.clone();
        for (boolean binary : new boolean[]{false, true}) {
            assertThrows(NullPointerException.class, () -> PrefixInsertion.items(a, binary)); assertArrayEquals(copy, a);
        }
        int[] big = new int[65]; Arrays.setAll(big, i -> 65 - i); int[] before = big.clone();
        assertThrows(IllegalArgumentException.class, () -> PrefixInsertion.trace(big)); assertArrayEquals(before, big);
        assertEquals(63, PrefixInsertion.trace(new int[64]).passes().size());
        assertTrue(PrefixInsertion.trace(new int[0]).passes().isEmpty());
        var list = new java.util.ArrayList<>(List.of(1, 2));
        var p = new PrefixInsertion.Pass(1, 2, 1, 1, 0, list, list); list.clear();
        assertEquals(List.of(1, 2), p.before()); assertEquals(List.of(1, 2), p.after());
    }
}
