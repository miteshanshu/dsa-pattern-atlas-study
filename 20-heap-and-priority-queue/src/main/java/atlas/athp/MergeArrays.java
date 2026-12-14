package atlas.athp;

/**
 * Merges sorted arrays into one sorted array, by a heap of cursors or by a tournament of pairs.
 *
 * <p>Every array is already sorted, so the smallest value not yet taken is the front of one of them.
 * The first reading keeps one cursor per array in a min heap and takes each value in one read. The
 * second reading merges the arrays in pairs, round after round, until one array is left, so a value is
 * compared once per round instead of once per array. Both are counted, because which one is cheaper
 * depends on the number of arrays and on whether they fit in memory.</p>
 */
public final class MergeArrays {

    private MergeArrays() {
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

        /** The values of every array, in order. */
        public int[] merged() {
            return merged.clone();
        }

        /** How many comparisons the reading made. */
        public int comparisons() {
            return comparisons;
        }

        /** How many values went into the heap, which is zero for the tournament. */
        public int heapSteps() {
            return heapSteps;
        }
    }

    /** Merges the sorted arrays, keeping one cursor per array in a min heap. */
    public static Run byHeap(int[][] arrays) {
        int total = 0;
        int nonEmpty = 0;
        for (int[] array : arrays) {
            total += array.length;
            if (array.length > 0) {
                nonEmpty++;
            }
        }
        int[] merged = new int[total];
        if (nonEmpty == 0) {
            return new Run(merged, 0, 0);
        }
        int[] value = new int[nonEmpty];
        int[] source = new int[nonEmpty];
        int[] at = new int[nonEmpty];
        int size = 0;
        int comparisons = 0;
        int heapSteps = 0;
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i].length == 0) {
                continue;
            }
            value[size] = arrays[i][0];
            source[size] = i;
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
                swap(value, source, at, child, parent);
                child = parent;
            }
        }
        for (int out = 0; out < total; out++) {
            merged[out] = value[0];
            int which = source[0];
            if (at[0] < arrays[which].length) {
                value[0] = arrays[which][at[0]];
                at[0]++;
                heapSteps++;
            } else {
                size--;
                if (size == 0) {
                    continue;
                }
                value[0] = value[size];
                source[0] = source[size];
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
                swap(value, source, at, parent, smallest);
                parent = smallest;
            }
        }
        return new Run(merged, comparisons, heapSteps);
    }

    /** Merges the sorted arrays in pairs, round after round, until one array is left. */
    public static Run byTournament(int[][] arrays) {
        int nonEmpty = 0;
        for (int[] array : arrays) {
            if (array.length > 0) {
                nonEmpty++;
            }
        }
        int[][] round = new int[nonEmpty][];
        int filled = 0;
        for (int[] array : arrays) {
            if (array.length > 0) {
                round[filled++] = array;
            }
        }
        if (nonEmpty == 0) {
            return new Run(new int[0], 0, 0);
        }
        int[] tally = new int[1];
        while (filled > 1) {
            int[][] next = new int[(filled + 1) / 2][];
            int written = 0;
            for (int i = 0; i < filled; i += 2) {
                next[written++] = i + 1 < filled ? mergeTwo(round[i], round[i + 1], tally) : round[i];
            }
            round = next;
            filled = written;
        }
        return new Run(round[0], tally[0], 0);
    }

    /** Merges two sorted arrays by walking both, which is the base case of the tournament. */
    public static int[] mergeTwo(int[] first, int[] second, int[] tally) {
        int[] merged = new int[first.length + second.length];
        int i = 0;
        int j = 0;
        int out = 0;
        while (i < first.length && j < second.length) {
            tally[0]++;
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

    private static void swap(int[] value, int[] source, int[] at, int i, int j) {
        int heldValue = value[i];
        value[i] = value[j];
        value[j] = heldValue;
        int heldSource = source[i];
        source[i] = source[j];
        source[j] = heldSource;
        int heldAt = at[i];
        at[i] = at[j];
        at[j] = heldAt;
    }
}
