package atlas.atmono;

/** Keeps indexes in decreasing order of their values, so the front is the largest of the live window. */
public final class MonotoneQueue {
    private final IndexDeque line;
    private final int[] values;

    public MonotoneQueue(int[] values) {
        this(values, 2);
    }

    public MonotoneQueue(int[] values, int capacity) {
        this.values = values;
        line = new IndexDeque(capacity);
    }

    public void offer(int index) {
        while (!line.isEmpty() && values[line.last()] <= values[index]) {
            line.removeLast();
        }
        line.addLast(index);
    }

    public void expire(int oldest) {
        if (!line.isEmpty() && line.first() < oldest) {
            line.removeFirst();
        }
    }

    public int front() {
        return line.first();
    }

    public boolean isEmpty() {
        return line.isEmpty();
    }

    public IndexDeque line() {
        return line;
    }
}
