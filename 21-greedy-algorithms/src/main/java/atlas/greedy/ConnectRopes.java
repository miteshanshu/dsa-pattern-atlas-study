package atlas.greedy;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Joins a set of ropes into one at the least total cost, by joining the two shortest each time.
 *
 * <p>Joining two ropes costs their combined length, and the joined rope can be joined again, so the total is
 * the sum of every length times the number of joins it takes part in. Joining the two shortest each time is
 * the reading that keeps the long ropes out of the early joins, and it is the same reading Huffman's tree
 * building uses.</p>
 *
 * <p>The row reads it two ways and checks both against a search. A heap holds the lengths and gives the two
 * shortest in a logarithmic step; two queues, one of the sorted ropes and one of the joined lengths, give the
 * same order without a heap, because both queues are already sorted and the two shortest are always at their
 * fronts.</p>
 */
public final class ConnectRopes {

    private ConnectRopes() {
    }

    /** The total cost of joining the ropes and how many joins it took. */
    public static final class Run {

        private final int cost;
        private final int steps;

        Run(int cost, int steps) {
            this.cost = cost;
            this.steps = steps;
        }

        /** The sum of the joined lengths. */
        public int cost() {
            return cost;
        }

        /** How many joins were made, one fewer than the number of ropes. */
        public int steps() {
            return steps;
        }
    }

    /** Joins the two shortest ropes each time, with a heap holding the lengths. */
    public static Run join(int[] ropes) {
        if (ropes.length <= 1) {
            return new Run(0, 0);
        }
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int rope : ropes) {
            heap.add(rope);
        }
        int cost = 0;
        int steps = 0;
        while (heap.size() > 1) {
            int first = heap.poll();
            int second = heap.poll();
            cost += first + second;
            steps++;
            heap.add(first + second);
        }
        return new Run(cost, steps);
    }

    /**
     * The same cost by keeping two sorted queues instead of a heap.
     *
     * <p>The ropes are sorted once, and every joined length goes to the back of a second queue. Both queues
     * are sorted, so the two shortest lengths are always at the front of one of them, and the reading takes
     * the smaller of the two fronts.</p>
     */
    public static Run joinByQueues(int[] ropes) {
        if (ropes.length <= 1) {
            return new Run(0, 0);
        }
        int[] sorted = Arrays.copyOf(ropes, ropes.length);
        Arrays.sort(sorted);
        int[] joined = new int[ropes.length - 1];
        int ropeAt = 0;
        int joinedAt = 0;
        int joinedEnd = 0;
        int cost = 0;
        int steps = 0;
        while (steps < ropes.length - 1) {
            int first;
            if (ropeAt < sorted.length && (joinedAt == joinedEnd || sorted[ropeAt] <= joined[joinedAt])) {
                first = sorted[ropeAt++];
            } else {
                first = joined[joinedAt++];
            }
            int second;
            if (ropeAt < sorted.length && (joinedAt == joinedEnd || sorted[ropeAt] <= joined[joinedAt])) {
                second = sorted[ropeAt++];
            } else {
                second = joined[joinedAt++];
            }
            int sum = first + second;
            cost += sum;
            joined[joinedEnd++] = sum;
            steps++;
        }
        return new Run(cost, steps);
    }

    /**
     * The cheapest total by trying every order of joins.
     *
     * <p>Each step joins any two of the ropes still standing, so the search walks every possible order and
     * returns the smallest total. It is exponential and meant for a handful of ropes only, which is what makes
     * it a check on the reading rather than an answer.</p>
     */
    public static int brute(int[] ropes) {
        int[] live = new int[ropes.length];
        System.arraycopy(ropes, 0, live, 0, ropes.length);
        return walk(live, ropes.length);
    }

    private static int walk(int[] live, int size) {
        if (size <= 1) {
            return 0;
        }
        int best = Integer.MAX_VALUE;
        for (int first = 0; first < size; first++) {
            for (int second = first + 1; second < size; second++) {
                int merged = live[first] + live[second];
                int[] next = new int[size - 1];
                int at = 0;
                for (int keep = 0; keep < size; keep++) {
                    if (keep != first && keep != second) {
                        next[at++] = live[keep];
                    }
                }
                next[at] = merged;
                int total = merged + walk(next, size - 1);
                if (total < best) {
                    best = total;
                }
            }
        }
        return best;
    }
}
