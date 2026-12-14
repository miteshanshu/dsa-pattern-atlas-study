package atlas.divisible;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class DivisibleSubarraysTest {
    @Test
    void divisibleOnTheLessonArrayAndSmallCases() {
        assertEquals(7, DivisibleSubarrays.countDivisible(new int[] {4, 5, 0, -2, -3, 1}, 5));
        assertEquals(0, DivisibleSubarrays.countDivisible(new int[] {5}, 9));
        assertEquals(1, DivisibleSubarrays.countDivisible(new int[] {0}, 3));
        assertEquals(3, DivisibleSubarrays.countDivisible(new int[] {0, 0}, 2));
        assertEquals(1, DivisibleSubarrays.countDivisible(new int[] {1, 2, 3}, 5));
        assertEquals(0, DivisibleSubarrays.countDivisible(new int[0], 4));
        assertEquals(6, DivisibleSubarrays.countDivisible(new int[] {10000, -10000, 10000}, 10000));
    }

    @Test
    void nullChecksAndBadDivisors() {
        assertThrows(NullPointerException.class, () -> DivisibleSubarrays.countDivisible(null, 3));
        assertThrows(NullPointerException.class, () -> DivisibleSubarrays.hasGoodSubarray(null, 3));
        assertThrows(NullPointerException.class, () -> DivisibleSubarrays.minRemoval(null, 3));
        assertThrows(IllegalArgumentException.class, () -> DivisibleSubarrays.countDivisible(new int[] {1}, 0));
        assertThrows(IllegalArgumentException.class, () -> DivisibleSubarrays.hasGoodSubarray(new int[] {1}, 0));
        assertThrows(IllegalArgumentException.class, () -> DivisibleSubarrays.minRemoval(new int[] {1}, 0));
        assertThrows(IllegalArgumentException.class, () -> DivisibleSubarrays.minRemoval(new int[] {1}, -4));
    }

    @Test
    void countDivisibleMatchesTheDirectRuns() {
        Random rnd = new Random(2901);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(13);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(19) - 9;
            int k = 2 + rnd.nextInt(6);
            assertEquals(DivisibleOracle.countDivisible(a, k), DivisibleSubarrays.countDivisible(a, k));
        }
    }

    @Test
    void goodSubarrayMatchesTheDirectRuns() {
        Random rnd = new Random(2902);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(12);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = rnd.nextInt(10);
            int k = 1 + rnd.nextInt(9);
            assertEquals(DivisibleOracle.hasGoodSubarray(nums, k), DivisibleSubarrays.hasGoodSubarray(nums, k));
        }
        assertTrue(DivisibleSubarrays.hasGoodSubarray(new int[] {0, 0}, 7));
        assertFalse(DivisibleSubarrays.hasGoodSubarray(new int[] {0}, 5));
    }

    @Test
    void minRemovalMatchesTheDirectRuns() {
        Random rnd = new Random(2903);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(12);
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = 1 + rnd.nextInt(9);
            int p = 1 + rnd.nextInt(9);
            assertEquals(DivisibleOracle.minRemoval(nums, p), DivisibleSubarrays.minRemoval(nums, p));
        }
    }

    @Test
    void longSumsAndLargeDivisors() {
        int m = 1000000000;
        assertEquals(2, DivisibleSubarrays.countDivisible(new int[] {m, m, -m, -m}, 3));
        assertEquals(6, DivisibleSubarrays.countDivisible(new int[] {m, -m, m}, m));
        assertTrue(DivisibleSubarrays.hasGoodSubarray(new int[] {1073741824, 1073741823}, 2147483647));
        assertFalse(DivisibleSubarrays.hasGoodSubarray(new int[] {m - 1, m - 1}, 2147483647));
        int[] big = new int[] {m, m, m};
        assertEquals(0, DivisibleSubarrays.minRemoval(big, m));
        assertEquals(1, DivisibleSubarrays.minRemoval(new int[] {m, 1, m}, m));
    }

    @Test
    void minRemovalEdgesAndAllZerosRun() {
        assertEquals(0, DivisibleSubarrays.minRemoval(new int[] {5}, 5));
        assertEquals(-1, DivisibleSubarrays.minRemoval(new int[] {1}, 2));
        assertEquals(0, DivisibleSubarrays.minRemoval(new int[] {1, 2, 3}, 3));
        assertEquals(1, DivisibleSubarrays.minRemoval(new int[] {2, 2, 1}, 3));
        assertEquals(2, DivisibleSubarrays.minRemoval(new int[] {6, 3, 5, 2}, 9));
        int[] zeros = new int[30000];
        assertEquals(450015000L, DivisibleSubarrays.countDivisible(zeros, 7));
    }
}
