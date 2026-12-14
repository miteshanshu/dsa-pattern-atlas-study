package atlas.athp;

import java.util.PriorityQueue;

/** LeetCode 3264. Final Array State After K Multiplication Operations I. */
public final class Q3264 {

    private Q3264() {
    }

    /**
     * The array after multiplying the smallest value by the multiplier, k times.
     *
     * <p>The smallest value is found again after every operation, so a min heap of the value and its
     * index gives it in constant time, and the tie is broken by the index so that the leftmost of
     * two equal values is multiplied first.</p>
     */
    public static int[] getFinalState(int[] nums, int k, int multiplier) {
        PriorityQueue<int[]> smallest = new PriorityQueue<>((x, y) -> x[0] != y[0] ? x[0] - y[0] : x[1] - y[1]);
        for (int i = 0; i < nums.length; i++) {
            smallest.add(new int[] {nums[i], i});
        }
        for (int round = 0; round < k; round++) {
            int[] top = smallest.poll();
            top[0] = top[0] * multiplier;
            nums[top[1]] = top[0];
            smallest.add(top);
        }
        return nums;
    }
}
