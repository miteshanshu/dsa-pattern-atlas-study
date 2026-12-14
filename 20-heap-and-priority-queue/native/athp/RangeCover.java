package atlas.athp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Finds the smallest range of numbers that contains at least one number from every list.
 *
 * <p>Two readings answer it. The first keeps a min heap of one head per list and the largest head it
 * has ever pushed: the range from the heap's front to that largest head always contains one number
 * from every list, so each round measures it and then advances the list whose head is the front. The
 * second merges every number with the list it came from, sorts the merge, and slides a window over it
 * while counting how many lists the window covers, which needs no heap at all.</p>
 */
public final class RangeCover {

    private RangeCover() {
    }

    /** The smallest range together with what the reading counted. */
    public static final class Run {

        private final int low;
        private final int high;
        private final int pops;
        private final int pushes;
        private final int windows;

        Run(int low, int high, int pops, int pushes, int windows) {
            this.low = low;
            this.high = high;
            this.pops = pops;
            this.pushes = pushes;
            this.windows = windows;
        }

        /** The smallest number of the range. */
        public int low() {
            return low;
        }

        /** The largest number of the range. */
        public int high() {
            return high;
        }

        /** How wide the range is, which is the high minus the low. */
        public int width() {
            return high - low;
        }

        /** How many heads came off the heap. */
        public int pops() {
            return pops;
        }

        /** How many heads went into the heap. */
        public int pushes() {
            return pushes;
        }

        /** How many ranges were measured. */
        public int windows() {
            return windows;
        }
    }

    /** Measures the range from the heap's front to the largest head pushed so far. */
    public static Run byHeap(int[][] lists) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        int largest = Integer.MIN_VALUE;
        int pops = 0;
        int pushes = 0;
        int windows = 0;
        int bestLow = 0;
        int bestHigh = 0;
        boolean first = true;
        for (int list = 0; list < lists.length; list++) {
            if (lists[list].length == 0) {
                return new Run(0, 0, 0, 0, 0);
            }
            heap.add(new int[] {lists[list][0], list, 0});
            pushes++;
            largest = Math.max(largest, lists[list][0]);
        }
        while (true) {
            int[] head = heap.poll();
            pops++;
            int low = head[0];
            windows++;
            if (first || largest - low < bestHigh - bestLow) {
                bestLow = low;
                bestHigh = largest;
                first = false;
            }
            int next = head[2] + 1;
            if (next == lists[head[1]].length) {
                break;
            }
            int value = lists[head[1]][next];
            heap.add(new int[] {value, head[1], next});
            pushes++;
            largest = Math.max(largest, value);
        }
        return new Run(bestLow, bestHigh, pops, pushes, windows);
    }

    /** Merges every number with its list, sorts, and slides a window that covers every list. */
    public static Run bySweep(int[][] lists) {
        int total = 0;
        for (int[] list : lists) {
            if (list.length == 0) {
                return new Run(0, 0, 0, 0, 0);
            }
            total += list.length;
        }
        int[][] merged = new int[total][2];
        int at = 0;
        for (int list = 0; list < lists.length; list++) {
            for (int value : lists[list]) {
                merged[at][0] = value;
                merged[at][1] = list;
                at++;
            }
        }
        Arrays.sort(merged, (one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        int[] covered = new int[lists.length];
        int distinct = 0;
        int bestLow = 0;
        int bestHigh = 0;
        int windows = 0;
        int left = 0;
        boolean first = true;
        for (int right = 0; right < merged.length; right++) {
            if (covered[merged[right][1]] == 0) {
                distinct++;
            }
            covered[merged[right][1]]++;
            while (distinct == lists.length) {
                windows++;
                int low = merged[left][0];
                int high = merged[right][0];
                if (first || high - low < bestHigh - bestLow) {
                    bestLow = low;
                    bestHigh = high;
                    first = false;
                }
                covered[merged[left][1]]--;
                if (covered[merged[left][1]] == 0) {
                    distinct--;
                }
                left++;
            }
        }
        return new Run(bestLow, bestHigh, 0, 0, windows);
    }
}
