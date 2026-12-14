package atlas.atring;

/**
 * 622. Design Circular Queue: the k cells are used as a ring, so a full queue refuses, a dequeue
 * frees one cell, and the rear is the cell before the tail index.
 */
public final class Q622 {
    private final int[] values;
    private int head;
    private int size;

    public Q622(int k) {
        values = new int[Math.max(1, k)];
    }

    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }
        values[(head + size) % values.length] = value;
        size++;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }
        head = (head + 1) % values.length;
        size--;
        return true;
    }

    public int Front() {
        return isEmpty() ? -1 : values[head];
    }

    public int Rear() {
        return isEmpty() ? -1 : values[(head + size - 1) % values.length];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == values.length;
    }
}
