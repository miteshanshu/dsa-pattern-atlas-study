package atlas.athp;

/**
 * Finds the k points nearest to the origin in two ways: by keeping a max heap of exactly k points,
 * and by partitioning the points until the nearest k sit in the first k places.
 *
 * <p>The heap reading keeps the k nearest points seen so far, and its root is the furthest of them,
 * which is the point that has to leave when something nearer arrives. A point further than the root
 * cannot belong to the answer, so it costs one comparison and nothing else. The heap is a max heap
 * because the value that leaves is the furthest keeper, which is the same argument the kth smallest
 * row used with a different key.</p>
 *
 * <p>The partition reading moves the nearer points to the left of a pivot until the first k places
 * hold exactly the k nearest, and then stops. It rearranges the array it is given, which the caller
 * has to accept.</p>
 */
public final class KClosest {

    private KClosest() {
    }

    /** The answer together with what the reading counted. */
    public static final class Run {

        private final int[] indices;
        private final int comparisons;
        private final int swaps;

        Run(int[] indices, int comparisons, int swaps) {
            this.indices = indices;
            this.comparisons = comparisons;
            this.swaps = swaps;
        }

        /** The places of the k nearest points, in ascending order. */
        public int[] indices() {
            return indices.clone();
        }

        /** How many distance comparisons the reading made. */
        public int comparisons() {
            return comparisons;
        }

        /** How many points the reading moved. */
        public int swaps() {
            return swaps;
        }
    }

    /** The k nearest points, found by keeping a max heap of the k nearest seen so far. */
    public static Run byBoundedHeap(int[][] points, int k) {
        check(points, k);
        int[] heapIndex = new int[k];
        long[] heapDistance = new long[k];
        int size = 0;
        int comparisons = 0;
        int swaps = 0;
        for (int i = 0; i < points.length; i++) {
            long distance = distance(points[i]);
            if (size < k) {
                heapIndex[size] = i;
                heapDistance[size] = distance;
                size++;
                swaps++;
                int at = size - 1;
                while (at > 0) {
                    int parent = (at - 1) / 2;
                    comparisons++;
                    if (heapDistance[parent] >= heapDistance[at]) {
                        break;
                    }
                    swap(heapIndex, heapDistance, at, parent);
                    swaps++;
                    at = parent;
                }
            } else {
                comparisons++;
                if (distance >= heapDistance[0]) {
                    continue;
                }
                heapIndex[0] = i;
                heapDistance[0] = distance;
                swaps++;
                int at = 0;
                while (true) {
                    int left = 2 * at + 1;
                    int right = left + 1;
                    int largest = at;
                    if (left < size) {
                        comparisons++;
                        if (heapDistance[left] > heapDistance[largest]) {
                            largest = left;
                        }
                    }
                    if (right < size) {
                        comparisons++;
                        if (heapDistance[right] > heapDistance[largest]) {
                            largest = right;
                        }
                    }
                    if (largest == at) {
                        break;
                    }
                    swap(heapIndex, heapDistance, at, largest);
                    swaps++;
                    at = largest;
                }
            }
        }
        int[] answer = java.util.Arrays.copyOf(heapIndex, size);
        java.util.Arrays.sort(answer);
        return new Run(answer, comparisons, swaps);
    }

    /** The k nearest points, found by partitioning until the first k places hold them. */
    public static Run byQuickselect(int[][] points, int k) {
        check(points, k);
        int[] order = new int[points.length];
        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }
        long[] distances = new long[points.length];
        for (int i = 0; i < points.length; i++) {
            distances[i] = distance(points[i]);
        }
        int low = 0;
        int high = order.length - 1;
        int comparisons = 0;
        int swaps = 0;
        while (low < high) {
            int[] counted = new int[1];
            int pivot = medianOfThree(distances, low, high, counted);
            comparisons += counted[0];
            swap(order, distances, pivot, high);
            swaps++;
            int store = low;
            for (int i = low; i < high; i++) {
                comparisons++;
                if (distances[i] < distances[high]) {
                    swap(order, distances, store, i);
                    swaps++;
                    store++;
                }
            }
            swap(order, distances, store, high);
            swaps++;
            if (store == k - 1) {
                break;
            }
            if (store < k - 1) {
                low = store + 1;
            } else {
                high = store - 1;
            }
        }
        int[] answer = java.util.Arrays.copyOf(order, k);
        java.util.Arrays.sort(answer);
        return new Run(answer, comparisons, swaps);
    }

    private static long distance(int[] point) {
        return (long) point[0] * point[0] + (long) point[1] * point[1];
    }

    private static int medianOfThree(long[] distances, int low, int high, int[] counter) {
        int middle = low + (high - low) / 2;
        counter[0]++;
        if (distances[low] < distances[middle]) {
            counter[0]++;
            if (distances[middle] < distances[high]) {
                return middle;
            }
            counter[0]++;
            return distances[low] < distances[high] ? high : low;
        }
        counter[0]++;
        if (distances[low] < distances[high]) {
            return low;
        }
        counter[0]++;
        return distances[middle] < distances[high] ? high : middle;
    }

    private static void swap(int[] index, long[] distance, int i, int j) {
        int heldIndex = index[i];
        index[i] = index[j];
        index[j] = heldIndex;
        long heldDistance = distance[i];
        distance[i] = distance[j];
        distance[j] = heldDistance;
    }

    private static void check(int[][] points, int k) {
        if (points.length == 0) {
            throw new IllegalArgumentException("no points to choose from");
        }
        if (k < 1 || k > points.length) {
            throw new IllegalArgumentException("k must be between one and the number of points");
        }
    }
}
