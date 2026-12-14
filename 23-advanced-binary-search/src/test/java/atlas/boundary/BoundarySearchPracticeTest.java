package atlas.boundary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BoundarySearchPracticeTest {
    @Test
    void maximumCountOnTheOfficialExamples() {
        assertEquals(3, Q2529.maximumCount(new int[] {-2, -1, -1, 1, 2, 3}));
        assertEquals(3, Q2529.maximumCount(new int[] {-3, -2, -1, 0, 0, 1, 2}));
        assertEquals(4, Q2529.maximumCount(new int[] {5, 20, 66, 1314}));
    }

    @Test
    void maximumCountKeepsZeroOutOfBothCounts() {
        assertEquals(0, Q2529.maximumCount(new int[] {0}));
        assertEquals(0, Q2529.maximumCount(new int[] {0, 0, 0}));
        assertEquals(2, Q2529.maximumCount(new int[] {-1, -1, 0, 0}));
    }

    @Test
    void hIndexOnTheOfficialExamples() {
        assertEquals(3, Q275.hIndex(new int[] {0, 1, 3, 5, 6}));
        assertEquals(2, Q275.hIndex(new int[] {1, 2, 100}));
    }

    @Test
    void hIndexOnTheEdges() {
        assertEquals(0, Q275.hIndex(new int[] {0}));
        assertEquals(1, Q275.hIndex(new int[] {100}));
        assertEquals(0, Q275.hIndex(new int[] {0, 0, 0}));
    }

    @Test
    void maximumCountAgreesWithACountOnRandomSortedArrays() {
        Random random = new Random(2302);
        for (int trial = 0; trial < 400; trial++) {
            int n = 1 + random.nextInt(40);
            int[] nums = new int[n];
            int value = -20;
            for (int i = 0; i < n; i++) {
                value += random.nextInt(3);
                nums[i] = value;
            }
            int negatives = 0;
            int positives = 0;
            for (int x : nums) {
                if (x < 0) { negatives++; }
                if (x > 0) { positives++; }
            }
            assertEquals(Math.max(negatives, positives), Q2529.maximumCount(nums), "trial " + trial);
        }
    }

    @Test
    void hIndexAgreesWithAWalkFromTheTopOnRandomSortedArrays() {
        Random random = new Random(2303);
        for (int trial = 0; trial < 400; trial++) {
            int n = 1 + random.nextInt(40);
            int[] citations = new int[n];
            int value = 0;
            for (int i = 0; i < n; i++) {
                value += random.nextInt(4);
                citations[i] = value;
            }
            int expected = 0;
            for (int h = n; h >= 1; h--) {
                if (citations[n - h] >= h) { expected = h; break; }
            }
            assertEquals(expected, Q275.hIndex(citations), "trial " + trial);
        }
    }
}
