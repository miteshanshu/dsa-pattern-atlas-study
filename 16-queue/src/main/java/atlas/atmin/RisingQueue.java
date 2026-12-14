package atlas.atmin;

/** Keeps indexes in increasing order of their values, so the front is the smallest of the live window. */
public final class RisingQueue {
    private final IndexRing line;
    private final int[] values;

    public RisingQueue(int[] values) {
        this(values, 2);
    }

    public RisingQueue(int[] values, int capacity) {
        this.values = values;
        line = new IndexRing(capacity);
    }

    public void offer(int index) {
        while (!line.isEmpty() && values[line.last()] >= values[index]) {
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

    public IndexRing line() {
        return line;
    }
}
