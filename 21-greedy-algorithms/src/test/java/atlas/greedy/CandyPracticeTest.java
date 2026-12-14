package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class CandyPracticeTest {

    @Test
    void theMountainExamples() {
        assertFalse(Q941.validMountainArray(new int[] {2, 1}));
        assertFalse(Q941.validMountainArray(new int[] {3, 5, 5}));
        assertTrue(Q941.validMountainArray(new int[] {0, 3, 2, 1}));
    }

    @Test
    void aMountainNeedsBothSlopes() {
        assertFalse(Q941.validMountainArray(new int[] {1, 2, 3, 4}));
        assertFalse(Q941.validMountainArray(new int[] {4, 3, 2, 1}));
        assertFalse(Q941.validMountainArray(new int[] {1, 2}));
        assertTrue(Q941.validMountainArray(new int[] {1, 3, 2}));
    }

    @Test
    void theWiggleExamples() {
        assertEquals(6, Q376.wiggleMaxLength(new int[] {1, 7, 4, 9, 2, 5}));
        assertEquals(7, Q376.wiggleMaxLength(new int[] {1, 17, 5, 10, 13, 15, 10, 5, 16, 8}));
        assertEquals(2, Q376.wiggleMaxLength(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9}));
    }

    @Test
    void shortSequencesAreWigglesWhenTheyDiffer() {
        assertEquals(1, Q376.wiggleMaxLength(new int[] {1}));
        assertEquals(2, Q376.wiggleMaxLength(new int[] {1, 2}));
        assertEquals(1, Q376.wiggleMaxLength(new int[] {2, 2}));
    }

    @Test
    void theWiggleMatchesASearch() {
        Random random = new Random(2112);
        for (int trial = 0; trial < 300; trial++) {
            int[] nums = new int[1 + random.nextInt(9)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(6);
            }
            assertEquals(Q376.brute(nums), Q376.wiggleMaxLength(nums), "wiggle");
        }
    }

    @Test
    void theMountainMatchesASearch() {
        Random random = new Random(2113);
        for (int trial = 0; trial < 300; trial++) {
            int[] arr = new int[1 + random.nextInt(7)];
            for (int i = 0; i < arr.length; i++) {
                arr[i] = random.nextInt(6);
            }
            assertEquals(Q941.brute(arr), Q941.validMountainArray(arr), "mountain");
        }
    }
}
