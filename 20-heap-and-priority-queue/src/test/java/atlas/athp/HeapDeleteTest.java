package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The fourth reading: the front leaves and the last value walks down. */
class HeapDeleteTest {

    private static HeapDelete lesson() {
        return HeapDelete.ofHeap(20, 30, 60, 50, 40, 70, 80);
    }

    @Test
    void theStartIsAHeap() {
        HeapDelete heap = lesson();
        assertTrue(heap.invariantHolds());
        assertEquals(7, heap.size());
    }

    @Test
    void theFirstPollTakesTheSmallest() {
        HeapDelete heap = lesson();
        assertEquals(20, heap.poll());
        assertArrayEquals(new int[] {30, 40, 60, 50, 80, 70}, heap.toArray());
        assertEquals(4, heap.comparisons());
        assertEquals(2, heap.swaps());
        assertTrue(heap.invariantHolds());
    }

    @Test
    void theCountsFallAsTheHeapShrinks() {
        HeapDelete heap = lesson();
        int[] comparisons = new int[7];
        for (int i = 0; i < 7; i++) {
            heap.resetCounts();
            heap.poll();
            comparisons[i] = heap.comparisons();
        }
        assertArrayEquals(new int[] {4, 4, 3, 2, 1, 0, 0}, comparisons);
    }

    @Test
    void everyPollKeepsTheRule() {
        HeapDelete heap = lesson();
        int last = Integer.MIN_VALUE;
        while (heap.size() > 0) {
            int taken = heap.poll();
            assertTrue(taken >= last);
            last = taken;
            assertTrue(heap.invariantHolds());
        }
        assertEquals(0, heap.size());
    }

    @Test
    void thePollsGiveTheValuesInOrder() {
        HeapDelete heap = lesson();
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80},
                new int[] {heap.poll(), heap.poll(), heap.poll(), heap.poll(), heap.poll(),
                    heap.poll(), heap.poll()});
        assertEquals(7, heap.polls());
    }

    @Test
    void aPairNeedsNoComparison() {
        HeapDelete pair = HeapDelete.ofHeap(5, 9);
        assertEquals(5, pair.poll());
        assertEquals(0, pair.comparisons());
        assertEquals(0, pair.swaps());
        assertArrayEquals(new int[] {9}, pair.toArray());
    }

    @Test
    void aSingleValueHeapEmptiesAtOnce() {
        HeapDelete one = HeapDelete.ofHeap(4);
        assertEquals(4, one.poll());
        assertEquals(0, one.size());
        assertTrue(one.invariantHolds());
        assertEquals(0, one.comparisons());
    }

    @Test
    void theLastPollLeavesAnEmptyArray() {
        HeapDelete heap = lesson();
        while (heap.size() > 0) {
            heap.poll();
        }
        assertArrayEquals(new int[] {}, heap.toArray());
        assertEquals(7, heap.polls());
        assertTrue(heap.invariantHolds());
    }
}
