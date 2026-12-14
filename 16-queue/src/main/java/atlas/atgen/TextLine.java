package atlas.atgen;

/** A first-in first-out line of strings in a growing ring block, with counters for every call. */
public final class TextLine {
    private String[] values;
    private int head;
    private int size;
    private int enqueues;
    private int dequeues;
    private int peak;

    public TextLine(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        values = new String[capacity];
    }

    public void enqueue(String value) {
        if (size == values.length) {
            grow();
        }
        values[(head + size) % values.length] = value;
        size++;
        enqueues++;
        peak = Math.max(peak, size);
    }

    public String dequeue() {
        if (size == 0) {
            throw new IllegalStateException("the line is empty");
        }
        String value = values[head];
        values[head] = null;
        head = (head + 1) % values.length;
        size--;
        dequeues++;
        return value;
    }

    public String front() {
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
        String[] bigger = new String[values.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = values[(head + i) % values.length];
        }
        values = bigger;
        head = 0;
    }
}
