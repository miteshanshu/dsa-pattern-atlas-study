package atlas.atring;

/**
 * A circular queue: one block, a head, a tail and a size, where every move is a modulo so the block
 * is used as a ring and no value is ever shifted.
 */
public final class CircularQueue {
    private final int[] values;
    private int head;
    private int tail;
    private int size;
    private int accepted;
    private int refused;
    private int polls;
    private int peeks;
    private int peak;
    private int wraps;

    public CircularQueue(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        values = new int[capacity];
    }

    public boolean offer(int value) {
        if (isFull()) {
            refused++;
            return false;
        }
        values[tail] = value;
        int next = RingIndex.next(tail, values.length);
        if (next < tail) {
            wraps++;
        }
        tail = next;
        size++;
        accepted++;
        peak = Math.max(peak, size);
        return true;
    }

    public int poll() {
        if (isEmpty()) {
            throw new IllegalStateException("the queue is empty");
        }
        int value = values[head];
        head = RingIndex.next(head, values.length);
        size--;
        polls++;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("the queue is empty");
        }
        peeks++;
        return values[head];
    }

    public boolean isFull() {
        return size == values.length;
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

    public int head() {
        return head;
    }

    public int tail() {
        return tail;
    }

    public RingStats stats() {
        return new RingStats(accepted, refused, polls, peeks, peak, wraps);
    }
}
