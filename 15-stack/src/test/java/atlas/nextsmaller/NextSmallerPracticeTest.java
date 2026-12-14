package atlas.nextsmaller;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class NextSmallerPracticeTest {
    @Test
    void boundarySubarraysMatchTheOfficialExample() {
        assertEquals(6, Q3113.numberOfSubarrays(new int[] {1, 4, 3, 3, 2}));
        assertEquals(10, Q3113.numberOfSubarrays(new int[] {1, 1, 1, 1}));
    }

    @Test
    void oneElementCountsOnce() {
        assertEquals(1, Q3113.numberOfSubarrays(new int[] {7}));
        assertEquals(4, Q3113.numberOfSubarrays(new int[] {2, 2, 1}));
    }

    @Test
    void boundarySubarraysOnRandomArraysMatchTheStatement() {
        Random random = new Random(3113);
        for (int round = 0; round < 120; round++) {
            int[] nums = new int[1 + random.nextInt(7)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = 1 + random.nextInt(4);
            }
            assertEquals(NsOracle.boundarySubarrays(nums), Q3113.numberOfSubarrays(nums), java.util.Arrays.toString(nums));
        }
    }

    @Test
    void theCompetitiveSubsequenceMatchesTheOfficialExamples() {
        assertArrayEquals(new int[] {2, 6}, Q1673.mostCompetitive(new int[] {3, 5, 2, 6}, 2));
        assertArrayEquals(new int[] {2, 3, 3, 4}, Q1673.mostCompetitive(new int[] {2, 4, 3, 3, 5, 4, 9, 6}, 4));
    }

    @Test
    void askingForTheWholeArrayReturnsIt() {
        int[] nums = {5, 1, 4, 2};
        assertArrayEquals(nums, Q1673.mostCompetitive(nums, 4));
        assertArrayEquals(new int[] {1}, Q1673.mostCompetitive(new int[] {5, 1, 4, 2}, 1));
    }

    @Test
    void theCompetitiveSubsequenceOnRandomArraysMatchesEveryChoice() {
        Random random = new Random(1673);
        for (int round = 0; round < 120; round++) {
            int[] nums = new int[1 + random.nextInt(8)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(6);
            }
            int k = 1 + random.nextInt(nums.length);
            assertArrayEquals(NsOracle.mostCompetitive(nums, k), Q1673.mostCompetitive(nums, k),
                    java.util.Arrays.toString(nums) + " k " + k);
        }
    }
}
