package atlas.atheap;

/**
 * A min heap in a growing block: an offer sifts up from the last cell, a poll takes the root and sifts the
 * last value down, and the smallest value is always at index zero.
 */
public final class MinHeap {
    private int[] values;
    private int size;
    private int offers;
    private int polls;
    private int siftsUp;
    private int siftsDown;
    private int comparisons;
    private int growths;
    private int peak;

    public MinHeap(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least one");
        }
        values = new int[capacity];
    }

    public boolean offer(int value) {
        if (size == values.length) {
            grow();
        }
        values[size] = value;
        size++;
        offers++;
        peak = Math.max(peak, size);
        siftUp(size - 1);
        return true;
    }

    public int poll() {
        if (size == 0) {
            throw new IllegalStateException("the heap is empty");
        }
        int top = values[0];
        size--;
        values[0] = values[size];
        if (size > 0) {
            siftDown(0);
        }
        polls++;
        return top;
    }

    public int peek() {
        if (size == 0) {
            throw new IllegalStateException("the heap is empty");
        }
        return values[0];
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            comparisons++;
            if (values[parent] <= values[index]) {
                return;
            }
            swap(parent, index);
            index = parent;
            siftsUp++;
        }
    }

    private void siftDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            if (left >= size) {
                return;
            }
            int smallest = left;
            int right = left + 1;
            if (right < size) {
                comparisons++;
                if (values[right] < values[left]) {
                    smallest = right;
                }
            }
            comparisons++;
            if (values[index] <= values[smallest]) {
                return;
            }
            swap(index, smallest);
            index = smallest;
            siftsDown++;
        }
    }

    private void grow() {
        int[] bigger = new int[values.length * 2];
        System.arraycopy(values, 0, bigger, 0, size);
        values = bigger;
        growths++;
    }

    private void swap(int a, int b) {
        int held = values[a];
        values[a] = values[b];
        values[b] = held;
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

    public int[] toArray() {
        int[] copy = new int[size];
        System.arraycopy(values, 0, copy, 0, size);
        return copy;
    }

    public HeapStats stats() {
        return new HeapStats(offers, polls, siftsUp, siftsDown, comparisons, growths, peak);
    }
}
