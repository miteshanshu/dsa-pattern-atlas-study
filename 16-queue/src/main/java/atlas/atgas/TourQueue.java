package atlas.atgas;

/** A ring of stop indexes that grows by doubling and counts what it did. */
public final class TourQueue {

    private int[] cells = new int[8];
    private int head;
    private int size;
    private int offers;
    private int polls;
    private int peak;

    public void offer(int stop) {
        if (size == cells.length) {
            grow();
        }
        cells[(head + size) % cells.length] = stop;
        size++;
        offers++;
        peak = Math.max(peak, size);
    }

    public int poll() {
        if (size == 0) {
            throw new IllegalStateException("the queue is empty");
        }
        int stop = cells[head];
        head = (head + 1) % cells.length;
        size--;
        polls++;
        return stop;
    }

    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("the queue is empty");
        }
        return cells[head];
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

    private void grow() {
        int[] bigger = new int[cells.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = cells[(head + i) % cells.length];
        }
        cells = bigger;
        head = 0;
    }
}
