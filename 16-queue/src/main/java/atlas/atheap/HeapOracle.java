package atlas.atheap;

import java.util.Collections;
import java.util.PriorityQueue;

/** The same calls read from the library's priority queue, which is the reference the heaps are checked against. */
public final class HeapOracle {
    private final PriorityQueue<Integer> min = new PriorityQueue<>();
    private final PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder());

    public void offerMin(int value) {
        min.add(value);
    }

    public void offerMax(int value) {
        max.add(value);
    }

    public int pollMin() {
        if (min.isEmpty()) {
            throw new IllegalStateException("the heap is empty");
        }
        return min.poll();
    }

    public int pollMax() {
        if (max.isEmpty()) {
            throw new IllegalStateException("the heap is empty");
        }
        return max.poll();
    }

    public int peekMin() {
        if (min.isEmpty()) {
            throw new IllegalStateException("the heap is empty");
        }
        return min.peek();
    }

    public int peekMax() {
        if (max.isEmpty()) {
            throw new IllegalStateException("the heap is empty");
        }
        return max.peek();
    }

    public int sizeMin() {
        return min.size();
    }

    public int sizeMax() {
        return max.size();
    }
}
