package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

/** The first reading: the invariant, the array indexes it uses, and one repair down a path. */
class HeapTest {

    @Test
    void theLessonArrayBreaksAtTheSecondIndex() {
        MinHeap lesson = MinHeap.of(50, 30, 70, 20, 40, 60, 80);
        assertFalse(lesson.invariantHolds());
        assertEquals(1, lesson.firstBreak());
    }

    @Test
    void aHeapHolds() {
        MinHeap heap = MinHeap.of(10, 20, 30, 40, 50);
        assertTrue(heap.invariantHolds());
        assertEquals(-1, heap.firstBreak());
    }

    @Test
    void theArrayIndexesNameTheChildrenAndTheParent() {
        assertEquals(7, MinHeap.leftChild(3));
        assertEquals(8, MinHeap.rightChild(3));
        assertEquals(1, MinHeap.parent(3));
        assertEquals(0, MinHeap.parent(1));
        assertEquals(0, MinHeap.parent(2));
    }

    @Test
    void aRepairOnAHeapMakesNoSwap() {
        MinHeap ready = MinHeap.of(10, 20, 30, 40, 50);
        ready.siftDown(0);
        assertArrayEquals(new int[] {10, 20, 30, 40, 50}, ready.toArray());
        assertEquals(2, ready.comparisons());
        assertEquals(0, ready.swaps());
    }

    @Test
    void oneRepairFixesTheRoot() {
        MinHeap broken = MinHeap.of(30, 10, 20, 40, 50);
        broken.siftDown(0);
        assertArrayEquals(new int[] {10, 30, 20, 40, 50}, broken.toArray());
        assertTrue(broken.invariantHolds());
        assertEquals(4, broken.comparisons());
        assertEquals(1, broken.swaps());
    }

    @Test
    void aValueCanWalkTwoLevels() {
        MinHeap deep = MinHeap.of(90, 20, 30, 40, 50, 60, 70);
        deep.siftDown(0);
        assertArrayEquals(new int[] {20, 40, 30, 90, 50, 60, 70}, deep.toArray());
        assertTrue(deep.invariantHolds());
        assertEquals(2, deep.swaps());
    }

    @Test
    void oneRepairDoesNotFixEveryBreak() {
        MinHeap lesson = MinHeap.of(50, 30, 70, 20, 40, 60, 80);
        lesson.siftDown(0);
        assertArrayEquals(new int[] {30, 20, 70, 50, 40, 60, 80}, lesson.toArray());
        assertFalse(lesson.invariantHolds());
        assertEquals(1, lesson.firstBreak());
        assertEquals(4, lesson.comparisons());
        assertEquals(2, lesson.swaps());
    }

    @Test
    void aLeafNeedsNoComparison() {
        MinHeap leaf = MinHeap.of(1, 2, 3);
        leaf.siftDown(2);
        assertEquals(0, leaf.comparisons());
        assertEquals(0, leaf.swaps());
    }

    @Test
    void anEmptyHeapHoldsAndRepairsToNothing() {
        MinHeap empty = MinHeap.of();
        assertEquals(0, empty.size());
        assertTrue(empty.invariantHolds());
        empty.siftDown(0);
        assertEquals(0, empty.comparisons());
        assertArrayEquals(new int[] {}, empty.toArray());
    }

    @Test
    void theCountersClearBetweenRepairs() {
        MinHeap heap = MinHeap.of(30, 10, 20, 40, 50);
        heap.siftDown(0);
        heap.resetCounts();
        assertEquals(0, heap.comparisons());
        assertEquals(0, heap.swaps());
        assertTrue(Arrays.equals(new int[] {10, 30, 20, 40, 50}, heap.toArray()));
    }
}
