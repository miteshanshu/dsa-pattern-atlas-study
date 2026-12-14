package atlas.athp;

/**
 * Sorts an array in place by building a max heap over the whole array and then taking the largest
 * value off the top, one position at a time, while the heap shrinks from the right.
 *
 * <p>The build is the pass from the previous row: the nodes after the middle are leaves, so the
 * repair starts at the last node that has a child and walks backwards. The extraction then repeats
 * one move: the value at the top is the largest of the heap, so swapping it with the last value of
 * the heap puts it in its final place, and the single value now at the top is repaired down over
 * the shorter heap. After the last extraction the array reads from smallest to largest.</p>
 */
public final class HeapSort {

    private final int[] data;
    private int buildComparisons;
    private int buildSwaps;
    private int extractionComparisons;
    private int extractionSwaps;
    private int extractions;

    private HeapSort(int[] values) {
        data = values.clone();
    }

    /** Wraps a copy of the values, unsorted. */
    public static HeapSort of(int... values) {
        return new HeapSort(values);
    }

    /** The first index that has a child, which is where the build starts. */
    public int firstRepairIndex() {
        return data.length / 2 - 1;
    }

    /** Builds the max heap and then extracts every value into its final place. */
    public HeapSort sort() {
        buildComparisons = 0;
        buildSwaps = 0;
        extractionComparisons = 0;
        extractionSwaps = 0;
        extractions = 0;
        for (int i = firstRepairIndex(); i >= 0; i--) {
            siftDown(i, data.length, true);
        }
        for (int end = data.length - 1; end > 0; end--) {
            extractions++;
            int held = data[0];
            data[0] = data[end];
            data[end] = held;
            extractionSwaps++;
            siftDown(0, end, false);
        }
        return this;
    }

    /** How many comparisons the build phase made. */
    public int buildComparisons() {
        return buildComparisons;
    }

    /** How many swaps the build phase made. */
    public int buildSwaps() {
        return buildSwaps;
    }

    /** How many comparisons the extraction phase made. */
    public int extractionComparisons() {
        return extractionComparisons;
    }

    /** How many swaps the extraction phase made, including the move of each extracted value. */
    public int extractionSwaps() {
        return extractionSwaps;
    }

    /** How many values were taken off the top. */
    public int extractions() {
        return extractions;
    }

    /** Every comparison in both phases. */
    public int comparisons() {
        return buildComparisons + extractionComparisons;
    }

    /** Every swap in both phases. */
    public int swaps() {
        return buildSwaps + extractionSwaps;
    }

    /** Whether the array reads from smallest to largest. */
    public boolean isSorted() {
        for (int i = 1; i < data.length; i++) {
            if (data[i - 1] > data[i]) {
                return false;
            }
        }
        return true;
    }

    /** The values as they stand, in array order. */
    public int[] toArray() {
        return data.clone();
    }

    private void siftDown(int index, int size, boolean building) {
        int i = index;
        while (true) {
            int left = MinHeap.leftChild(i);
            int right = MinHeap.rightChild(i);
            int largest = i;
            if (left < size) {
                count(building);
                if (data[left] > data[largest]) {
                    largest = left;
                }
            }
            if (right < size) {
                count(building);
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
            if (building) {
                buildSwaps++;
            } else {
                extractionSwaps++;
            }
            i = largest;
        }
    }

    private void count(boolean building) {
        if (building) {
            buildComparisons++;
        } else {
            extractionComparisons++;
        }
    }
}
