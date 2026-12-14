package atlas.atreverse;

/** A first-in first-out line in a growing ring block, with counters for every call. */
public final class RingLine {
    private int[] values;
    private int head;
    private int size;
    private int enqueues;
    private int dequeues;
    private int peak;

    public RingLine(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        values = new int[capacity];
    }

    public void enqueue(int value) {
        if (size == values.length) {
            grow();
        }
        values[(head + size) % values.length] = value;
        size++;
        enqueues++;
        peak = Math.max(peak, size);
    }

    public int dequeue() {
        if (size == 0) {
            throw new IllegalStateException("the line is empty");
        }
        int value = values[head];
        head = (head + 1) % values.length;
        size--;
        dequeues++;
        return value;
    }

    public int front() {
        if (size == 0) {
            throw new IllegalStateException("the line is empty");
        }
        return values[head];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public LineStats stats() {
        return new LineStats(enqueues, dequeues, peak);
    }

    public String line() {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                out.append(' ');
            }
            out.append(values[(head + i) % values.length]);
        }
        return out.toString();
    }

    private void grow() {
        int[] bigger = new int[values.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = values[(head + i) % values.length];
        }
        values = bigger;
        head = 0;
    }
}
