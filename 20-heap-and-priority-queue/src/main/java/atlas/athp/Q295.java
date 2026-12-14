package atlas.athp;

import java.util.Comparator;
import java.util.PriorityQueue;

/** LeetCode 295. Find Median from Data Stream. */
public final class Q295 {

    private final PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> upper = new PriorityQueue<>();

    /**
     * Adds a value, keeping the smaller half in a max heap and the larger half in a min heap.
     *
     * <p>The value goes into the max heap and is then pushed across if it is larger than the front of
     * the min heap, and the two counts are balanced so that the max heap holds the same number of
     * values or one more. That leaves the two fronts as the values either side of the middle.</p>
     */
    public void addNum(int num) {
        lower.add(num);
        if (!upper.isEmpty() && lower.peek() > upper.peek()) {
            upper.add(lower.poll());
        }
        if (lower.size() > upper.size() + 1) {
            upper.add(lower.poll());
        } else if (upper.size() > lower.size()) {
            lower.add(upper.poll());
        }
    }

    /** The median of everything added so far, in constant time. */
    public double findMedian() {
        if (lower.size() > upper.size()) {
            return lower.peek();
        }
        return (lower.peek() + upper.peek()) / 2.0;
    }
}
