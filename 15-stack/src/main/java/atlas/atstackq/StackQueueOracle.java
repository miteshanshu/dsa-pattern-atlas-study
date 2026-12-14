package atlas.atstackq;

import java.util.ArrayDeque;
import java.util.Deque;

/** The plain stack both queue forms are checked against. */
public final class StackQueueOracle {
    private final Deque<Integer> values = new ArrayDeque<>();

    public void push(int value) {
        values.push(value);
    }

    public int pop() {
        if (values.isEmpty()) {
            throw new IllegalStateException("pop on an empty stack");
        }
        return values.pop();
    }

    public int top() {
        if (values.isEmpty()) {
            throw new IllegalStateException("top on an empty stack");
        }
        return values.peek();
    }

    public boolean empty() {
        return values.isEmpty();
    }
}
