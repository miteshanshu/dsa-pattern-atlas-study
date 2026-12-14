package atlas.greedy;

import java.util.Arrays;

/**
 * Schedules unit-time jobs with deadlines and profits, taking the most profitable set that fits.
 *
 * <p>Every job takes one unit of time and may start no later than its deadline, so the answer is a
 * set of jobs that can be laid out in the first slots. Sorting the jobs by profit and placing each
 * one in the latest slot at or before its deadline is safe because a job with a later deadline can
 * use any slot an earlier one could, so the latest free slot leaves the most room for the rest.</p>
 *
 * <p>The slots array walks back one slot at a time to find that free slot; the parent array answers
 * the same question by pointing every taken slot at the next free one, which is the union-find
 * version and costs almost nothing per step after the first.</p>
 */
public final class JobSequencing {

    private JobSequencing() {
    }

    /** The profit taken, how many jobs were taken, and how many slots the reading touched. */
    public static final class Run {

        private final int profit;
        private final int taken;
        private final int steps;

        Run(int profit, int taken, int steps) {
            this.profit = profit;
            this.taken = taken;
            this.steps = steps;
        }

        /** The total profit of the jobs taken. */
        public int profit() {
            return profit;
        }

        /** How many jobs were taken. */
        public int taken() {
            return taken;
        }

        /** How many slots the reading looked at, taken or not. */
        public int steps() {
            return steps;
        }
    }

    /** Sorts by profit and places every job in the latest free slot at or before its deadline. */
    public static Run bySlots(int[][] jobs, int slots) {
        int[][] byProfit = jobs.clone();
        Arrays.sort(byProfit, (one, other) -> Integer.compare(other[1], one[1]));
        boolean[] used = new boolean[slots + 1];
        int profit = 0;
        int taken = 0;
        int steps = 0;
        for (int[] job : byProfit) {
            steps++;
            int slot = Math.min(job[0], slots);
            while (slot >= 1 && used[slot]) {
                slot--;
                steps++;
            }
            if (slot >= 1) {
                used[slot] = true;
                taken++;
                profit += job[1];
            }
        }
        return new Run(profit, taken, steps);
    }

    /** The same reading with a parent array that points every taken slot at the next free one. */
    public static Run byUnionFind(int[][] jobs, int slots) {
        int[][] byProfit = jobs.clone();
        Arrays.sort(byProfit, (one, other) -> Integer.compare(other[1], one[1]));
        int[] parent = new int[slots + 1];
        for (int i = 0; i <= slots; i++) {
            parent[i] = i;
        }
        int profit = 0;
        int taken = 0;
        int steps = 0;
        for (int[] job : byProfit) {
            steps++;
            int slot = find(parent, Math.min(job[0], slots));
            if (slot >= 1) {
                parent[slot] = slot - 1;
                taken++;
                profit += job[1];
            }
        }
        return new Run(profit, taken, steps);
    }

    private static int find(int[] parent, int slot) {
        while (parent[slot] != slot) {
            parent[slot] = parent[parent[slot]];
            slot = parent[slot];
        }
        return slot;
    }

    /**
     * Tries every subset of the jobs and keeps the best one that can be laid out in the slots, for
     * small inputs.
     */
    public static int brute(int[][] jobs, int slots) {
        int best = 0;
        for (int mask = 0; mask < (1 << jobs.length); mask++) {
            int[] deadlines = new int[Integer.bitCount(mask)];
            int at = 0;
            int profit = 0;
            for (int i = 0; i < jobs.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    deadlines[at++] = Math.min(jobs[i][0], slots);
                    profit += jobs[i][1];
                }
            }
            if (profit <= best) {
                continue;
            }
            Arrays.sort(deadlines);
            boolean fits = true;
            for (int i = 0; i < deadlines.length; i++) {
                if (deadlines[i] < i + 1) {
                    fits = false;
                    break;
                }
            }
            if (fits) {
                best = profit;
            }
        }
        return best;
    }
}
