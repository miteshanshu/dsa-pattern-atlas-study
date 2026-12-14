package atlas.atfifo;

/**
 * The four FIFO operations on a bounded ring: an offer answers whether the value was taken, a poll
 * and a peek refuse an empty queue, and the head and tail indices wrap so freed cells are reused.
 */
public final class FifoQueue {
    private final int[] values;
    private int head;
    private int size;
    private int accepted;
    private int refused;
    private int polls;
    private int peeks;
    private int peak;

    public FifoQueue(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        values = new int[capacity];
    }

    public boolean offer(int value) {
        if (size == values.length) {
            refused++;
            return false;
        }
        values[(head + size) % values.length] = value;
        size++;
        accepted++;
        peak = Math.max(peak, size);
        return true;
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
        peeks++;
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

    public FifoStats stats() {
        return new FifoStats(accepted, refused, polls, peeks, peak);
    }
}
