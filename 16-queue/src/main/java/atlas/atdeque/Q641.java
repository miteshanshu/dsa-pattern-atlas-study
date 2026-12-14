package atlas.atdeque;

/**
 * 641. Design Circular Deque: one block with a head, a tail and a size, where a front write moves the
 * head back and a back write moves the tail on, both by a modulo.
 */
public final class Q641 {
    private final int[] values;
    private int head;
    private int size;

    public Q641(int k) {
        values = new int[Math.max(1, k)];
    }

    public boolean insertFront(int value) {
        if (isFull()) {
            return false;
        }
        head = (head - 1 + values.length) % values.length;
        values[head] = value;
        size++;
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) {
            return false;
        }
        values[(head + size) % values.length] = value;
        size++;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) {
            return false;
        }
        head = (head + 1) % values.length;
        size--;
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) {
            return false;
        }
        size--;
        return true;
    }

    public int getFront() {
        return isEmpty() ? -1 : values[head];
    }

    public int getRear() {
        return isEmpty() ? -1 : values[(head + size - 1) % values.length];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == values.length;
    }
}
