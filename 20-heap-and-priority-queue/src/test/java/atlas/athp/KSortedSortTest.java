package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The eighteenth reading: a window of k plus one values, smallest first. */
class KSortedSortTest {

    @Test
    void theLessonArrayComesOutSorted() {
        int[] values = {3, 4, 2, 6, 5, 8};
        int[] expected = {2, 3, 4, 5, 6, 8};
        assertTrue(Arrays.equals(expected, KSortedSort.byHeap(values, 2).sorted()));
        assertTrue(Arrays.equals(expected, KSortedSort.byInsertion(values, 2).sorted()));
    }

    @Test
    void theHeapNeverHoldsMoreThanKPlusOneValues() {
        for (int k = 0; k <= 3; k++) {
            for (int trial = 0; trial < 50; trial++) {
                int[] values = kSorted(trial * 31 + k, 12, k);
                assertEquals(Math.min(k + 1, values.length), KSortedSort.byHeap(values, k).window());
            }
        }
    }

    @Test
    void everyValueComesOutOnceAndInOrder() {
        for (int k = 0; k <= 4; k++) {
            for (int trial = 0; trial < 40; trial++) {
                int[] values = kSorted(trial * 7 + k, 20, k);
                int[] expected = values.clone();
                Arrays.sort(expected);
                assertTrue(Arrays.equals(expected, KSortedSort.byHeap(values, k).sorted()), Arrays.toString(values));
                assertTrue(Arrays.equals(expected, KSortedSort.byInsertion(values, k).sorted()), Arrays.toString(values));
            }
        }
    }

    @Test
    void theCountersMatchTheWorkDone() {
        int[] values = {3, 4, 2, 6, 5, 8};
        KSortedSort.Run heap = KSortedSort.byHeap(values, 2);
        assertEquals(values.length, heap.pops());
        assertEquals(values.length, heap.pushes());
        KSortedSort.Run insertion = KSortedSort.byInsertion(values, 2);
        assertTrue(insertion.comparisons() <= values.length * 2);
        assertTrue(insertion.swaps() <= insertion.comparisons());
    }

    @Test
    void anAlreadySortedArrayNeedsNoSwap() {
        int[] values = {1, 2, 3, 4, 5};
        KSortedSort.Run insertion = KSortedSort.byInsertion(values, 2);
        assertEquals(0, insertion.swaps());
        assertEquals(values.length - 1, insertion.comparisons());
    }

    @Test
    void aSingleValueNeedsNoWork() {
        KSortedSort.Run heap = KSortedSort.byHeap(new int[] {7}, 0);
        assertEquals(1, heap.window());
        assertEquals(1, heap.pops());
        assertEquals(0, KSortedSort.byInsertion(new int[] {7}, 0).comparisons());
    }

    @Test
    void theCheckRecognisesAKSortedArrayAndRejectsAnother() {
        assertTrue(KSortedSort.isKSorted(new int[] {3, 4, 2, 6, 5, 8}, 2));
        assertFalse(KSortedSort.isKSorted(new int[] {6, 5, 3, 2, 8, 10}, 2));
    }

    @Test
    void aThousandValuesWithAWindowOfFiftyOneSort() {
        int[] values = kSorted(2018, 1000, 50);
        int[] expected = values.clone();
        Arrays.sort(expected);
        KSortedSort.Run heap = KSortedSort.byHeap(values, 50);
        assertEquals(51, heap.window());
        assertEquals(1000, heap.pops());
        assertTrue(Arrays.equals(expected, heap.sorted()));
        assertTrue(Arrays.equals(expected, KSortedSort.byInsertion(values, 50).sorted()));
    }

    private static int[] kSorted(int seed, int size, int k) {
        Random random = new Random(seed);
        int[] sorted = new int[size];
        for (int i = 0; i < size; i++) {
            sorted[i] = i * 2;
        }
        int[] values = sorted.clone();
        for (int start = 0; start + k < values.length; start += k + 1) {
            int end = Math.min(values.length - 1, start + k);
            int width = end - start + 1;
            int shift = random.nextInt(width);
            int[] block = new int[width];
            for (int i = 0; i < width; i++) {
                block[i] = values[start + (i + shift) % width];
            }
            System.arraycopy(block, 0, values, start, width);
        }
        return values;
    }
}
