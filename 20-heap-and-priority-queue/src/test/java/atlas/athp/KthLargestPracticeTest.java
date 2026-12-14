package atlas.athp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Test;

/** The two practice readings of the seventh row. */
class KthLargestPracticeTest {

    private static int[] sortedCopy(int[] values) {
        int[] copy = values.clone();
        Arrays.sort(copy);
        return copy;
    }

    @Test
    void theTwoStrongestValuesOfFiveInOrder() {
        assertArrayEquals(new int[] {1, 5}, sortedCopy(Q1471.strongestKValues(new int[] {1, 2, 3, 4, 5}, 2)));
    }

    @Test
    void equalValuesAreBothStrong() {
        assertArrayEquals(new int[] {5, 5}, sortedCopy(Q1471.strongestKValues(new int[] {1, 1, 3, 5, 5}, 2)));
    }

    @Test
    void theFiveStrongestOfSixValues() {
        assertArrayEquals(new int[] {6, 6, 7, 8, 11},
                sortedCopy(Q1471.strongestKValues(new int[] {6, 7, 11, 7, 6, 8}, 5)));
    }

    @Test
    void theStrongestValuesKeepTheirOwnCountsOnRandomInput() {
        Random random = new Random(1471);
        for (int trial = 0; trial < 200; trial++) {
            int[] arr = new int[1 + random.nextInt(30)];
            for (int i = 0; i < arr.length; i++) {
                arr[i] = random.nextInt(201) - 100;
            }
            int k = 1 + random.nextInt(arr.length);
            int[] got = Q1471.strongestKValues(arr, k);
            assertEquals(k, got.length);
            int[] sorted = sortedCopy(arr);
            int centre = sorted[(sorted.length - 1) / 2];
            long gotStrength = 0;
            for (int value : got) {
                gotStrength += Math.abs((long) value - centre);
            }
            long[] distances = new long[arr.length];
            for (int i = 0; i < arr.length; i++) {
                distances[i] = Math.abs((long) arr[i] - centre);
            }
            Arrays.sort(distances);
            long bestStrength = 0;
            for (int i = distances.length - k; i < distances.length; i++) {
                bestStrength += distances[i];
            }
            assertEquals(bestStrength, gotStrength);
        }
    }

    @Test
    void theSubsequenceOfTwoKeepsTheOrder() {
        assertArrayEquals(new int[] {3, 3}, Q2099.maxSubsequence(new int[] {2, 1, 3, 3}, 2));
    }

    @Test
    void negativeValuesAreKeptWhenTheLengthForcesThem() {
        assertArrayEquals(new int[] {-1, 3, 4}, Q2099.maxSubsequence(new int[] {-1, -2, 3, 4}, 3));
        assertArrayEquals(new int[] {3, 4}, Q2099.maxSubsequence(new int[] {3, 4, 3, 3}, 2));
    }

    @Test
    void theChosenSumIsTheLargestPossibleOnRandomInput() {
        Random random = new Random(2099);
        for (int trial = 0; trial < 200; trial++) {
            int[] nums = new int[1 + random.nextInt(25)];
            for (int i = 0; i < nums.length; i++) {
                nums[i] = random.nextInt(41) - 20;
            }
            int k = 1 + random.nextInt(nums.length);
            int[] got = Q2099.maxSubsequence(nums, k);
            assertEquals(k, got.length);
            int[] sorted = sortedCopy(nums);
            long best = 0;
            for (int i = sorted.length - k; i < sorted.length; i++) {
                best += sorted[i];
            }
            long gotSum = 0;
            for (int value : got) {
                gotSum += value;
            }
            assertEquals(best, gotSum);
            int at = 0;
            for (int value : nums) {
                if (at < k && value == got[at]) {
                    at++;
                }
            }
            assertEquals(k, at);
        }
    }
}
