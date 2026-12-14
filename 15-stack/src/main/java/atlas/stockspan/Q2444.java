package atlas.stockspan;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 2444. Count Subarrays With Fixed Bounds.
 *
 * <p>A subarray counts when its smallest value is exactly minK and its largest is exactly maxK. Both ends must be
 * inside the run since the last value outside [minK, maxK], and both must have been seen inside that run, so the
 * number of subarrays ending at each index is how far back the later of the two sightings sits from the run start.
 */
public final class Q2444 {
    private Q2444() {
    }

    public static long countSubarrays(int[] nums, int minK, int maxK) {
        long total = 0;
        int runStart = -1;
        int lastMin = -1;
        int lastMax = -1;
        Deque<Integer> smallest = new ArrayDeque<>();
        Deque<Integer> largest = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            int value = nums[i];
            if (value < minK || value > maxK) {
                runStart = i;
                smallest.clear();
                largest.clear();
                continue;
            }
            while (!smallest.isEmpty() && nums[smallest.peekLast()] >= value) {
                smallest.pollLast();
            }
            smallest.addLast(i);
            while (!largest.isEmpty() && nums[largest.peekLast()] <= value) {
                largest.pollLast();
            }
            largest.addLast(i);
            if (value == minK) {
                lastMin = i;
            }
            if (value == maxK) {
                lastMax = i;
            }
            int both = Math.min(lastMin, lastMax);
            if (both > runStart) {
                total += both - runStart;
            }
        }
        return total;
    }
}
