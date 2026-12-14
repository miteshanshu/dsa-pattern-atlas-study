package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MonotonicWindowMinTest {
    @Test void classicArrayAndTraceShape() {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        var trace = MonotonicWindowMin.trace(nums, 3, 10);
        assertArrayEquals(new int[] {-1, -3, -3, -3, 3, 3}, trace.minima());
        assertEquals(6, trace.steps().size());
        assertEquals(List.of(2), trace.steps().get(0).dequeIndices());
        assertEquals(List.of(3, 4), trace.steps().get(2).dequeIndices());
    }

    @Test void exhaustiveSmallArraysMatchBruteForce() {
        for (int n = 1; n <= 7; n++) {
            int total = 1;
            for (int i = 0; i < n; i++) total *= 4;
            for (int code = 0; code < total; code++) {
                int[] nums = new int[n];
                int value = code;
                for (int i = 0; i < n; i++) { nums[i] = value % 4 - 1; value /= 4; }
                for (int k = 1; k <= n; k++) {
                    assertArrayEquals(MonotonicWindowMin.bruteForce(nums, k), MonotonicWindowMin.minima(nums, k));
                }
            }
        }
    }

    @Test void randomLargerArraysMatchBruteForce() {
        Random random = new Random(16);
        for (int test = 0; test < 3000; test++) {
            int[] nums = new int[random.nextInt(40) + 1];
            for (int i = 0; i < nums.length; i++) nums[i] = random.nextInt(21) - 10;
            int k = random.nextInt(nums.length) + 1;
            assertArrayEquals(MonotonicWindowMin.bruteForce(nums, k), MonotonicWindowMin.minima(nums, k));
        }
    }

    @Test void equalValuesKeepEarliestWinnerAndDequeIsNondecreasing() {
        var trace = MonotonicWindowMin.trace(new int[] {5, 5, 5, 9}, 3, 5);
        assertEquals(0, trace.steps().get(0).winnerIndex());
        assertEquals(List.of(0, 1, 2), trace.steps().get(0).dequeIndices());
        assertEquals(1, trace.steps().get(1).winnerIndex());
    }

    @Test void totalsAreLinearAndCapDoesNotLimitScan() {
        int[] nums = new int[1000];
        for (int i = 0; i < nums.length; i++) nums[i] = nums.length - i;
        var trace = MonotonicWindowMin.trace(nums, 10, 3);
        assertEquals(3, trace.steps().size());
        assertEquals(991, trace.minima().length);
        assertTrue(trace.totalPopped() + trace.totalExpired() <= nums.length);
    }

    @Test void badArgumentsThrow() {
        assertThrows(NullPointerException.class, () -> MonotonicWindowMin.minima(null, 1));
        assertThrows(IllegalArgumentException.class, () -> MonotonicWindowMin.minima(new int[] {1}, 0));
        assertThrows(IllegalArgumentException.class, () -> MonotonicWindowMin.minima(new int[] {1}, 2));
        assertThrows(IllegalArgumentException.class, () -> MonotonicWindowMin.trace(new int[] {1}, 1, -1));
    }
}
