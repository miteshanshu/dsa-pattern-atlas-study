package atlas.atbst;

import java.util.PriorityQueue;

/** LeetCode 703. Kth Largest Element in a Stream. */
public final class Q703 {

    private Q703() {
    }

    /**
     * The kth largest value of a stream, kept as the smallest k values seen so far.
     *
     * <p>With no tree to walk, the order has to be maintained rather than read. A heap of at most
     * k values holds the k largest seen, and its smallest member is the kth largest of the stream,
     * because every value smaller than it has been dropped.</p>
     */
    public static final class KthLargest {

        private final int k;
        private final PriorityQueue<Integer> smallestOfTheLargest;

        public KthLargest(int k, int[] nums) {
            this.k = k;
            this.smallestOfTheLargest = new PriorityQueue<>();
            for (int value : nums) {
                add(value);
            }
        }

        public int add(int val) {
            smallestOfTheLargest.add(val);
            if (smallestOfTheLargest.size() > k) {
                smallestOfTheLargest.remove();
            }
            return smallestOfTheLargest.peek();
        }
    }
}
