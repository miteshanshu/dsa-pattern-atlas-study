package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

/** The fifth reading: one pass over the nodes that have children, from the bottom up. */
class HeapBuildTest {

    @Test
    void theFirstRepairIndexIsTheLastNodeWithAChild() {
        assertEquals(2, HeapBuild.of(80, 70, 60, 50, 40, 30, 20).firstRepairIndex());
        assertEquals(-1, HeapBuild.of(7).firstRepairIndex());
        assertEquals(-1, HeapBuild.of().firstRepairIndex());
    }

    @Test
    void theDescendingArrayBuildsInThreeRepairs() {
        HeapBuild heap = HeapBuild.of(80, 70, 60, 50, 40, 30, 20).buildBottomUp();
        assertArrayEquals(new int[] {20, 40, 30, 50, 70, 80, 60}, heap.toArray());
        assertEquals(3, heap.repairs());
        assertEquals(8, heap.comparisons());
        assertEquals(4, heap.swaps());
        assertTrue(heap.invariantHolds());
    }

    @Test
    void theMixedArrayBuildsWithTheSameCounts() {
        HeapBuild heap = HeapBuild.of(50, 30, 70, 20, 40, 60, 80).buildBottomUp();
        assertArrayEquals(new int[] {20, 30, 60, 50, 40, 70, 80}, heap.toArray());
        assertEquals(3, heap.repairs());
        assertEquals(8, heap.comparisons());
        assertEquals(4, heap.swaps());
    }

    @Test
    void aSingleValueNeedsNoRepair() {
        HeapBuild heap = HeapBuild.of(7).buildBottomUp();
        assertEquals(0, heap.repairs());
        assertEquals(0, heap.comparisons());
        assertArrayEquals(new int[] {7}, heap.toArray());
    }

    @Test
    void anEmptyArrayNeedsNoRepair() {
        HeapBuild heap = HeapBuild.of().buildBottomUp();
        assertEquals(0, heap.repairs());
        assertEquals(0, heap.comparisons());
        assertArrayEquals(new int[] {}, heap.toArray());
    }

    @Test
    void aPairIsRepairedOnce() {
        HeapBuild heap = HeapBuild.of(3, 2).buildBottomUp();
        assertEquals(1, heap.repairs());
        assertArrayEquals(new int[] {2, 3}, heap.toArray());
    }

    @Test
    void theBuildKeepsEveryValue() {
        int[] values = {9, 4, 7, 1, 8, 2, 6, 3, 5};
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        HeapBuild heap = HeapBuild.of(values).buildBottomUp();
        int[] built = heap.toArray();
        Arrays.sort(built);
        assertArrayEquals(sorted, built);
    }

    @Test
    void aSecondBuildChangesNothing() {
        HeapBuild heap = HeapBuild.of(50, 30, 70, 20, 40, 60, 80).buildBottomUp();
        heap.buildBottomUp();
        assertEquals(0, heap.swaps());
        assertArrayEquals(new int[] {20, 30, 60, 50, 40, 70, 80}, heap.toArray());
    }

    @Test
    void theCountersRestartOnEachBuild() {
        HeapBuild heap = HeapBuild.of(50, 30, 70, 20, 40, 60, 80);
        heap.buildBottomUp();
        assertEquals(8, heap.comparisons());
        heap.buildBottomUp();
        assertEquals(6, heap.comparisons());
    }
}
