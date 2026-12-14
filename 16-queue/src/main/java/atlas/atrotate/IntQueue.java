package atlas.atrotate;

/** A first-in first-out line in a growing ring block, with one exit at the front. */
public final class IntQueue {
    private int[] values;
    private int head;
    private int size;
    private int enqueues;
    private int dequeues;
    private int peak;

    public IntQueue(int capacity) {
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
            throw new IllegalStateException("the queue is empty");
        }
        int value = values[head];
        head = (head + 1) % values.length;
        size--;
        dequeues++;
        return value;
    }

    public int front() {
        if (size == 0) {
            throw new IllegalStateException("the queue is empty");
        }
        return values[head];
    }

    public void rotate() {
        enqueue(dequeue());
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return values.length;
    }

    /** The line from front to back, for the demo and the tests. */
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

    public String stats() {
        return "enqueues " + enqueues + " dequeues " + dequeues + " peak " + peak;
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
