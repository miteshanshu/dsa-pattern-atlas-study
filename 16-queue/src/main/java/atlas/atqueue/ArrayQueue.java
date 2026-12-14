package atlas.atqueue;

/**
 * A queue in a circular array: a head index, a tail index and a size, so an offer writes at the
 * tail and a poll reads at the head without moving anything.
 */
public final class ArrayQueue {
    private int[] values;
    private int head;
    private int tail;
    private int size;
    private int offers;
    private int polls;
    private int peak;

    public ArrayQueue(int capacity) {
        values = new int[Math.max(1, capacity)];
    }

    public void offer(int value) {
        if (size == values.length) {
            grow();
        }
        values[tail] = value;
        tail = (tail + 1) % values.length;
        size++;
        offers++;
        peak = Math.max(peak, size);
    }

    public int poll() {
        if (size == 0) {
            throw new IllegalStateException("the queue is empty");
        }
        int value = values[head];
        head = (head + 1) % values.length;
        size--;
        polls++;
        return value;
    }

    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("the queue is empty");
        }
        return values[head];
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

    public QueueStats stats() {
        return new QueueStats(offers, polls, 0, peak);
    }

    private void grow() {
        int[] bigger = new int[values.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = values[(head + i) % values.length];
        }
        values = bigger;
        head = 0;
        tail = size;
    }
}
