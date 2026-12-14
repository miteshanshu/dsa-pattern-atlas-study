package atlas.atzerone;

/** A deque of node labels that grows at both ends: a free road puts its node at the front, a paid one at the back. */
public final class ZeroOneDeque {

    private int[] cells = new int[8];
    private int head;
    private int size;
    private int frontPushes;
    private int backPushes;
    private int pops;
    private int peak;

    public void pushFront(int value) {
        if (size == cells.length) {
            grow();
        }
        head = (head - 1 + cells.length) % cells.length;
        cells[head] = value;
        size++;
        frontPushes++;
        peak = Math.max(peak, size);
    }

    public void pushBack(int value) {
        if (size == cells.length) {
            grow();
        }
        cells[(head + size) % cells.length] = value;
        size++;
        backPushes++;
        peak = Math.max(peak, size);
    }

    public int popFront() {
        if (size == 0) {
            throw new IllegalStateException("the deque is empty");
        }
        int value = cells[head];
        head = (head + 1) % cells.length;
        size--;
        pops++;
        return value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int frontPushes() {
        return frontPushes;
    }

    public int backPushes() {
        return backPushes;
    }

    public int pops() {
        return pops;
    }

    public int peak() {
        return peak;
    }

    private void grow() {
        int[] bigger = new int[cells.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = cells[(head + i) % cells.length];
        }
        cells = bigger;
        head = 0;
    }
}
