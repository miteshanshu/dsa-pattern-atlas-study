package atlas.stack;

/**
 * A stack of ints kept in an array that grows by doubling when it fills.
 * A write is one assignment into the array, and a copy is one element moved during a growth.
 */
public final class ArrayStack {
    private int[] data;
    private int size;
    private int writes;
    private int copies;
    private int grows;

    public ArrayStack(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        data = new int[capacity];
    }

    public void push(int value) {
        if (size == data.length) {
            grow();
        }
        data[size] = value;
        writes++;
        size++;
    }

    public int pop() {
        if (size == 0) {
            throw new IllegalStateException("pop from an empty stack");
        }
        size--;
        return data[size];
    }

    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("peek at an empty stack");
        }
        return data[size - 1];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int capacity() {
        return data.length;
    }

    public int writes() {
        return writes;
    }

    public int copies() {
        return copies;
    }

    public int grows() {
        return grows;
    }

    private void grow() {
        int[] bigger = new int[data.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = data[i];
            copies++;
        }
        data = bigger;
        grows++;
    }

    /** The contents from the bottom to the top, for printing. */
    public String contents() {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < size; i++) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(data[i]);
        }
        return out.length() == 0 ? "empty" : out.toString();
    }
}
