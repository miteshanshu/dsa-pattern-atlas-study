package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The sixth reading: build the max heap, then take the top off until nothing is left. */
class HeapSortTest {

    @Test
    void theDescendingArrayIsAlreadyAMaxHeapSoTheBuildMakesNoSwap() {
        HeapSort sort = HeapSort.of(80, 70, 60, 50, 40, 30, 20).sort();
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, sort.toArray());
        assertEquals(6, sort.buildComparisons());
        assertEquals(0, sort.buildSwaps());
        assertEquals(12, sort.extractionComparisons());
        assertEquals(11, sort.extractionSwaps());
    }

    @Test
    void theMixedArraySortsToTheSameOrderWithAFourSwapBuild() {
        HeapSort sort = HeapSort.of(50, 30, 70, 20, 40, 60, 80).sort();
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, sort.toArray());
        assertEquals(8, sort.buildComparisons());
        assertEquals(4, sort.buildSwaps());
        assertEquals(10, sort.extractionComparisons());
        assertEquals(11, sort.extractionSwaps());
    }

    @Test
    void theAscendingArrayCostsTheMostBecauseItIsAMinHeap() {
        HeapSort sort = HeapSort.of(20, 30, 40, 50, 60, 70, 80).sort();
        assertArrayEquals(new int[] {20, 30, 40, 50, 60, 70, 80}, sort.toArray());
        assertEquals(21, sort.comparisons());
        assertEquals(16, sort.swaps());
        assertEquals(8, sort.buildComparisons());
        assertEquals(4, sort.buildSwaps());
    }

    @Test
    void repeatedValuesKeepTheirCounts() {
        HeapSort sort = HeapSort.of(4, 4, 2, 2, 2, 9).sort();
        assertArrayEquals(new int[] {2, 2, 2, 4, 4, 9}, sort.toArray());
        assertEquals(6, sort.buildComparisons());
        assertEquals(2, sort.buildSwaps());
        assertEquals(15, sort.comparisons());
        assertEquals(9, sort.swaps());
    }

    @Test
    void aSingleValueAndAnEmptyArrayNeedNoWork() {
        HeapSort single = HeapSort.of(7).sort();
        assertArrayEquals(new int[] {7}, single.toArray());
        assertEquals(0, single.comparisons());
        assertEquals(0, single.swaps());
        assertEquals(0, single.extractions());
        HeapSort empty = HeapSort.of().sort();
        assertArrayEquals(new int[0], empty.toArray());
        assertEquals(0, empty.comparisons());
        assertTrue(empty.isSorted());
    }

    @Test
    void everyExtractionMovesOneValueIntoItsPlace() {
        HeapSort sort = HeapSort.of(9, 3, 7, 1, 8, 2).sort();
        assertEquals(5, sort.extractions());
        assertTrue(sort.extractionSwaps() >= 5);
        assertTrue(sort.isSorted());
    }

    @Test
    void theFirstRepairIndexIsTheLastNodeWithAChild() {
        assertEquals(2, HeapSort.of(80, 70, 60, 50, 40, 30, 20).firstRepairIndex());
        assertEquals(-1, HeapSort.of(7).firstRepairIndex());
        assertEquals(-1, HeapSort.of().firstRepairIndex());
    }

    @Test
    void randomArraysComeOutSorted() {
        Random random = new Random(2006);
        for (int trial = 0; trial < 200; trial++) {
            int[] values = new int[random.nextInt(41)];
            for (int i = 0; i < values.length; i++) {
                values[i] = random.nextInt(100) - 50;
            }
            int[] expected = values.clone();
            Arrays.sort(expected);
            HeapSort sort = HeapSort.of(values).sort();
            assertArrayEquals(expected, sort.toArray());
            assertTrue(sort.comparisons() >= 0);
            assertEquals(values.length == 0 ? 0 : values.length - 1, sort.extractions());
        }
    }

    @Test
    void theThousandValueSortStaysUnderTwiceNLogN() {
        int[] values = new int[1000];
        Random random = new Random(2006);
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(10000);
        }
        HeapSort sort = HeapSort.of(values).sort();
        assertTrue(sort.isSorted());
        assertEquals(1928, sort.buildComparisons());
        assertEquals(787, sort.buildSwaps());
        assertEquals(16958, sort.comparisons());
        assertEquals(9147, sort.swaps());
        assertTrue(sort.comparisons() < 2.0 * values.length * (Math.log(values.length) / Math.log(2)));
    }
}
