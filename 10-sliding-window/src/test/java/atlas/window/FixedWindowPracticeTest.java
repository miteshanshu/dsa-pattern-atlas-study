package atlas.window;

import atlas.window.adapters.p643.MaximumAverage643;
import atlas.window.adapters.p1343.AverageThreshold1343;
import atlas.window.adapters.p2461.DistinctSum2461;
import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;

class FixedWindowPracticeTest {
    @Test void officialExamplesAndBoundaryModels() {
        MaximumAverage643 average = new MaximumAverage643();
        assertEquals(12.75, average.findMaxAverage(new int[]{1,12,-5,-6,50,3}, 4));
        assertEquals(5.0, average.findMaxAverage(new int[]{5}, 1));
        assertEquals(-2.5, average.findMaxAverage(new int[]{-2,-3}, 2));
        AverageThreshold1343 threshold = new AverageThreshold1343();
        assertEquals(3, threshold.numOfSubarrays(new int[]{2,2,2,2,5,5,5,8}, 3, 4));
        assertEquals(6, threshold.numOfSubarrays(new int[]{11,13,17,23,29,31,7,5,2,3}, 3, 5));
        assertEquals(0, threshold.numOfSubarrays(new int[]{1,2}, 2, 2));
        DistinctSum2461 distinct = new DistinctSum2461();
        assertEquals(15, distinct.maximumSubarraySum(new int[]{1,5,4,2,9,9,9}, 3));
        assertEquals(0, distinct.maximumSubarraySum(new int[]{4,4,4}, 3));
        assertEquals(100000, distinct.maximumSubarraySum(new int[]{100000}, 1));
    }
    @Test void nativeAdaptersAgainstIndependentNestedLoops() {
        MaximumAverage643 average = new MaximumAverage643();
        AverageThreshold1343 threshold = new AverageThreshold1343();
        DistinctSum2461 distinct = new DistinctSum2461();
        Random random = new Random(101643);
        for (int trial = 0; trial < 3000; trial++) {
            int[] a = new int[1 + random.nextInt(18)];
            for (int i = 0; i < a.length; i++) a[i] = 1 + random.nextInt(20);
            int width = 1 + random.nextInt(a.length);
            int target = random.nextInt(22);
            long max = Long.MIN_VALUE;
            long bestDistinct = 0;
            int count = 0;
            for (int left = 0; left + width <= a.length; left++) {
                long sum = 0;
                boolean unique = true;
                for (int i = left; i < left + width; i++) {
                    sum += a[i];
                    for (int j = left; j < i; j++) if (a[j] == a[i]) unique = false;
                }
                max = Math.max(max, sum);
                if (sum >= (long) width * target) count++;
                if (unique) bestDistinct = Math.max(bestDistinct, sum);
            }
            int[] before = a.clone();
            assertEquals((double) max / width, average.findMaxAverage(a, width), 1e-12);
            assertEquals(count, threshold.numOfSubarrays(a, width, target));
            assertEquals(bestDistinct, distinct.maximumSubarraySum(a, width));
            assertArrayEquals(before, a);
        }
    }
    @Test void longSumAndThresholdProduct() {
        int[] a = new int[100000];
        java.util.Arrays.fill(a, 10000);
        assertEquals(1, new AverageThreshold1343().numOfSubarrays(a, a.length, 10000));
        assertEquals(0, new AverageThreshold1343().numOfSubarrays(a, a.length, Integer.MAX_VALUE));
        for (int i = 0; i < a.length; i++) a[i] = i + 1;
        assertEquals(5000050000L, new DistinctSum2461().maximumSubarraySum(a, a.length));
    }
}
