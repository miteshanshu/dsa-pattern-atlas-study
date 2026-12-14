package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The second reading: the same shape with the comparisons turned round. */
class MaxHeapTest {

    @Test
    void theLessonArrayBreaksAtTheThirdIndex() {
        MaxHeap lesson = MaxHeap.of(50, 30, 70, 20, 40, 60, 80);
        assertFalse(lesson.invariantHolds());
        assertEquals(2, lesson.firstBreak());
    }

    @Test
    void aMaxHeapHolds() {
        MaxHeap heap = MaxHeap.of(50, 40, 30, 20, 10);
        assertTrue(heap.invariantHolds());
        assertEquals(-1, heap.firstBreak());
    }

    @Test
    void oneRepairFixesTheRoot() {
        MaxHeap broken = MaxHeap.of(50, 70, 30, 20, 10);
        broken.siftDown(0);
        assertArrayEquals(new int[] {70, 50, 30, 20, 10}, broken.toArray());
        assertTrue(broken.invariantHolds());
        assertEquals(4, broken.comparisons());
        assertEquals(1, broken.swaps());
    }

    @Test
    void aValueWalksTwoLevels() {
        MaxHeap deep = MaxHeap.of(10, 70, 60, 50, 40, 30, 20);
        deep.siftDown(0);
        assertArrayEquals(new int[] {70, 50, 60, 10, 40, 30, 20}, deep.toArray());
        assertTrue(deep.invariantHolds());
        assertEquals(2, deep.swaps());
    }

    @Test
    void aRepairOnAHeapMakesNoSwap() {
        MaxHeap ready = MaxHeap.of(50, 40, 30, 20, 10);
        ready.siftDown(0);
        assertArrayEquals(new int[] {50, 40, 30, 20, 10}, ready.toArray());
        assertEquals(2, ready.comparisons());
        assertEquals(0, ready.swaps());
    }

    @Test
    void oneRepairDoesNotFixEveryBreak() {
        MaxHeap lesson = MaxHeap.of(50, 30, 70, 20, 40, 60, 80);
        lesson.siftDown(0);
        assertArrayEquals(new int[] {70, 30, 80, 20, 40, 60, 50}, lesson.toArray());
        assertFalse(lesson.invariantHolds());
        assertEquals(2, lesson.firstBreak());
    }

    @Test
    void theIndexesAreTheSameInBothDirections() {
        assertEquals(7, MaxHeap.leftChild(3));
        assertEquals(8, MaxHeap.rightChild(3));
        assertEquals(1, MaxHeap.parent(3));
        assertEquals(MinHeap.parent(3), MaxHeap.parent(3));
        assertEquals(MinHeap.leftChild(5), MaxHeap.leftChild(5));
    }

    @Test
    void theTwoDirectionsBreakInDifferentPlaces() {
        assertEquals(1, MinHeap.of(50, 30, 70, 20, 40, 60, 80).firstBreak());
        assertEquals(2, MaxHeap.of(50, 30, 70, 20, 40, 60, 80).firstBreak());
    }

    @Test
    void aLeafNeedsNoComparison() {
        MaxHeap leaf = MaxHeap.of(3, 2, 1);
        leaf.siftDown(2);
        assertEquals(0, leaf.comparisons());
        assertEquals(0, leaf.swaps());
    }

    @Test
    void anEmptyHeapHoldsAndRepairsToNothing() {
        MaxHeap empty = MaxHeap.of();
        assertEquals(0, empty.size());
        assertTrue(empty.invariantHolds());
        empty.siftDown(0);
        assertArrayEquals(new int[] {}, empty.toArray());
    }
}
