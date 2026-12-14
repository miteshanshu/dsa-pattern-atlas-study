package atlas.atqueue;

import java.util.ArrayList;
import java.util.List;

/** The plain list both queue forms are checked against, and the model for the front middle back queue. */
public final class QueueOracle {
    private final List<Integer> values = new ArrayList<>();

    public void offer(int value) {
        values.add(value);
    }

    public int poll() {
        if (values.isEmpty()) {
            throw new IllegalStateException("the queue is empty");
        }
        return values.remove(0);
    }

    public int peek() {
        if (values.isEmpty()) {
            throw new IllegalStateException("the queue is empty");
        }
        return values.get(0);
    }

    public int size() {
        return values.size();
    }

    public List<Integer> contents() {
        return new ArrayList<>(values);
    }

    public void pushFront(int value) {
        values.add(0, value);
    }

    public void pushMiddle(int value) {
        values.add(values.size() / 2, value);
    }

    public void pushBack(int value) {
        values.add(value);
    }

    public int popFront() {
        return values.isEmpty() ? -1 : values.remove(0);
    }

    public int popMiddle() {
        return values.isEmpty() ? -1 : values.remove((values.size() - 1) / 2);
    }

    public int popBack() {
        return values.isEmpty() ? -1 : values.remove(values.size() - 1);
    }
}
