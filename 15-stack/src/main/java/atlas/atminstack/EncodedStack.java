package atlas.atminstack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Min stack with one stack and an encoded entry: while the arriving value is not
 * below the current minimum, the entry is the value itself; when it is below, the
 * entry is twice the value minus the old minimum, which is negative and can be
 * turned back into the old minimum when it is popped.
 */
public final class EncodedStack {
    private final Deque<Integer> entries = new ArrayDeque<>();
    private int currentMin;
    private int pushes;
    private int pops;
    private int minReads;

    public void push(int value) {
        if (entries.isEmpty()) {
            entries.push(value);
            currentMin = value;
        } else if (value < currentMin) {
            entries.push(2 * value - currentMin);
            currentMin = value;
        } else {
            entries.push(value);
        }
        pushes++;
    }

    public int pop() {
        if (entries.isEmpty()) {
            throw new IllegalStateException("pop on an empty stack");
        }
        int entry = entries.pop();
        pops++;
        if (entry < currentMin) {
            int value = currentMin;
            currentMin = 2 * currentMin - entry;
            return value;
        }
        return entry;
    }

    public int top() {
        if (entries.isEmpty()) {
            throw new IllegalStateException("top on an empty stack");
        }
        int entry = entries.peek();
        return entry < currentMin ? currentMin : entry;
    }

    public int min() {
        if (entries.isEmpty()) {
            throw new IllegalStateException("min on an empty stack");
        }
        minReads++;
        return currentMin;
    }

    public MinStats stats() {
        return new MinStats(pushes, pops, minReads, entries.size());
    }
}
