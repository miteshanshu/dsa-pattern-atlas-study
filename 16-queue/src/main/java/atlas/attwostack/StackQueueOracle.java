package atlas.attwostack;

import java.util.ArrayDeque;
import java.util.Deque;

/** The same calls read from a library deque, which is the reference the two-stack queue is checked against. */
public final class StackQueueOracle {
    private final Deque<Integer> values = new ArrayDeque<>();

    public void offer(int value) {
        values.addLast(value);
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
