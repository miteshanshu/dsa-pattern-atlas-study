package atlas.athp;

/**
 * A max heap held in an array: the largest value sits at index zero and every parent is no smaller
 * than either of its children.
 *
 * <p>The shape and the indexes are the same as the min heap's, because the array form of a complete
 * tree does not depend on the direction of the rule. Only the comparisons turn round, which is why
 * one class can be read as the mirror of the other: the check looks for a parent that is smaller
 * than its child, and the repair moves the largest of the node and its two children up.</p>
 */
public final class MaxHeap {

    private final int[] data;
    private int size;
    private int comparisons;
    private int swaps;

    private MaxHeap(int[] values) {
        data = values.clone();
        size = values.length;
    }

    /** Wraps the values as a heap-shaped array without repairing anything. */
    public static MaxHeap of(int... values) {
        return new MaxHeap(values);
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

    /** Whether every parent is no smaller than both of its children. */
    public boolean invariantHolds() {
        return firstBreak() == -1;
    }

    /** The first index whose value is larger than its parent's, or -1 when the array is a heap. */
    public int firstBreak() {
        for (int i = 1; i < size; i++) {
            if (data[parent(i)] < data[i]) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Repairs one node by walking it down: the node is compared with its two children, the largest
     * of the three takes the node's place, and the walk continues from wherever that value came from.
     */
    public void siftDown(int index) {
        int i = index;
        while (true) {
            int left = leftChild(i);
            int right = rightChild(i);
            int largest = i;
            if (left < size) {
                comparisons++;
                if (data[left] > data[largest]) {
                    largest = left;
                }
            }
            if (right < size) {
                comparisons++;
                if (data[right] > data[largest]) {
                    largest = right;
                }
            }
            if (largest == i) {
                return;
            }
            int held = data[i];
            data[i] = data[largest];
            data[largest] = held;
            swaps++;
            i = largest;
        }
    }

    /** The values as they stand, in array order. */
    public int[] toArray() {
        int[] out = new int[size];
        System.arraycopy(data, 0, out, 0, size);
        return out;
    }
}
