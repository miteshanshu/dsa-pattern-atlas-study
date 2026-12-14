package atlas.atrecstack;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/** The plain stack the recursive reversal is checked against, with its contents read bottom first. */
public final class StackSnapshot {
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

    public int peek() {
        if (values.isEmpty()) {
            throw new IllegalStateException("peek on an empty stack");
        }
        return values.peek();
    }

    public boolean isEmpty() {
        return values.isEmpty();
    }

    public int size() {
        return values.size();
    }

    public List<Integer> snapshotTopFirst() {
        return new ArrayList<>(values);
    }

    public List<Integer> reversedContents() {
        List<Integer> out = new ArrayList<>(values);
        Collections.reverse(out);
        return out;
    }
}
