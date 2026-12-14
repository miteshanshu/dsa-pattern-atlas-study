package atlas.intervals;

import java.util.PriorityQueue;

/**
 * LeetCode 215 Kth Largest Element in an Array: the k-th largest value in an unsorted array.
 *
 * <p>A min heap of at most k values keeps the k largest seen so far, so its root is the answer
 * once the array has been read, and the heap never grows past k.
 */
public final class Q215 {

    private Q215() {
    }

    /** The k-th largest value, counting duplicates. */
    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int value : nums) {
            heap.add(value);
            if (heap.size() > k) {
                heap.poll();
            }
        }
        return heap.peek();
    }
}
