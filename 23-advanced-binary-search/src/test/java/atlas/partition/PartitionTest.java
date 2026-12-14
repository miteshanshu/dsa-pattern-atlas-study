package atlas.partition;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PartitionTest {

    @Test
    void medianOfAnOddTotal() {
        assertEquals(2.0, Median.findMedianSortedArrays(new int[] {1, 3}, new int[] {2}), 1e-9);
    }

    @Test
    void medianOfAnEvenTotal() {
        assertEquals(2.5, Median.findMedianSortedArrays(new int[] {1, 2}, new int[] {3, 4}), 1e-9);
    }

    @Test
    void medianWhenOneArrayIsEmpty() {
        assertEquals(1.0, Median.findMedianSortedArrays(new int[] {}, new int[] {1}), 1e-9);
        assertEquals(2.0, Median.findMedianSortedArrays(new int[] {1, 2, 3}, new int[] {}), 1e-9);
    }

    @Test
    void medianWhenTheArraysDoNotInterleave() {
        assertEquals(6.0, Median.findMedianSortedArrays(new int[] {1, 2}, new int[] {6, 7, 8}), 1e-9);
    }

    @Test
    void medianWithNegatives() {
        assertEquals(-3.0, Median.findMedianSortedArrays(new int[] {-5, -1}, new int[] {-3}), 1e-9);
    }
}
