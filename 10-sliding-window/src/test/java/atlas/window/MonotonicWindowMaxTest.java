package atlas.window;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MonotonicWindowMaxTest {
    @Test void officialExampleAndTraceShape() {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        var trace = MonotonicWindowMax.trace(nums, 3, 10);
        assertArrayEquals(new int[] {3, 3, 5, 5, 6, 7}, trace.maxima());
        assertEquals(6, trace.steps().size());
        assertEquals(List.of(1, 2), trace.steps().get(0).dequeIndices());
        assertEquals(List.of(4), trace.steps().get(2).dequeIndices());
        assertEquals(1, trace.steps().get(2).expired());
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
                    assertArrayEquals(MonotonicWindowMax.bruteForce(nums, k), MonotonicWindowMax.maxima(nums, k));
                }
            }
        }
    }

    @Test void randomLargerArraysMatchBruteForce() {
        Random random = new Random(239);
        for (int test = 0; test < 3000; test++) {
            int[] nums = new int[random.nextInt(40) + 1];
            for (int i = 0; i < nums.length; i++) nums[i] = random.nextInt(21) - 10;
            int k = random.nextInt(nums.length) + 1;
            assertArrayEquals(MonotonicWindowMax.bruteForce(nums, k), MonotonicWindowMax.maxima(nums, k));
        }
    }

    @Test void equalValuesKeepEarliestWinnerAndDequeIsNonincreasing() {
        var trace = MonotonicWindowMax.trace(new int[] {5, 5, 5, 2}, 3, 5);
        assertEquals(0, trace.steps().get(0).winnerIndex());
        assertEquals(List.of(0, 1, 2), trace.steps().get(0).dequeIndices());
        assertEquals(1, trace.steps().get(1).winnerIndex());
    }

    @Test void extremeShapesAndLargeInput() {
        assertArrayEquals(new int[] {7}, MonotonicWindowMax.maxima(new int[] {7}, 1));
        assertArrayEquals(new int[] {9, 4, 8}, MonotonicWindowMax.maxima(new int[] {9, 4, 8}, 1));
        assertArrayEquals(new int[] {Integer.MAX_VALUE}, MonotonicWindowMax.maxima(new int[] {Integer.MIN_VALUE, Integer.MAX_VALUE}, 2));
        int[] up = new int[100000];
        for (int i = 0; i < up.length; i++) up[i] = i;
        assertEquals(99999, MonotonicWindowMax.maxima(up, 100000)[0]);
        assertEquals(99998, MonotonicWindowMax.maxima(up, 50000)[49999]);
    }

    @Test void capLimitsRetainedStepsOnlyAndTotalsCountWholeScan() {
        int[] nums = {4, 3, 2, 1, 5};
        var full = MonotonicWindowMax.trace(nums, 2, 10);
        var capped = MonotonicWindowMax.trace(nums, 2, 1);
        assertEquals(1, capped.steps().size());
        assertArrayEquals(full.maxima(), capped.maxima());
        assertEquals(full.totalPopped(), capped.totalPopped());
        assertEquals(full.totalExpired(), capped.totalExpired());
        assertEquals(0, MonotonicWindowMax.trace(nums, 2, 0).steps().size());
    }

    @Test void inputsAreNotChangedAndOutputsAreDetached() {
        int[] nums = {2, 1, 4, 3};
        int[] copy = nums.clone();
        var trace = MonotonicWindowMax.trace(nums, 2, 5);
        assertArrayEquals(copy, nums);
        trace.maxima()[0] = -99;
        assertEquals(2, trace.maxima()[0]);
        assertThrows(UnsupportedOperationException.class, () -> trace.steps().add(trace.steps().get(0)));
    }

    @Test void contractViolationsAreRejected() {
        assertThrows(NullPointerException.class, () -> MonotonicWindowMax.maxima(null, 1));
        assertThrows(IllegalArgumentException.class, () -> MonotonicWindowMax.maxima(new int[] {1}, 0));
        assertThrows(IllegalArgumentException.class, () -> MonotonicWindowMax.maxima(new int[] {1}, 2));
        assertThrows(IllegalArgumentException.class, () -> MonotonicWindowMax.maxima(new int[0], 1));
        assertThrows(IllegalArgumentException.class, () -> MonotonicWindowMax.trace(new int[] {1}, 1, -1));
    }
}
