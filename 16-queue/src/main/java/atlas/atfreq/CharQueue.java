package atlas.atfreq;

/** A first-in first-out line of characters in a growing ring block, with counters for every call. */
public final class CharQueue {
    private char[] values;
    private int head;
    private int size;
    private int enqueues;
    private int dequeues;
    private int peak;

    public CharQueue(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        values = new char[capacity];
    }

    public void enqueue(char value) {
        if (size == values.length) {
            grow();
        }
        values[(head + size) % values.length] = value;
        size++;
        enqueues++;
        peak = Math.max(peak, size);
    }

    public char dequeue() {
        if (size == 0) {
            throw new IllegalStateException("the line is empty");
        }
        char value = values[head];
        head = (head + 1) % values.length;
        size--;
        dequeues++;
        return value;
    }

    public char front() {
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

    public int enqueues() {
        return enqueues;
    }

    public int dequeues() {
        return dequeues;
    }

    public int peak() {
        return peak;
    }

    private void grow() {
        char[] bigger = new char[values.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = values[(head + i) % values.length];
        }
        values = bigger;
        head = 0;
    }
}
