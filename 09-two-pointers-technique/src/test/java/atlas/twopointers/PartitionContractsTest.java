package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.junit.jupiter.api.Test;

class PartitionContractsTest {
    @Test void exhaustiveBinaryAllRangesAndStableReference() {
        for (int n = 0, count = 1; n <= 6; n++, count *= 3) for (int mask = 0; mask < count; mask++) {
            int[] original = decode(mask, n);
            for (int from = 0; from <= n; from++) for (int to = from; to <= n; to++) for (int pivot = -2; pivot <= 2; pivot++) {
                int[] a = original.clone(), stable = original.clone(), expected = original.clone();
                int out = from;
                for (int i = from; i < to; i++) if (original[i] < pivot) expected[out++] = original[i];
                int cut = out;
                for (int i = from; i < to; i++) if (original[i] >= pivot) expected[out++] = original[i];
                var r = PartitionContracts.lessThan(a, from, to, pivot);
                var s = PartitionContracts.stableLessThan(stable, from, to, pivot);
                assertEquals(cut, r.index()); assertEquals(cut, s.index());
                assertEquals(to - from, r.comparisons()); assertEquals(to - cut, r.swapCalls());
                assertEquals(to - from, s.classifications());
                assertArrayEquals(expected, stable); preserve(original, a, from, to);
                for (int i = from; i < cut; i++) assertTrue(a[i] < pivot);
                for (int i = cut; i < to; i++) assertTrue(a[i] >= pivot);
            }
        }
    }

    @Test void exhaustivePivotOccurrencesAndHoareContract() {
        for (int n = 1, count = 3; n <= 6; n++, count *= 3) for (int mask = 0; mask < count; mask++) {
            int[] original = decode(mask, n);
            for (int from = 0; from < n; from++) for (int to = from + 1; to <= n; to++) {
                for (int chosen = from; chosen < to; chosen++) {
                    int[] a = original.clone(); int pivot = a[chosen];
                    var r = PartitionContracts.pivotFinal(a, from, to, chosen);
                    int smaller = 0;
                    for (int i = from; i < to; i++) if (original[i] < pivot) smaller++;
                    assertEquals(from + smaller, r.index()); assertEquals(pivot, a[r.index()]);
                    assertEquals(to - from - 1, r.comparisons()); preserve(original, a, from, to);
                    for (int i = from; i < r.index(); i++) assertTrue(a[i] < pivot);
                    for (int i = r.index() + 1; i < to; i++) assertTrue(a[i] >= pivot);
                }
                if (to - from > 1) {
                    int[] a = original.clone(); int pivot = a[from];
                    var r = PartitionContracts.hoareSplit(a, from, to);
                    assertTrue(from < r.index() && r.index() < to);
                    for (int i = from; i < r.index(); i++) assertTrue(a[i] <= pivot);
                    for (int i = r.index(); i < to; i++) assertTrue(a[i] >= pivot);
                    assertTrue(r.comparisons() <= to - from + 2); preserve(original, a, from, to);
                }
            }
        }
    }

    @Test void everySelectionRankWithDuplicatesAndSentinels() {
        for (int n = 1, count = 3; n <= 7; n++, count *= 3) for (int mask = 0; mask < count; mask++) {
            int[] keys = decode(mask, n), sorted = keys.clone(); Arrays.sort(sorted);
            for (int rank = 0; rank < n; rank++) {
                int[] a = new int[n + 2]; a[0] = Integer.MAX_VALUE; a[n + 1] = Integer.MIN_VALUE;
                System.arraycopy(keys, 0, a, 1, n); int[] before = a.clone();
                assertEquals(sorted[rank], PartitionContracts.selectInPlace(a, 1, n + 1, rank, new Random(mask * 31L + rank)));
                preserve(before, a, 1, n + 1);
                assertEquals(sorted[rank], a[rank + 1]);
                for (int i = 1; i <= rank; i++) assertTrue(a[i] <= a[rank + 1]);
                for (int i = rank + 2; i <= n; i++) assertTrue(a[i] >= a[rank + 1]);
            }
        }
    }

    @Test void fullIntSeededRanges() {
        Random random = new Random(9152026);
        for (int trial = 0; trial < 7000; trial++) {
            int[] a = random.ints(2 + random.nextInt(80)).toArray();
            a[0] = Integer.MIN_VALUE; a[a.length - 1] = Integer.MAX_VALUE;
            int from = random.nextInt(a.length), to = from + 1 + random.nextInt(a.length - from);
            int[] before = a.clone(), sorted = Arrays.copyOfRange(a, from, to); Arrays.sort(sorted);
            int rank = random.nextInt(to - from);
            assertEquals(sorted[rank], PartitionContracts.selectInPlace(a, from, to, rank, random));
            preserve(before, a, from, to);
        }
    }

    @Test void invalidCallsAreAtomic() {
        int[] a = {5, 2, 7}, before = a.clone();
        assertThrows(NullPointerException.class, () -> PartitionContracts.lessThan(null, 0, 0, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> PartitionContracts.lessThan(a, -1, 2, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> PartitionContracts.stableLessThan(a, 2, 1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> PartitionContracts.pivotFinal(a, 0, 3, 3));
        assertThrows(IndexOutOfBoundsException.class, () -> PartitionContracts.pivotFinal(a, 3, 3, 3));
        assertThrows(IllegalArgumentException.class, () -> PartitionContracts.hoareSplit(a, 1, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> PartitionContracts.hoareSplit(a, 0, 4));
        assertThrows(IndexOutOfBoundsException.class, () -> PartitionContracts.selectInPlace(a, 0, 3, 3, new Random(1)));
        assertThrows(NullPointerException.class, () -> PartitionContracts.selectInPlace(a, 0, 3, 0, null));
        assertArrayEquals(before, a);
    }

    @Test void emptyLargeEqualAndActualContractCounterexamples() {
        int[] a = {99}; assertEquals(1, PartitionContracts.lessThan(a, 1, 1, 0).index());
        int[] equal = new int[100000]; Arrays.fill(equal, Integer.MIN_VALUE);
        int cut = PartitionContracts.hoareSplit(equal, 0, equal.length).index();
        assertEquals(equal.length / 2, cut);
        assertEquals(Integer.MIN_VALUE, PartitionContracts.selectInPlace(equal, 0, equal.length, 70000, new Random(1)));
        int[] notFixed = {3, 1, 2}; int split = PartitionContracts.hoareSplit(notFixed, 0, 3).index();
        assertArrayEquals(new int[]{2, 1, 3}, notFixed); assertEquals(2, split);
        int[] fixed = {4, 4, 4, 4}; assertEquals(0, PartitionContracts.pivotFinal(fixed, 0, 4, 1).index());
        int[] stable = {9, 8, 1, 2}; var r = PartitionContracts.stableLessThan(stable, 0, 4, 3);
        assertArrayEquals(new int[]{1, 2, 9, 8}, stable); assertEquals(4, r.shiftedCells());
    }

    static int[] decode(int code, int n) {
        int[] a = new int[n]; for (int i = 0; i < n; i++, code /= 3) a[i] = code % 3 - 1;
        return a;
    }
    static void preserve(int[] before, int[] after, int from, int to) {
        for (int i = 0; i < from; i++) assertEquals(before[i], after[i]);
        for (int i = to; i < before.length; i++) assertEquals(before[i], after[i]);
        int[] x = Arrays.copyOfRange(before, from, to), y = Arrays.copyOfRange(after, from, to);
        Arrays.sort(x); Arrays.sort(y); assertArrayEquals(x, y);
    }
}
