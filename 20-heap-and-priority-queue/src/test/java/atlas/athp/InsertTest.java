package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

/** The third reading: a value that goes at the end and walks up. */
class InsertTest {

    @Test
    void aPushOnAnEmptyHeapMakesNoComparison() {
        HeapInsert heap = HeapInsert.empty();
        heap.push(50);
        assertEquals(0, heap.comparisons());
        assertEquals(0, heap.swaps());
        assertEquals(1, heap.size());
        assertEquals(50, heap.peek());
    }

    @Test
    void aSmallerValueWalksUpOnce() {
        HeapInsert heap = HeapInsert.empty();
        heap.push(50);
        heap.resetCounts();
        heap.push(30);
        assertArrayEquals(new int[] {30, 50}, heap.toArray());
        assertEquals(1, heap.comparisons());
        assertEquals(1, heap.swaps());
    }

    @Test
    void aLargerValueStopsAtOnce() {
        HeapInsert heap = HeapInsert.empty();
        heap.push(50);
        heap.push(30);
        heap.resetCounts();
        heap.push(70);
        assertArrayEquals(new int[] {30, 50, 70}, heap.toArray());
        assertEquals(1, heap.comparisons());
        assertEquals(0, heap.swaps());
    }

    @Test
    void aValueWalksToTheRoot() {
        HeapInsert heap = HeapInsert.empty();
        heap.push(50);
        heap.push(30);
        heap.push(70);
        heap.resetCounts();
        heap.push(20);
        assertArrayEquals(new int[] {20, 30, 70, 50}, heap.toArray());
        assertEquals(2, heap.comparisons());
        assertEquals(2, heap.swaps());
    }

    @Test
    void theWholeStreamEndsAsAHeap() {
        HeapInsert heap = HeapInsert.empty();
        for (int value : new int[] {50, 30, 70, 20, 40, 60, 80}) {
            heap.push(value);
        }
        assertArrayEquals(new int[] {20, 30, 60, 50, 40, 70, 80}, heap.toArray());
        assertTrue(heap.invariantHolds());
        assertEquals(20, heap.peek());
        assertEquals(7, heap.size());
    }

    @Test
    void theSmallestPushWalksEveryLevel() {
        HeapInsert heap = HeapInsert.empty();
        for (int value : new int[] {50, 30, 70, 20, 40, 60, 80}) {
            heap.push(value);
        }
        heap.resetCounts();
        heap.push(5);
        assertArrayEquals(new int[] {5, 20, 60, 30, 40, 70, 80, 50}, heap.toArray());
        assertEquals(3, heap.comparisons());
        assertEquals(3, heap.swaps());
    }

    @Test
    void anEqualParentStopsTheWalk() {
        HeapInsert heap = HeapInsert.empty();
        for (int value : new int[] {50, 30, 70, 20, 40, 60, 80, 5}) {
            heap.push(value);
        }
        heap.resetCounts();
        heap.push(5);
        assertArrayEquals(new int[] {5, 5, 60, 20, 40, 70, 80, 50, 30}, heap.toArray());
        assertEquals(3, heap.comparisons());
        assertEquals(2, heap.swaps());
        assertTrue(heap.invariantHolds());
    }

    @Test
    void theArrayGrowsWithoutLosingValues() {
        HeapInsert heap = HeapInsert.empty();
        for (int value = 20; value >= 1; value--) {
            heap.push(value);
        }
        assertEquals(20, heap.size());
        assertTrue(heap.invariantHolds());
        assertEquals(1, heap.peek());
        int[] values = heap.toArray();
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        for (int i = 0; i < 20; i++) {
            assertEquals(i + 1, sorted[i]);
        }
    }

    @Test
    void theRootNeverWalks() {
        HeapInsert heap = HeapInsert.empty();
        heap.push(5);
        heap.resetCounts();
        heap.siftUp(0);
        assertEquals(0, heap.comparisons());
        assertEquals(0, heap.swaps());
    }
}
