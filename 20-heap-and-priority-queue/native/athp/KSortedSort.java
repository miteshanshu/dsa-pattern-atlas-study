package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Sorts an array in which every value is at most k places away from where it belongs.
 *
 * <p>Two readings answer it. The first keeps a min heap of at most k plus one values: the window
 * holds everything that could still come next, so its smallest value is safe to write out, and a new
 * value takes its place. The second is an insertion sort bounded to k plus one places, which is the
 * same fact read the other way: no value has to travel further than k steps, so the inner loop never
 * needs to go further back than that.</p>
 */
public final class KSortedSort {

    private KSortedSort() {
    }

    /** The sorted values together with what the reading counted. */
    public static final class Run {

        private final int[] sorted;
        private final int pops;
        private final int pushes;
        private final int window;
        private final int comparisons;
        private final int swaps;

        Run(int[] sorted, int pops, int pushes, int window, int comparisons, int swaps) {
            this.sorted = sorted;
            this.pops = pops;
            this.pushes = pushes;
            this.window = window;
            this.comparisons = comparisons;
            this.swaps = swaps;
        }

        /** The values in order. */
        public int[] sorted() {
            return sorted.clone();
        }

        /** How many values came out of the heap. */
        public int pops() {
            return pops;
        }

        /** How many values went into the heap. */
        public int pushes() {
            return pushes;
        }

        /** The largest the heap ever was. */
        public int window() {
            return window;
        }

        /** How many neighbours the insertion reading compared. */
        public int comparisons() {
            return comparisons;
        }

        /** How many neighbours the insertion reading swapped. */
        public int swaps() {
            return swaps;
        }
    }

    /** Sorts by holding the next k plus one values in a min heap. */
    public static Run byHeap(int[] values, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        int[] out = new int[values.length];
        int at = 0;
        int pops = 0;
        int pushes = 0;
        int window = 0;
        for (int i = 0; i < values.length; i++) {
            heap.add(values[i]);
            pushes++;
            if (heap.size() > window) {
                window = heap.size();
            }
            if (heap.size() > k) {
                out[at++] = heap.poll();
                pops++;
            }
        }
        while (!heap.isEmpty()) {
            out[at++] = heap.poll();
            pops++;
        }
        return new Run(out, pops, pushes, window, 0, 0);
    }

    /** Sorts by an insertion sort that never looks further back than k places. */
    public static Run byInsertion(int[] values, int k) {
        int[] out = values.clone();
        int comparisons = 0;
        int swaps = 0;
        for (int i = 1; i < out.length; i++) {
            int j = i;
            while (j > 0 && i - j < k) {
                comparisons++;
                if (out[j] >= out[j - 1]) {
                    break;
                }
                int swap = out[j];
                out[j] = out[j - 1];
                out[j - 1] = swap;
                swaps++;
                j--;
            }
        }
        return new Run(out, 0, 0, Math.min(k + 1, out.length), comparisons, swaps);
    }

    /** Whether every value is at most {@code k} places from where it belongs, which the row assumes. */
    public static boolean isKSorted(int[] values, int k) {
        int[] sorted = values.clone();
        Arrays.sort(sorted);
        for (int i = 0; i < values.length; i++) {
            int home = Arrays.binarySearch(sorted, values[i]);
            if (home < 0) {
                home = -home - 1;
            }
            if (Math.abs(home - i) > k) {
                return false;
            }
        }
        return true;
    }
}
