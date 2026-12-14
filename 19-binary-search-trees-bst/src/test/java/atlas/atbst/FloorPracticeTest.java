package atlas.atbst;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** The ninth row's practice: the two ends of a value's range in a sorted array. */
class FloorPracticeTest {

    private static int[] official() {
        return new int[] {5, 7, 7, 8, 8, 10};
    }

    @Test
    void theOfficialExamplesOfSearchRange() {
        assertArrayEquals(new int[] {3, 4}, Q34.searchRange(official(), 8));
        assertArrayEquals(new int[] {-1, -1}, Q34.searchRange(official(), 6));
        assertArrayEquals(new int[] {-1, -1}, Q34.searchRange(new int[] {}, 0));
    }

    @Test
    void aValueAbsentGivesMinusOne() {
        assertArrayEquals(new int[] {-1, -1}, Q34.searchRange(official(), 11));
        assertArrayEquals(new int[] {-1, -1}, Q34.searchRange(official(), 4));
        assertArrayEquals(new int[] {0, 0}, Q34.searchRange(new int[] {1}, 1));
        assertArrayEquals(new int[] {-1, -1}, Q34.searchRange(new int[] {1}, 2));
    }

    @Test
    void theRangeAgreesWithALinearScan() {
        Random random = new Random(34);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(15);
            int[] nums = new int[size];
            for (int i = 0; i < size; i++) {
                nums[i] = random.nextInt(10);
            }
            Arrays.sort(nums);
            int target = random.nextInt(12);
            int first = -1;
            int last = -1;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == target) {
                    if (first < 0) {
                        first = i;
                    }
                    last = i;
                }
            }
            assertArrayEquals(new int[] {first, last}, Q34.searchRange(nums, target), Arrays.toString(nums) + " " + target);
        }
    }

    @Test
    void theOfficialExamplesOfSearchInsert() {
        assertEquals(2, Q35.searchInsert(new int[] {1, 3, 5, 6}, 5));
        assertEquals(1, Q35.searchInsert(new int[] {1, 3, 5, 6}, 2));
        assertEquals(4, Q35.searchInsert(new int[] {1, 3, 5, 6}, 7));
        assertEquals(0, Q35.searchInsert(new int[] {1, 3, 5, 6}, 0));
    }

    @Test
    void theInsertPositionIsTheCeilingIndex() {
        Random random = new Random(35);
        for (int round = 0; round < 200; round++) {
            int size = random.nextInt(15);
            int[] nums = new int[size];
            for (int i = 0; i < size; i++) {
                nums[i] = random.nextInt(20);
            }
            Arrays.sort(nums);
            int target = random.nextInt(22);
            int smaller = 0;
            for (int value : nums) {
                if (value < target) {
                    smaller++;
                }
            }
            assertEquals(smaller, Q35.searchInsert(nums, target), Arrays.toString(nums) + " " + target);
            assertEquals(Q34.lowerBound(nums, target), Q35.searchInsert(nums, target));
        }
    }

    @Test
    void anEmptyArrayAndTheEnds() {
        assertEquals(0, Q35.searchInsert(new int[] {}, 5));
        assertEquals(0, Q35.searchInsert(new int[] {10, 20}, 5));
        assertEquals(2, Q35.searchInsert(new int[] {10, 20}, 25));
        assertEquals(1, Q35.searchInsert(new int[] {10, 20}, 20));
    }

    @Test
    void duplicatesSitAfterTheInsertPosition() {
        int[] nums = {1, 3, 3, 3, 7};
        assertEquals(1, Q35.searchInsert(nums, 3));
        assertArrayEquals(new int[] {1, 3}, Q34.searchRange(nums, 3));
        List<Integer> order = new ArrayList<>();
        for (int value : nums) {
            order.add(value);
        }
        assertEquals(3, order.get(Q35.searchInsert(nums, 3)));
    }
}
