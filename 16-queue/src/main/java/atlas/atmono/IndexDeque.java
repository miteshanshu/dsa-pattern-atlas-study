package atlas.atmono;

/** A double-ended line of indexes in a growing ring block, with counters for every call. */
public final class IndexDeque {
    private int[] values;
    private int head;
    private int size;
    private int pushes;
    private int popsBack;
    private int popsFront;
    private int peak;

    public IndexDeque(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        values = new int[capacity];
    }

    public void addLast(int value) {
        if (size == values.length) {
            grow();
        }
        values[(head + size) % values.length] = value;
        size++;
        pushes++;
        peak = Math.max(peak, size);
    }

    public int removeLast() {
        if (size == 0) {
            throw new IllegalStateException("the line is empty");
        }
        int at = (head + size - 1) % values.length;
        int value = values[at];
        size--;
        popsBack++;
        return value;
    }

    public int removeFirst() {
        if (size == 0) {
            throw new IllegalStateException("the line is empty");
        }
        int value = values[head];
        head = (head + 1) % values.length;
        size--;
        popsFront++;
        return value;
    }

    public int first() {
        if (size == 0) {
            throw new IllegalStateException("the line is empty");
        }
        return values[head];
    }

    public int last() {
        if (size == 0) {
            throw new IllegalStateException("the line is empty");
        }
        return values[(head + size - 1) % values.length];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int pushes() {
        return pushes;
    }

    public int popsBack() {
        return popsBack;
    }

    public int popsFront() {
        return popsFront;
    }

    public int peak() {
        return peak;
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
