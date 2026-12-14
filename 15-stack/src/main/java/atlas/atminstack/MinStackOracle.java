package atlas.atminstack;

import java.util.ArrayList;
import java.util.List;

/** Plain list reference: the minimum is found by a scan, with no auxiliary structure. */
public final class MinStackOracle {
    private final List<Integer> values = new ArrayList<>();

    public void push(int value) { values.add(value); }

    public int pop() {
        if (values.isEmpty()) {
            throw new IllegalStateException("pop on an empty stack");
        }
        return values.remove(values.size() - 1);
    }

    public int top() {
        if (values.isEmpty()) {
            throw new IllegalStateException("top on an empty stack");
        }
        return values.get(values.size() - 1);
    }

    public int min() {
        if (values.isEmpty()) {
            throw new IllegalStateException("min on an empty stack");
        }
        int best = values.get(0);
        for (int v : values) {
            best = Math.min(best, v);
        }
        return best;
    }

    public int size() { return values.size(); }
}
