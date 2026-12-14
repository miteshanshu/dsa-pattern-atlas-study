package atlas.atkway;

/** 1985. Find the Kth Largest Integer in the Array. */
public final class Q1985 {

    private Q1985() {
    }

    /** The kth largest number as it was written, counted with duplicates. */
    public static String kthLargestNumber(String[] nums, int k) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("the array holds at least one number");
        }
        if (k < 1 || k > nums.length) {
            throw new IllegalArgumentException("k counts a number that is there");
        }
        for (String number : nums) {
            if (number == null || number.isEmpty()) {
                throw new IllegalArgumentException("a number is at least one digit");
            }
            for (int i = 0; i < number.length(); i++) {
                if (number.charAt(i) < '0' || number.charAt(i) > '9') {
                    throw new IllegalArgumentException("a number is digits only");
                }
            }
        }
        String[] heap = new String[k];
        int size = 0;
        for (String number : nums) {
            if (size < k) {
                heap[size] = number;
                siftUp(heap, size);
                size++;
            } else if (bigger(number, heap[0])) {
                heap[0] = number;
                siftDown(heap, size, 0);
            }
        }
        return heap[0];
    }

    private static boolean bigger(String left, String right) {
        if (left.length() != right.length()) {
            return left.length() > right.length();
        }
        return left.compareTo(right) > 0;
    }

    private static void siftUp(String[] heap, int at) {
        while (at > 0) {
            int parent = (at - 1) / 2;
            if (!bigger(heap[parent], heap[at])) {
                return;
            }
            String swap = heap[at];
            heap[at] = heap[parent];
            heap[parent] = swap;
            at = parent;
        }
    }

    private static void siftDown(String[] heap, int size, int at) {
        while (true) {
            int left = 2 * at + 1;
            if (left >= size) {
                return;
            }
            int smallest = left;
            int right = left + 1;
            if (right < size && bigger(heap[left], heap[right])) {
                smallest = right;
            }
            if (!bigger(heap[at], heap[smallest])) {
                return;
            }
            String swap = heap[at];
            heap[at] = heap[smallest];
            heap[smallest] = swap;
            at = smallest;
        }
    }
}
