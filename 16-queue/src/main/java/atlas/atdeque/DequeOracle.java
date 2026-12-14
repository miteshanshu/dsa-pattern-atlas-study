package atlas.atdeque;

import java.util.ArrayDeque;
import java.util.Deque;

/** The same calls read from a library deque, which is the reference the ring is checked against. */
public final class DequeOracle {
    private final Deque<Integer> values = new ArrayDeque<>();

    public boolean addFirst(int value) {
        values.addFirst(value);
        return true;
    }

    public boolean addLast(int value) {
        values.addLast(value);
        return true;
    }

    public int pollFirst() {
        if (values.isEmpty()) {
            throw new IllegalStateException("the deque is empty");
        }
        return values.removeFirst();
    }

    public int pollLast() {
        if (values.isEmpty()) {
            throw new IllegalStateException("the deque is empty");
        }
        return values.removeLast();
    }

    public int peekFirst() {
        if (values.isEmpty()) {
            throw new IllegalStateException("the deque is empty");
        }
        return values.peekFirst();
    }

    public int peekLast() {
        if (values.isEmpty()) {
            throw new IllegalStateException("the deque is empty");
        }
        return values.peekLast();
    }

    public boolean isEmpty() {
        return values.isEmpty();
    }

    public int size() {
        return values.size();
    }
}
