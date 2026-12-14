package atlas.athp;

import java.util.PriorityQueue;

/** LeetCode 3066. Minimum Operations to Exceed Threshold Value II. */
public final class Q3066 {

    private Q3066() {
    }

    /**
     * Returns the fewest operations that make every value at least {@code k}, where one operation
     * removes the two smallest values and puts back twice the smaller plus the larger.
     *
     * <p>The reading is the row's: a min heap gives the two smallest in two reads, and putting the
     * combined value back keeps the heap able to answer the same question next round. The work stops
     * as soon as the smallest value reaches {@code k}, because the combined value is never smaller
     * than either value it came from.</p>
     */
    public static int minOperations(int[] nums, int k) {
        PriorityQueue<Long> heap = new PriorityQueue<>();
        for (int value : nums) {
            heap.add((long) value);
        }
        int operations = 0;
        while (heap.size() > 1 && heap.peek() < k) {
            long first = heap.poll();
            long second = heap.poll();
            heap.add(first * 2 + second);
            operations++;
        }
        return operations;
    }
}
