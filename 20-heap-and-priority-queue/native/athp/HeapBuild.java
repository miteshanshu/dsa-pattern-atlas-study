package atlas.athp;

/**
 * Builds a min heap out of an array in one pass over the nodes that have children, from the bottom
 * up, instead of pushing every value into an empty heap.
 *
 * <p>The nodes after the middle of the array are leaves, so each of them is already a heap of one.
 * Repairing the nodes before them from the last to the first then meets only subtrees that are
 * already heaps, which is why one repair per node is enough and why the whole build is linear.</p>
 */
public final class HeapBuild {

    private final int[] data;
    private int comparisons;
    private int swaps;
    private int repairs;

    private HeapBuild(int[] values) {
        data = values.clone();
    }

    /** Wraps a copy of the values, without repairing anything. */
    public static HeapBuild of(int... values) {
        return new HeapBuild(values);
    }

    /** How many comparisons the build made. */
    public int comparisons() {
        return comparisons;
    }

    /** How many swaps the build made. */
    public int swaps() {
        return swaps;
    }

    /** How many nodes the build repaired. */
    public int repairs() {
        return repairs;
    }

    /** The first index that has a child, which is where a bottom-up build starts. */
    public int firstRepairIndex() {
        return data.length / 2 - 1;
    }

    /** Repairs every node that has a child, from the last of them to the root. */
    public HeapBuild buildBottomUp() {
        comparisons = 0;
        swaps = 0;
        repairs = 0;
        for (int i = firstRepairIndex(); i >= 0; i--) {
            repairs++;
            siftDown(i);
        }
        return this;
    }

    /** Whether every parent is no larger than both of its children. */
    public boolean invariantHolds() {
        for (int i = 1; i < data.length; i++) {
            if (data[MinHeap.parent(i)] > data[i]) {
                return false;
            }
        }
        return true;
    }

    private void siftDown(int index) {
        int i = index;
        while (true) {
            int left = MinHeap.leftChild(i);
            int right = MinHeap.rightChild(i);
            int smallest = i;
            if (left < data.length) {
                comparisons++;
                if (data[left] < data[smallest]) {
                    smallest = left;
                }
            }
            if (right < data.length) {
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
        return data.clone();
    }
}
