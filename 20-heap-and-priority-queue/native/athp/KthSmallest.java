package atlas.athp;

/**
 * Finds the kth smallest value of an array in two ways: by keeping a max heap of exactly k values,
 * and by narrowing a search interval with a partition instead of a heap.
 *
 * <p>The heap reading keeps the k smallest values seen so far, and its root is the largest of them,
 * which is the kth smallest of everything read. A value that arrives smaller than the root replaces
 * it, and a value that arrives larger cannot belong to the answer, so it costs one comparison and
 * nothing else. The heap is a max heap because the value that has to leave is the largest keeper,
 * which is the opposite of the row before this one.</p>
 *
 * <p>The partition reading picks a pivot, moves the smaller values to its left and the larger to its
 * right, and then knows which side the wanted place is on. Only that side is partitioned again, so
 * the work shrinks by about half each round instead of building a heap at all.</p>
 */
public final class KthSmallest {

    private KthSmallest() {
    }

    /** The answer together with what the reading counted. */
    public static final class Run {

        private final int value;
        private final int comparisons;
        private final int swaps;

        Run(int value, int comparisons, int swaps) {
            this.value = value;
            this.comparisons = comparisons;
            this.swaps = swaps;
        }

        /** The kth smallest value. */
        public int value() {
            return value;
        }

        /** How many comparisons the reading made. */
        public int comparisons() {
            return comparisons;
        }

        /** How many swaps the reading made. */
        public int swaps() {
            return swaps;
        }
    }

    /** The kth smallest value, found by keeping a max heap of the k smallest values read so far. */
    public static Run byBoundedHeap(int[] values, int k) {
        check(values, k);
        int[] heap = new int[k];
        int size = 0;
        int comparisons = 0;
        int swaps = 0;
        for (int value : values) {
            if (size < k) {
                heap[size] = value;
                size++;
                int i = size - 1;
                while (i > 0) {
                    int parent = (i - 1) / 2;
                    comparisons++;
                    if (heap[parent] >= heap[i]) {
                        break;
                    }
                    int held = heap[parent];
                    heap[parent] = heap[i];
                    heap[i] = held;
                    swaps++;
                    i = parent;
                }
            } else {
                comparisons++;
                if (value >= heap[0]) {
                    continue;
                }
                heap[0] = value;
                int i = 0;
                while (true) {
                    int left = 2 * i + 1;
                    int right = left + 1;
                    int largest = i;
                    if (left < size) {
                        comparisons++;
                        if (heap[left] > heap[largest]) {
                            largest = left;
                        }
                    }
                    if (right < size) {
                        comparisons++;
                        if (heap[right] > heap[largest]) {
                            largest = right;
                        }
                    }
                    if (largest == i) {
                        break;
                    }
                    int held = heap[i];
                    heap[i] = heap[largest];
                    heap[largest] = held;
                    swaps++;
                    i = largest;
                }
            }
        }
        return new Run(heap[0], comparisons, swaps);
    }

    /** The kth smallest value, found by partitioning around a pivot and keeping one side. */
    public static Run byQuickselect(int[] values, int k) {
        check(values, k);
        int[] data = values.clone();
        int target = k - 1;
        int low = 0;
        int high = data.length - 1;
        int comparisons = 0;
        int swaps = 0;
        while (low < high) {
            int[] counted = new int[1];
            int pivot = medianOfThree(data, low, high, counted);
            comparisons += counted[0];
            int held = data[pivot];
            data[pivot] = data[high];
            data[high] = held;
            swaps++;
            int store = low;
            for (int i = low; i < high; i++) {
                comparisons++;
                if (data[i] < data[high]) {
                    int moved = data[store];
                    data[store] = data[i];
                    data[i] = moved;
                    swaps++;
                    store++;
                }
            }
            int back = data[store];
            data[store] = data[high];
            data[high] = back;
            swaps++;
            if (store == target) {
                return new Run(data[target], comparisons, swaps);
            }
            if (store < target) {
                low = store + 1;
            } else {
                high = store - 1;
            }
        }
        return new Run(data[target], comparisons, swaps);
    }

    private static int medianOfThree(int[] data, int low, int high, int[] counter) {
        int middle = low + (high - low) / 2;
        counter[0]++;
        if (data[low] < data[middle]) {
            counter[0]++;
            if (data[middle] < data[high]) {
                return middle;
            }
            counter[0]++;
            return data[low] < data[high] ? high : low;
        }
        counter[0]++;
        if (data[low] < data[high]) {
            return low;
        }
        counter[0]++;
        return data[middle] < data[high] ? high : middle;
    }

    private static void check(int[] values, int k) {
        if (values.length == 0) {
            throw new IllegalArgumentException("an empty array has no kth smallest value");
        }
        if (k < 1 || k > values.length) {
            throw new IllegalArgumentException("k must be between 1 and the count");
        }
    }
}
