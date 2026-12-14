package atlas.athp;

/** LeetCode 378. Kth Smallest Element in a Sorted Matrix. */
public final class Q378 {

    private Q378() {
    }

    /**
     * The kth smallest value of a matrix whose rows and columns are each sorted ascending.
     *
     * <p>The matrix is read as one stream of values, and a max heap of size k keeps the k smallest
     * values seen so far, so its root is the answer when the stream ends. The heap never holds more
     * than k values, which is the memory the problem asks to keep below the count of the matrix.</p>
     */
    public static int kthSmallest(int[][] matrix, int k) {
        int[] heap = new int[k];
        int size = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                if (size < k) {
                    heap[size] = value;
                    size++;
                    siftUp(heap, size);
                } else if (value < heap[0]) {
                    heap[0] = value;
                    siftDown(heap, size);
                }
            }
        }
        return heap[0];
    }

    private static void siftUp(int[] heap, int size) {
        int i = size - 1;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap[parent] >= heap[i]) {
                return;
            }
            int held = heap[parent];
            heap[parent] = heap[i];
            heap[i] = held;
            i = parent;
        }
    }

    private static void siftDown(int[] heap, int size) {
        int i = 0;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int largest = i;
            if (left < size && heap[left] > heap[largest]) {
                largest = left;
            }
            if (right < size && heap[right] > heap[largest]) {
                largest = right;
            }
            if (largest == i) {
                return;
            }
            int held = heap[i];
            heap[i] = heap[largest];
            heap[largest] = held;
            i = largest;
        }
    }
}
