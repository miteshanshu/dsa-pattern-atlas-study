package atlas.atring;

import java.util.ArrayDeque;
import java.util.Deque;

/** The same calls read from a library deque, which is the reference the ring is checked against. */
public final class RingOracle {
    private final Deque<Integer> values = new ArrayDeque<>();

    public boolean offer(int value) {
        values.addLast(value);
        return true;
    }

    public int poll() {
        if (values.isEmpty()) {
            throw new IllegalStateException("the queue is empty");
        }
        return values.removeFirst();
    }

    public int peek() {
        if (values.isEmpty()) {
            throw new IllegalStateException("the queue is empty");
        }
        return values.peekFirst();
    }

    public boolean isEmpty() {
        return values.isEmpty();
    }

    public int size() {
        return values.size();
    }
}
