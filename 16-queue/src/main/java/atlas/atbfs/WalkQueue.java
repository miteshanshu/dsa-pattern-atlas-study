package atlas.atbfs;

/** A fixed-capacity ring queue of node indexes, sized once for the graph it serves. */
public final class WalkQueue {

    private final int[] cells;
    private int head;
    private int size;
    private int offers;
    private int polls;
    private int peak;

    public WalkQueue(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        this.cells = new int[capacity];
    }

    public void offer(int node) {
        if (size == cells.length) {
            throw new IllegalStateException("the queue is full");
        }
        cells[(head + size) % cells.length] = node;
        size++;
        offers++;
        peak = Math.max(peak, size);
    }

    public int poll() {
        if (size == 0) {
            throw new IllegalStateException("the queue is empty");
        }
        int node = cells[head];
        head = (head + 1) % cells.length;
        size--;
        polls++;
        return node;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int offers() {
        return offers;
    }

    public int polls() {
        return polls;
    }

    public int peak() {
        return peak;
    }
}
