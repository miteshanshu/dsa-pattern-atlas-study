package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The ninth reading: order the counts in a heap, or drop them into the bucket of their own size. */
class TopFrequentTest {

    @Test
    void bothReadingsAnswerTheTwoMostFrequent() {
        int[] values = {1, 1, 1, 2, 2, 3};
        assertArrayEquals(new int[] {1, 2}, TopFrequent.byHeap(values, 2).values());
        assertArrayEquals(new int[] {1, 2}, TopFrequent.byBuckets(values, 2).values());
    }

    @Test
    void theHeapOrdersTheCountsAndTheBucketsPlaceThem() {
        int[] values = {1, 1, 1, 2, 2, 3};
        TopFrequent.Run heap = TopFrequent.byHeap(values, 2);
        TopFrequent.Run buckets = TopFrequent.byBuckets(values, 2);
        assertEquals(2, heap.comparisons());
        assertEquals(5, heap.moves());
        assertEquals(0, buckets.comparisons());
        assertEquals(5, buckets.moves());
    }

    @Test
    void aTiePutsTheSmallerValueFirst() {
        int[] values = {4, 4, 6, 6, 8};
        assertArrayEquals(new int[] {4, 6}, TopFrequent.byHeap(values, 2).values());
        assertArrayEquals(new int[] {4, 6}, TopFrequent.byBuckets(values, 2).values());
    }

    @Test
    void askingForEveryValueGivesEveryValue() {
        int[] values = {1, 1, 2, 2, 3};
        assertArrayEquals(new int[] {1, 2, 3}, TopFrequent.byHeap(values, 3).values());
        assertArrayEquals(new int[] {1, 2, 3}, TopFrequent.byBuckets(values, 3).values());
    }

    @Test
    void aSingleValueNeedsNoComparison() {
        assertEquals(0, TopFrequent.byHeap(new int[] {7, 7}, 1).comparisons());
        assertArrayEquals(new int[] {7}, TopFrequent.byBuckets(new int[] {7, 7}, 1).values());
    }

    @Test
    void kOutsideTheDistinctCountIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> TopFrequent.byHeap(new int[] {1, 2}, 3));
        assertThrows(IllegalArgumentException.class, () -> TopFrequent.byBuckets(new int[] {1, 2}, 0));
        assertThrows(IllegalArgumentException.class, () -> TopFrequent.byHeap(new int[0], 1));
    }

    @Test
    void theTwoReadingsAgreeOnRandomInput() {
        Random random = new Random(2009);
        for (int trial = 0; trial < 300; trial++) {
            int[] values = new int[1 + random.nextInt(40)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(12);
            }
            int distinct = (int) Arrays.stream(values).distinct().count();
            int k = 1 + random.nextInt(distinct);
            assertArrayEquals(TopFrequent.byBuckets(values, k).values(), TopFrequent.byHeap(values, k).values());
        }
    }

    @Test
    void theAnswerIsTheKMostFrequentValuesByCount() {
        Random random = new Random(2009);
        for (int trial = 0; trial < 200; trial++) {
            int[] values = new int[1 + random.nextInt(30)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(8);
            }
            int distinct = (int) Arrays.stream(values).distinct().count();
            int k = 1 + random.nextInt(distinct);
            int[] got = TopFrequent.byHeap(values, k).values();
            int[] counts = new int[8];
            for (int value : values) {
                counts[value]++;
            }
            int previousCount = Integer.MAX_VALUE;
            int previousValue = Integer.MIN_VALUE;
            for (int value : got) {
                if (counts[value] == previousCount) {
                    assertEquals(true, value > previousValue);
                } else {
                    assertEquals(true, counts[value] < previousCount);
                }
                previousCount = counts[value];
                previousValue = value;
            }
        }
    }

    @Test
    void aThousandValuesWithATinyKCostFewComparisons() {
        int[] values = new int[1000];
        Random random = new Random(2009);
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(200);
        }
        TopFrequent.Run heap = TopFrequent.byHeap(values, 10);
        TopFrequent.Run buckets = TopFrequent.byBuckets(values, 10);
        assertArrayEquals(buckets.values(), heap.values());
        assertEquals(339, heap.comparisons());
        assertEquals(111, heap.moves());
        assertEquals(207, buckets.moves());
    }
}
