package atlas.atdeque;

/**
 * A deque in a circular block: a head that moves back for a front write, a tail that moves on for a
 * back write, and a size that says whether the block has room.
 */
public final class RingDeque {
    private final int[] values;
    private int head;
    private int tail;
    private int size;
    private int frontWrites;
    private int backWrites;
    private int frontRemovals;
    private int backRemovals;
    private int refused;
    private int peak;

    public RingDeque(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        values = new int[capacity];
    }

    public boolean addFirst(int value) {
        if (isFull()) {
            refused++;
            return false;
        }
        head = (head - 1 + values.length) % values.length;
        values[head] = value;
        size++;
        frontWrites++;
        peak = Math.max(peak, size);
        return true;
    }

    public boolean addLast(int value) {
        if (isFull()) {
            refused++;
            return false;
        }
        values[tail] = value;
        tail = (tail + 1) % values.length;
        size++;
        backWrites++;
        peak = Math.max(peak, size);
        return true;
    }

    public int pollFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("the deque is empty");
        }
        int value = values[head];
        head = (head + 1) % values.length;
        size--;
        frontRemovals++;
        return value;
    }

    public int pollLast() {
        if (isEmpty()) {
            throw new IllegalStateException("the deque is empty");
        }
        tail = (tail - 1 + values.length) % values.length;
        int value = values[tail];
        size--;
        backRemovals++;
        return value;
    }

    public int peekFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("the deque is empty");
        }
        return values[head];
    }

    public int peekLast() {
        if (isEmpty()) {
            throw new IllegalStateException("the deque is empty");
        }
        return values[(tail - 1 + values.length) % values.length];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == values.length;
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

    public DequeStats stats() {
        return new DequeStats(frontWrites, backWrites, frontRemovals, backRemovals, refused, peak);
    }
}
