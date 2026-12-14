package atlas.atrotate;

import java.util.ArrayDeque;
import java.util.Deque;

/** A plain stack on a deque, used only to check the rotating stack's answers. */
public final class RotatingStackOracle {
    private final Deque<Integer> values = new ArrayDeque<>();

    public void push(int value) {
        values.push(value);
    }

    public int pop() {
        return values.pop();
    }

    public int peek() {
        return values.peek();
    }

    public boolean isEmpty() {
        return values.isEmpty();
    }

    public int size() {
        return values.size();
    }
}
