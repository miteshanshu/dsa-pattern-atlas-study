package atlas.atdailytemp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class DtPracticeTest {
    @Test
    void applyOperationsOfficialExamples() {
        assertEquals(81, Q2818.maxScore(new int[] {8, 3, 9, 3, 8}, 2));
        assertEquals(4788, Q2818.maxScore(new int[] {19, 12, 14, 6, 10, 18}, 3));
    }

    @Test
    void primeScoresCountDistinctFactors() {
        int[] scores = Q2818.primeScores(new int[] {300, 8, 9, 3, 2, 1});
        assertEquals(3, scores[0]);
        assertEquals(1, scores[1]);
        assertEquals(1, scores[2]);
        assertEquals(1, scores[3]);
        assertEquals(1, scores[4]);
        assertEquals(0, scores[5]);
    }

    @Test
    void applyOperationsMatchesEverySetOfSubarrays() {
        Random random = new Random(2818);
        for (int t = 0; t < 60; t++) {
            int n = 1 + random.nextInt(4);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) {
                nums[i] = 1 + random.nextInt(12);
            }
            int k = 1 + random.nextInt(2);
            assertEquals(TempOracle.maxScore(nums, k), Q2818.maxScore(nums, k));
        }
    }

    @Test
    void shortestRemovalOfficialExamples() {
        assertEquals(3, Q1574.findLengthOfShortestSubarray(new int[] {1, 2, 3, 10, 4, 2, 3, 5}));
        assertEquals(4, Q1574.findLengthOfShortestSubarray(new int[] {5, 4, 3, 2, 1}));
        assertEquals(0, Q1574.findLengthOfShortestSubarray(new int[] {1, 2, 3}));
    }

    @Test
    void shortestRemovalMatchesEverySubarray() {
        Random random = new Random(1574);
        for (int t = 0; t < 200; t++) {
            int n = 1 + random.nextInt(8);
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = random.nextInt(5);
            }
            assertEquals(TempOracle.shortestRemoval(arr), Q1574.findLengthOfShortestSubarray(arr));
        }
    }

    @Test
    void shortestRemovalOnTwoElements() {
        assertEquals(1, Q1574.findLengthOfShortestSubarray(new int[] {2, 1}));
        assertEquals(0, Q1574.findLengthOfShortestSubarray(new int[] {1, 1}));
        assertEquals(0, Q1574.findLengthOfShortestSubarray(new int[] {7}));
    }
}
