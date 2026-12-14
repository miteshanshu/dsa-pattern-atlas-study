package atlas.attwostack;

/** A stack in a growing block: a push writes above the top, a pop takes the top away. */
public final class IntStack {
    private int[] values;
    private int size;
    private int pushes;
    private int pops;
    private int peeks;
    private int peak;

    public IntStack(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        values = new int[capacity];
    }

    public void push(int value) {
        if (size == values.length) {
            int[] bigger = new int[values.length * 2];
            System.arraycopy(values, 0, bigger, 0, size);
            values = bigger;
        }
        values[size] = value;
        size++;
        pushes++;
        peak = Math.max(peak, size);
    }

    public int pop() {
        if (size == 0) {
            throw new IllegalStateException("the stack is empty");
        }
        size--;
        pops++;
        return values[size];
    }

    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("the stack is empty");
        }
        peeks++;
        return values[size - 1];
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

    public StackStats stats() {
        return new StackStats(pushes, pops, peeks, peak);
    }
}
