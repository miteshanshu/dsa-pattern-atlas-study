package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings of the ninth row. */
class TopFrequentPracticeTest {

    @Test
    void oneRemovalLeavesTheFrequentValue() {
        assertEquals(1, Q1481.findLeastNumOfUniqueInts(new int[] {5, 5, 4}, 1));
    }

    @Test
    void threeRemovalsLeaveTwoValues() {
        assertEquals(2, Q1481.findLeastNumOfUniqueInts(new int[] {4, 3, 1, 1, 3, 3, 2}, 3));
    }

    @Test
    void aBudgetThatCannotRemoveAValueLeavesItIn() {
        assertEquals(2, Q1481.findLeastNumOfUniqueInts(new int[] {1, 1, 1, 2, 2}, 1));
        assertEquals(2, Q1481.findLeastNumOfUniqueInts(new int[] {1, 1, 1, 2, 2}, 0));
    }

    @Test
    void theRemovalsAreTheFewestPossibleOnRandomInput() {
        Random random = new Random(1481);
        for (int trial = 0; trial < 200; trial++) {
            int[] arr = new int[1 + random.nextInt(20)];
            for (int i = 0; i < arr.length; i++) {
                arr[i] = random.nextInt(6);
            }
            int k = random.nextInt(arr.length + 1);
            Map<Integer, Integer> counts = new HashMap<>();
            for (int value : arr) {
                counts.merge(value, 1, Integer::sum);
            }
            int[] frequencies = counts.values().stream().mapToInt(Integer::intValue).toArray();
            java.util.Arrays.sort(frequencies);
            int remaining = frequencies.length;
            int budget = k;
            for (int frequency : frequencies) {
                if (budget < frequency) {
                    break;
                }
                budget -= frequency;
                remaining--;
            }
            assertEquals(remaining, Q1481.findLeastNumOfUniqueInts(arr, k));
        }
    }

    @Test
    void theValueThatFollowsTheKeyMostOften() {
        assertEquals(100, Q2190.mostFrequent(new int[] {1, 100, 200, 1, 100}, 1));
        assertEquals(2, Q2190.mostFrequent(new int[] {2, 2, 2, 2, 3}, 2));
    }

    @Test
    void aKeyAtTheEndHasNoFollower() {
        assertEquals(5, Q2190.mostFrequent(new int[] {4, 5, 4}, 4));
    }

    @Test
    void theFollowerCountsMatchOnRandomInput() {
        Random random = new Random(2190);
        for (int trial = 0; trial < 200; trial++) {
            int[] nums = new int[2 + random.nextInt(20)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(5);
            }
            int key = nums[random.nextInt(nums.length - 1)];
            int[] counts = new int[5];
            for (int i = 0; i + 1 < nums.length; i++) {
                if (nums[i] == key) {
                    counts[nums[i + 1]]++;
                }
            }
            int best = -1;
            int bestCount = 0;
            for (int value = 0; value < counts.length; value++) {
                if (counts[value] > bestCount) {
                    best = value;
                    bestCount = counts[value];
                }
            }
            if (bestCount > 0) {
                assertEquals(best, Q2190.mostFrequent(nums, key));
            }
        }
    }
}
