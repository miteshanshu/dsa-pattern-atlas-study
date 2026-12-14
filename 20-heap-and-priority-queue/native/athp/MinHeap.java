package atlas.athp;

/**
 * A min heap held in an array: the smallest value sits at index zero and every parent is no larger
 * than either of its children.
 *
 * <p>The shape is a complete tree, so an array holds it without gaps: index i has its left child at
 * 2i+1 and its right child at 2i+2, and its parent at (i-1)/2. The invariant is weaker than sorted
 * order, because it says nothing about the order of two siblings, and that is what makes it cheap to
 * repair: one path from a node down to a leaf is enough.</p>
 */
public final class MinHeap {

    private final int[] data;
    private int size;
    private int comparisons;
    private int swaps;

    private MinHeap(int[] values) {
        data = values.clone();
        size = values.length;
    }

    /** Wraps the values as a heap-shaped array without repairing anything. */
    public static MinHeap of(int... values) {
        return new MinHeap(values);
    }

    /** The number of values the array holds. */
    public int size() {
        return size;
    }

    /** The value at an index. */
    public int at(int index) {
        return data[index];
    }

    /** The index of a node's left child, whether or not that child exists. */
    public static int leftChild(int index) {
        return 2 * index + 1;
    }

    /** The index of a node's right child, whether or not that child exists. */
    public static int rightChild(int index) {
        return 2 * index + 2;
    }

    /** The index of a node's parent, which index zero does not have. */
    public static int parent(int index) {
        return (index - 1) / 2;
    }

    /** How many comparisons the last repair made. */
    public int comparisons() {
        return comparisons;
    }

    /** How many swaps the last repair made. */
    public int swaps() {
        return swaps;
    }

    /** Clears both counters so the next repair is counted on its own. */
    public void resetCounts() {
        comparisons = 0;
        swaps = 0;
    }

    /** Whether every parent is no larger than both of its children. */
    public boolean invariantHolds() {
        return firstBreak() == -1;
    }

    /** The first index whose value is smaller than its parent's, or -1 when the array is a heap. */
    public int firstBreak() {
        for (int i = 1; i < size; i++) {
            if (data[parent(i)] > data[i]) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Repairs one node by walking it down: the node is compared with its two children, the smallest
     * of the three takes the node's place, and the walk continues from wherever that value came from.
     */
    public void siftDown(int index) {
        int i = index;
        while (true) {
            int left = leftChild(i);
            int right = rightChild(i);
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

    /** The values as they stand, in array order. */
    public int[] toArray() {
        int[] out = new int[size];
        System.arraycopy(data, 0, out, 0, size);
        return out;
    }
}
