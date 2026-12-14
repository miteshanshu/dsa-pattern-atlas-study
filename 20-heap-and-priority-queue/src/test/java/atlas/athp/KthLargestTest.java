package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The seventh reading: keep k values in a heap, or partition until the place is found. */
class KthLargestTest {

    private static final int[] LESSON = {3, 2, 1, 5, 6, 4};

    @Test
    void bothReadingsAnswerTheSecondLargest() {
        assertEquals(5, KthLargest.byBoundedHeap(LESSON, 2).value());
        assertEquals(5, KthLargest.byQuickselect(LESSON, 2).value());
    }

    @Test
    void theBoundedHeapCostsLessThanThePartitionOnSixValues() {
        KthLargest.Run heap = KthLargest.byBoundedHeap(LESSON, 2);
        KthLargest.Run quick = KthLargest.byQuickselect(LESSON, 2);
        assertEquals(7, heap.comparisons());
        assertEquals(3, heap.swaps());
        assertEquals(12, quick.comparisons());
        assertEquals(7, quick.swaps());
    }

    @Test
    void theLargestAndTheSmallestAreTheEndsOfTheRange() {
        assertEquals(6, KthLargest.byBoundedHeap(LESSON, 1).value());
        assertEquals(6, KthLargest.byQuickselect(LESSON, 1).value());
        assertEquals(1, KthLargest.byBoundedHeap(LESSON, 6).value());
        assertEquals(1, KthLargest.byQuickselect(LESSON, 6).value());
    }

    @Test
    void repeatedValuesCountSeparately() {
        int[] repeats = {4, 4, 4, 2, 2, 4};
        assertEquals(4, KthLargest.byBoundedHeap(repeats, 2).value());
        assertEquals(4, KthLargest.byQuickselect(repeats, 2).value());
        assertEquals(2, KthLargest.byBoundedHeap(repeats, 5).value());
        assertEquals(2, KthLargest.byQuickselect(repeats, 5).value());
    }

    @Test
    void aSingleValueCostsNothing() {
        assertEquals(0, KthLargest.byBoundedHeap(new int[] {7}, 1).comparisons());
        assertEquals(0, KthLargest.byQuickselect(new int[] {7}, 1).comparisons());
        assertEquals(7, KthLargest.byQuickselect(new int[] {7}, 1).value());
    }

    @Test
    void kOutsideTheRangeIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> KthLargest.byBoundedHeap(LESSON, 0));
        assertThrows(IllegalArgumentException.class, () -> KthLargest.byQuickselect(LESSON, 7));
        assertThrows(IllegalArgumentException.class, () -> KthLargest.byBoundedHeap(new int[0], 1));
    }

    @Test
    void theTwoReadingsAgreeOnRandomInput() {
        Random random = new Random(2007);
        for (int trial = 0; trial < 300; trial++) {
            int[] values = new int[1 + random.nextInt(40)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(200) - 100;
            }
            int[] sorted = values.clone();
            Arrays.sort(sorted);
            int k = 1 + random.nextInt(values.length);
            int expected = sorted[sorted.length - k];
            assertEquals(expected, KthLargest.byBoundedHeap(values, k).value());
            assertEquals(expected, KthLargest.byQuickselect(values, k).value());
        }
    }

    @Test
    void theHeapNeverHoldsMoreThanKValues() {
        int[] values = new int[200];
        Random random = new Random(2007);
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(1000);
        }
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        KthLargest.Run run = KthLargest.byBoundedHeap(values, 3);
        assertEquals(sorted[sorted.length - 3], run.value());
        assertTrue(run.swaps() < values.length);
    }

    @Test
    void aThousandValuesWithATinyKCostaFewerComparisonsInTheHeap() {
        int[] values = new int[1000];
        Random random = new Random(2007);
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(10000);
        }
        KthLargest.Run heap = KthLargest.byBoundedHeap(values, 10);
        KthLargest.Run quick = KthLargest.byQuickselect(values, 10);
        assertEquals(9859, heap.value());
        assertEquals(9859, quick.value());
        assertEquals(1194, heap.comparisons());
        assertEquals(2574, quick.comparisons());
        assertTrue(heap.comparisons() < quick.comparisons());
    }
}
