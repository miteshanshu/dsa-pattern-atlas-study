package atlas.athp;

/**
 * A min heap that grows one value at a time: the new value is put at the end of the array and walks
 * up until its parent is no larger than it.
 *
 * <p>The shape stays complete because the new value always goes into the next free slot, so no index
 * is ever left empty and the height grows by one only when a level fills. The walk up is the mirror
 * of the repair down: it compares the value with its parent, swaps when the parent is larger, and
 * stops at the root or at the first parent that is no larger.</p>
 */
public final class HeapInsert {

    private int[] data;
    private int size;
    private int comparisons;
    private int swaps;

    private HeapInsert(int capacity) {
        data = new int[Math.max(1, capacity)];
    }

    /** An empty heap. */
    public static HeapInsert empty() {
        return new HeapInsert(4);
    }

    /** The number of values held. */
    public int size() {
        return size;
    }

    /** The smallest value, which is at index zero. */
    public int peek() {
        return data[0];
    }

    /** How many comparisons the last push made. */
    public int comparisons() {
        return comparisons;
    }

    /** How many swaps the last push made. */
    public int swaps() {
        return swaps;
    }

    /** Clears both counters so the next push is counted on its own. */
    public void resetCounts() {
        comparisons = 0;
        swaps = 0;
    }

    /** Adds a value: it goes at the end of the array and walks up to its place. */
    public void push(int value) {
        if (size == data.length) {
            int[] grown = new int[data.length * 2];
            System.arraycopy(data, 0, grown, 0, size);
            data = grown;
        }
        data[size] = value;
        size++;
        siftUp(size - 1);
    }

    /** Walks the value at an index up while its parent is larger. */
    public void siftUp(int index) {
        int i = index;
        while (i > 0) {
            int parent = MinHeap.parent(i);
            comparisons++;
            if (data[parent] <= data[i]) {
                return;
            }
            int held = data[i];
            data[i] = data[parent];
            data[parent] = held;
            swaps++;
            i = parent;
        }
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

    /** The values as they stand, in array order. */
    public int[] toArray() {
        int[] out = new int[size];
        System.arraycopy(data, 0, out, 0, size);
        return out;
    }
}
