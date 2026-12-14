package atlas.athp;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.PriorityQueue;

/**
 * Joins ropes into one rope at the least total cost, where joining two ropes costs their lengths.
 *
 * <p>Two readings answer it. The first keeps a min heap of the rope lengths, takes the two shortest
 * each round and pushes their sum back, so every round pays for the two ropes that are cheapest to
 * pay for now. The second sorts the ropes first and keeps two queues, the unjoined ropes and the
 * joined ones, both increasing, and takes the two shortest from their fronts, which needs no heap at
 * all. Both readings pay the same total, and that total is the least possible because every rope is
 * paid for once per join it takes part in.</p>
 */
public final class RopeMerge {

    private RopeMerge() {
    }

    /** One set of joins together with what the reading counted. */
    public static final class Run {

        private final long cost;
        private final int merges;
        private final int pops;
        private final int pushes;
        private final String plan;

        Run(long cost, int merges, int pops, int pushes, String plan) {
            this.cost = cost;
            this.merges = merges;
            this.pops = pops;
            this.pushes = pushes;
            this.plan = plan;
        }

        /** The total paid for every join. */
        public long cost() {
            return cost;
        }

        /** How many joins were made, which is one fewer than the number of ropes. */
        public int merges() {
            return merges;
        }

        /** How many times a rope came off the heap. */
        public int pops() {
            return pops;
        }

        /** How many joined ropes went back into the heap. */
        public int pushes() {
            return pushes;
        }

        /** The joins in order, as sums. */
        public String plan() {
            return plan;
        }
    }

    /** Joins by taking the two shortest ropes from a min heap each round. */
    public static Run byHeap(int[] ropes) {
        PriorityQueue<Long> heap = new PriorityQueue<>();
        for (int rope : ropes) {
            heap.add((long) rope);
        }
        long cost = 0;
        int merges = 0;
        int pops = 0;
        int pushes = 0;
        StringBuilder plan = new StringBuilder();
        while (heap.size() > 1) {
            long first = heap.poll();
            long second = heap.poll();
            pops += 2;
            long joined = first + second;
            cost += joined;
            merges++;
            if (plan.length() > 0) {
                plan.append("; ");
            }
            plan.append(first).append('+').append(second).append('=').append(joined);
            if (!heap.isEmpty()) {
                heap.add(joined);
                pushes++;
            }
        }
        return new Run(cost, merges, pops, pushes, plan.toString());
    }

    /** Joins by sorting first and then reading two queues from their fronts. */
    public static Run byTwoQueues(int[] ropes) {
        int[] sorted = ropes.clone();
        Arrays.sort(sorted);
        Deque<Long> unjoined = new ArrayDeque<>();
        for (int rope : sorted) {
            unjoined.addLast((long) rope);
        }
        Deque<Long> joined = new ArrayDeque<>();
        long cost = 0;
        int merges = 0;
        StringBuilder plan = new StringBuilder();
        while (unjoined.size() + joined.size() > 1) {
            long first = take(unjoined, joined);
            long second = take(unjoined, joined);
            long sum = first + second;
            cost += sum;
            merges++;
            if (plan.length() > 0) {
                plan.append("; ");
            }
            plan.append(first).append('+').append(second).append('=').append(sum);
            joined.addLast(sum);
        }
        return new Run(cost, merges, merges * 2, merges, plan.toString());
    }

    private static long take(Deque<Long> unjoined, Deque<Long> joined) {
        if (unjoined.isEmpty()) {
            return joined.pollFirst();
        }
        if (joined.isEmpty()) {
            return unjoined.pollFirst();
        }
        return unjoined.peekFirst() <= joined.peekFirst() ? unjoined.pollFirst() : joined.pollFirst();
    }
}
