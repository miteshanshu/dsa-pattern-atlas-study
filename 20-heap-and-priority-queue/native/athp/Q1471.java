package atlas.athp;

/** LeetCode 1471. The k Strongest Values in an Array. */
public final class Q1471 {

    private Q1471() {
    }

    /**
     * The k values furthest from the centre of the array, the larger value first when two are equally
     * far from it.
     *
     * <p>The centre is the middle value in sorted order, which a partition finds without sorting the
     * whole array. Once the centre is known, every value is measured by its distance from it, and the
     * k largest distances are kept in a min heap of size k whose root is the weakest value kept so
     * far, so one comparison per value says whether it belongs in the answer.</p>
     */
    public static int[] strongestKValues(int[] arr, int k) {
        int middle = (arr.length - 1) / 2;
        int centre = KthLargest.byQuickselect(arr, arr.length - middle).value();
        int[] kept = new int[k];
        int size = 0;
        for (int value : arr) {
            if (size < k) {
                kept[size] = value;
                size++;
                siftUp(kept, size, centre);
            } else if (weaker(kept[0], value, centre)) {
                kept[0] = value;
                siftDown(kept, size, centre);
            }
        }
        int[] answer = new int[k];
        System.arraycopy(kept, 0, answer, 0, k);
        return answer;
    }

    private static boolean weaker(int first, int second, int centre) {
        long firstDistance = Math.abs((long) first - centre);
        long secondDistance = Math.abs((long) second - centre);
        if (firstDistance != secondDistance) {
            return firstDistance < secondDistance;
        }
        return first < second;
    }

    private static void siftUp(int[] kept, int size, int centre) {
        int i = size - 1;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (!weaker(kept[i], kept[parent], centre)) {
                break;
            }
            int held = kept[parent];
            kept[parent] = kept[i];
            kept[i] = held;
            i = parent;
        }
    }

    private static void siftDown(int[] kept, int size, int centre) {
        int i = 0;
        while (true) {
            int left = 2 * i + 1;
            int right = left + 1;
            int smallest = i;
            if (left < size && weaker(kept[left], kept[smallest], centre)) {
                smallest = left;
            }
            if (right < size && weaker(kept[right], kept[smallest], centre)) {
                smallest = right;
            }
            if (smallest == i) {
                return;
            }
            int held = kept[i];
            kept[i] = kept[smallest];
            kept[smallest] = held;
            i = smallest;
        }
    }
}
