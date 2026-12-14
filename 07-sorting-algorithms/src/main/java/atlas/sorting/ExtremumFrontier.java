package atlas.sorting;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

/** Owns its integer storage. Only the root is globally ordered. Not thread-safe. */
public final class ExtremumFrontier {
    public enum Order { MIN, MAX }
    private int[] heap;
    private int size;
    private final Order order;
    public ExtremumFrontier(int[] values, Order order) {
        Objects.requireNonNull(values); this.order = Objects.requireNonNull(order);
        heap = Arrays.copyOf(values, Math.max(1, values.length)); size = values.length;
        for (int r = size / 2 - 1; r >= 0; r--) sink(r);
    }
    public int size() { return size; }
    public int peek() { requireValue(); return heap[0]; }
    public int poll() {
        requireValue(); int result = heap[0]; heap[0] = heap[--size];
        if (size > 0) sink(0);
        return result;
    }
    public void offer(int value) {
        if (size == heap.length) {
            int capacity = Math.toIntExact(Math.min(Integer.MAX_VALUE, Math.max((long) size + 1, 2L * size)));
            if (capacity == size) throw new IllegalStateException("size exhausted");
            heap = Arrays.copyOf(heap, capacity);
        }
        int at = size++; heap[at] = value;
        while (at > 0) {
            int parent = (at - 1) / 2;
            if (!before(heap[at], heap[parent])) break;
            swap(at, parent); at = parent;
        }
    }
    public int[] snapshot() { return Arrays.copyOf(heap, size); }
    private boolean before(int x, int y) {
        return order == Order.MIN ? Integer.compare(x, y) < 0 : Integer.compare(x, y) > 0;
    }
    private void sink(int at) {
        while (at < size / 2) {
            int child = 2 * at + 1;
            if (child + 1 < size && before(heap[child + 1], heap[child])) child++;
            if (!before(heap[child], heap[at])) break;
            swap(at, child); at = child;
        }
    }
    private void swap(int i, int j) { int t = heap[i]; heap[i] = heap[j]; heap[j] = t; }
    private void requireValue() { if (size == 0) throw new NoSuchElementException("empty frontier"); }
}
