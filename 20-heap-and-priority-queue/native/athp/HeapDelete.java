package atlas.athp;

/**
 * A min heap that gives its front away: the smallest value is taken out and the last value is put in
 * its place, then walked down until the rule holds again.
 *
 * <p>The array has to keep its shape, so the hole at index zero cannot stay: the last value fills it,
 * which keeps the tree complete with one fewer node, and the only place the rule can now be broken is
 * the path from the root down. That is why a removal needs the walk down and never the walk up.</p>
 */
public final class HeapDelete {

    private final int[] data;
    private int size;
    private int comparisons;
    private int swaps;
    private int polls;

    private HeapDelete(int[] values) {
        data = values.clone();
        size = values.length;
    }

    /** Wraps values that already form a heap, without repairing anything. */
    public static HeapDelete ofHeap(int... values) {
        return new HeapDelete(values);
    }

    /** Whether every parent is no larger than both of its children. */
    public boolean invariantHolds() {
        for (int i = 1; i < size; i++) {
            if (data[MinHeap.parent(i)] > data[i]) {
                return false;
            }
        }
        return true;
    }

    /** The number of values left. */
    public int size() {
        return size;
    }

    /** How many removals have been made. */
    public int polls() {
        return polls;
    }

    /** How many comparisons the last removal made. */
    public int comparisons() {
        return comparisons;
    }

    /** How many swaps the last removal made. */
    public int swaps() {
        return swaps;
    }

    /** Clears both counters so the next removal is counted on its own. */
    public void resetCounts() {
        comparisons = 0;
        swaps = 0;
    }

    /** Removes and returns the smallest value. */
    public int poll() {
        int top = data[0];
        polls++;
        size--;
        if (size > 0) {
            data[0] = data[size];
            siftDown(0);
        }
        return top;
    }

    /** Walks the value at an index down while a child is smaller. */
    public void siftDown(int index) {
        int i = index;
        while (true) {
            int left = MinHeap.leftChild(i);
            int right = MinHeap.rightChild(i);
            int smallest = i;
            if (left < size) {
                comparisons++;
                if (data[left] < data[smallest]) {
                    smallest = left;
                }
            }
            if (right < size) {
                comparisons++;
                if (data[right] < data[smallest]) {
                    smallest = right;
                }
            }
            if (smallest == i) {
                return;
            }
            int held = data[i];
            data[i] = data[smallest];
            data[smallest] = held;
            swaps++;
            i = smallest;
        }
    }

    /** The values left, in array order. */
    public int[] toArray() {
        int[] out = new int[size];
        System.arraycopy(data, 0, out, 0, size);
        return out;
    }
}
