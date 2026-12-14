package atlas.atminstack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Min stack with an auxiliary stack: one stack holds the values and a second
 * holds the smallest value at or below each position, so the minimum of the
 * whole stack is the top of the second stack at every moment.
 */
public final class AuxStack {
    private final Deque<Integer> values = new ArrayDeque<>();
    private final Deque<Integer> minimums = new ArrayDeque<>();
    private int pushes;
    private int pops;
    private int minReads;

    public void push(int value) {
        values.push(value);
        pushes++;
        if (minimums.isEmpty() || value <= minimums.peek()) {
            minimums.push(value);
        }
    }

    public int pop() {
        if (values.isEmpty()) {
            throw new IllegalStateException("pop on an empty stack");
        }
        int value = values.pop();
        pops++;
        if (value == minimums.peek()) {
            minimums.pop();
        }
        return value;
    }

    public int top() {
        if (values.isEmpty()) {
            throw new IllegalStateException("top on an empty stack");
        }
        return values.peek();
    }

    public int min() {
        if (minimums.isEmpty()) {
            throw new IllegalStateException("min on an empty stack");
        }
        minReads++;
        return minimums.peek();
    }

    public MinStats stats() {
        return new MinStats(pushes, pops, minReads, values.size());
    }
}
