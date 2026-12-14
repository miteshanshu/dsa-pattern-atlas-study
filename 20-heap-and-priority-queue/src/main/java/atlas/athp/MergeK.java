package atlas.athp;

/**
 * Merges sorted lists into one sorted array by keeping one cursor per list in a min heap.
 *
 * <p>Each list is already sorted, so the smallest value not yet taken is the front of one of them.
 * A min heap of the fronts says which list that is in one read, the value is taken, and the next value
 * of that same list goes into the heap in its place. The merge therefore costs one heap step per
 * value rather than one comparison per list, which is what makes it beat merging two lists at a time.</p>
 */
public final class MergeK {

    private MergeK() {
    }

    /** The merged array together with what the merge counted. */
    public static final class Run {

        private final int[] merged;
        private final int comparisons;
        private final int heapSteps;

        Run(int[] merged, int comparisons, int heapSteps) {
            this.merged = merged;
            this.comparisons = comparisons;
            this.heapSteps = heapSteps;
        }

        /** The values of every list, in order. */
        public int[] merged() {
            return merged.clone();
        }

        /** How many comparisons the heap made. */
        public int comparisons() {
            return comparisons;
        }

        /** How many values went into the heap. */
        public int heapSteps() {
            return heapSteps;
        }
    }

    /** Merges the sorted lists, keeping one cursor per list in a min heap. */
    public static Run merge(int[][] lists) {
        int total = 0;
        int nonEmpty = 0;
        for (int[] list : lists) {
            total += list.length;
            if (list.length > 0) {
                nonEmpty++;
            }
        }
        int[] merged = new int[total];
        if (nonEmpty == 0) {
            return new Run(merged, 0, 0);
        }
        int[] value = new int[nonEmpty];
        int[] list = new int[nonEmpty];
        int[] at = new int[nonEmpty];
        int size = 0;
        int comparisons = 0;
        int heapSteps = 0;
        for (int i = 0; i < lists.length; i++) {
            if (lists[i].length == 0) {
                continue;
            }
            value[size] = lists[i][0];
            list[size] = i;
            at[size] = 1;
            size++;
            heapSteps++;
            int child = size - 1;
            while (child > 0) {
                int parent = (child - 1) / 2;
                comparisons++;
                if (value[parent] <= value[child]) {
                    break;
                }
                swap(value, list, at, child, parent);
                child = parent;
            }
        }
        for (int out = 0; out < total; out++) {
            merged[out] = value[0];
            int which = list[0];
            if (at[0] < lists[which].length) {
                value[0] = lists[which][at[0]];
                at[0]++;
                heapSteps++;
            } else {
                size--;
                if (size == 0) {
                    continue;
                }
                value[0] = value[size];
                list[0] = list[size];
                at[0] = at[size];
            }
            int parent = 0;
            while (true) {
                int left = 2 * parent + 1;
                int right = left + 1;
                int smallest = parent;
                if (left < size) {
                    comparisons++;
                    if (value[left] < value[smallest]) {
                        smallest = left;
                    }
                }
                if (right < size) {
                    comparisons++;
                    if (value[right] < value[smallest]) {
                        smallest = right;
                    }
                }
                if (smallest == parent) {
                    break;
                }
                swap(value, list, at, parent, smallest);
                parent = smallest;
            }
        }
        return new Run(merged, comparisons, heapSteps);
    }

    /** Merges two sorted arrays by walking both, which is the two-list case of the same idea. */
    public static int[] mergeTwo(int[] first, int[] second) {
        int[] merged = new int[first.length + second.length];
        int i = 0;
        int j = 0;
        int out = 0;
        while (i < first.length && j < second.length) {
            if (first[i] <= second[j]) {
                merged[out++] = first[i++];
            } else {
                merged[out++] = second[j++];
            }
        }
        while (i < first.length) {
            merged[out++] = first[i++];
        }
        while (j < second.length) {
            merged[out++] = second[j++];
        }
        return merged;
    }

    private static void swap(int[] value, int[] list, int[] at, int i, int j) {
        int heldValue = value[i];
        value[i] = value[j];
        value[j] = heldValue;
        int heldList = list[i];
        list[i] = list[j];
        list[j] = heldList;
        int heldAt = at[i];
        at[i] = at[j];
        at[j] = heldAt;
    }
}
