package atlas.atrecstack;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * A stack that reverses itself with nothing but its own operations: the top
 * value is taken off, the rest is reversed first, and then that value is put
 * back at the bottom, so the call stack holds what a second stack would hold.
 */
public final class RecursiveStack {
    private final Deque<Integer> values = new ArrayDeque<>();
    private int pushes;
    private int pops;
    private int placements;
    private int depth;
    private int deepest;

    public void push(int value) {
        pushInternal(value);
        pushes++;
    }

    public int pop() {
        if (values.isEmpty()) {
            throw new IllegalStateException("pop on an empty stack");
        }
        pops++;
        return popInternal();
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

    public void reverse() {
        if (values.isEmpty()) {
            return;
        }
        int top = popInternal();
        pops++;
        reverse();
        insertAtBottom(top);
    }

    public void insertAtBottom(int value) {
        depth++;
        deepest = Math.max(deepest, depth);
        if (values.isEmpty()) {
            pushInternal(value);
            placements++;
            depth--;
            return;
        }
        int top = popInternal();
        pops++;
        insertAtBottom(value);
        pushInternal(top);
        depth--;
    }

    public List<Integer> snapshot() {
        return new ArrayList<>(values);
    }

    public ReverseStats stats() {
        return new ReverseStats(pushes, pops, placements, deepest, values.size());
    }

    private void pushInternal(int value) {
        values.push(value);
    }

    private int popInternal() {
        return values.pop();
    }
}
