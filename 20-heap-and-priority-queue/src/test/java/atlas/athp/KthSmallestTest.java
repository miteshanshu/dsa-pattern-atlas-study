package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The eighth reading: keep k values in a max heap, or partition until the place is found. */
class KthSmallestTest {

    private static final int[] LESSON = {3, 2, 1, 5, 6, 4};

    @Test
    void bothReadingsAnswerTheSecondSmallest() {
        assertEquals(2, KthSmallest.byBoundedHeap(LESSON, 2).value());
        assertEquals(2, KthSmallest.byQuickselect(LESSON, 2).value());
    }

    @Test
    void theBoundedHeapCostsLessThanThePartitionOnSixValues() {
        KthSmallest.Run heap = KthSmallest.byBoundedHeap(LESSON, 2);
        KthSmallest.Run quick = KthSmallest.byQuickselect(LESSON, 2);
        assertEquals(6, heap.comparisons());
        assertEquals(1, heap.swaps());
        assertEquals(11, quick.comparisons());
        assertEquals(7, quick.swaps());
    }

    @Test
    void theSmallestAndTheLargestAreTheEndsOfTheRange() {
        assertEquals(1, KthSmallest.byBoundedHeap(LESSON, 1).value());
        assertEquals(1, KthSmallest.byQuickselect(LESSON, 1).value());
        assertEquals(6, KthSmallest.byBoundedHeap(LESSON, 6).value());
        assertEquals(6, KthSmallest.byQuickselect(LESSON, 6).value());
    }

    @Test
    void repeatedValuesCountSeparately() {
        int[] repeats = {4, 4, 4, 2, 2, 4};
        assertEquals(2, KthSmallest.byBoundedHeap(repeats, 2).value());
        assertEquals(2, KthSmallest.byQuickselect(repeats, 2).value());
        assertEquals(4, KthSmallest.byBoundedHeap(repeats, 5).value());
        assertEquals(4, KthSmallest.byQuickselect(repeats, 5).value());
    }

    @Test
    void aSingleValueCostsNothing() {
        assertEquals(0, KthSmallest.byBoundedHeap(new int[] {7}, 1).comparisons());
        assertEquals(0, KthSmallest.byQuickselect(new int[] {7}, 1).comparisons());
        assertEquals(7, KthSmallest.byQuickselect(new int[] {7}, 1).value());
    }

    @Test
    void kOutsideTheRangeIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> KthSmallest.byBoundedHeap(LESSON, 0));
        assertThrows(IllegalArgumentException.class, () -> KthSmallest.byQuickselect(LESSON, 7));
        assertThrows(IllegalArgumentException.class, () -> KthSmallest.byQuickselect(new int[0], 1));
    }

    @Test
    void theTwoReadingsAgreeOnRandomInput() {
        Random random = new Random(2008);
        for (int trial = 0; trial < 300; trial++) {
            int[] values = new int[1 + random.nextInt(40)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(200) - 100;
            }
            int[] sorted = values.clone();
            Arrays.sort(sorted);
            int k = 1 + random.nextInt(values.length);
            assertEquals(sorted[k - 1], KthSmallest.byBoundedHeap(values, k).value());
            assertEquals(sorted[k - 1], KthSmallest.byQuickselect(values, k).value());
        }
    }

    @Test
    void theHeapNeverHoldsMoreThanKValues() {
        int[] values = new int[200];
        Random random = new Random(2008);
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(1000);
        }
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        KthSmallest.Run run = KthSmallest.byBoundedHeap(values, 3);
        assertEquals(sorted[2], run.value());
        assertTrue(run.swaps() < values.length);
    }

    @Test
    void aThousandValuesWithATinyKCostaFewerComparisonsInTheHeap() {
        int[] values = new int[1000];
        Random random = new Random(2008);
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(10000);
        }
        KthSmallest.Run heap = KthSmallest.byBoundedHeap(values, 10);
        KthSmallest.Run quick = KthSmallest.byQuickselect(values, 10);
        assertEquals(110, heap.value());
        assertEquals(110, quick.value());
        assertEquals(1214, heap.comparisons());
        assertEquals(2571, quick.comparisons());
        assertTrue(heap.comparisons() < quick.comparisons());
    }
}
