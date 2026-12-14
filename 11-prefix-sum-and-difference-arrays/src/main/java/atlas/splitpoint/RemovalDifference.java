package atlas.splitpoint;

import java.util.Collections;
import java.util.PriorityQueue;

/** Standalone solution: smallest sum of n from the left part and largest sum of n from the right part at every cut, kept by two heaps. */
public final class RemovalDifference {
    public long minimumDifference(int[] nums) {
        int n = nums.length / 3;
        long[] left = new long[nums.length];
        PriorityQueue<Integer> largest = new PriorityQueue<>(Collections.reverseOrder());
        long sum = 0;
        for (int i = 0; i < 2 * n; i++) {
            largest.add(nums[i]);
            sum += nums[i];
            if (largest.size() > n) sum -= largest.poll();
            if (i >= n - 1) left[i] = sum;
        }
        PriorityQueue<Integer> smallest = new PriorityQueue<>();
        sum = 0;
        long best = Long.MAX_VALUE;
        for (int i = 3 * n - 1; i >= n; i--) {
            smallest.add(nums[i]);
            sum += nums[i];
            if (smallest.size() > n) sum -= smallest.poll();
            if (i <= 2 * n) best = Math.min(best, left[i - 1] - sum);
        }
        return best;
    }
}
