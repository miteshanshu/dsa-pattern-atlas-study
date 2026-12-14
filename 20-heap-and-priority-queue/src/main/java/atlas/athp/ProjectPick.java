package atlas.athp;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Chooses at most k projects to fund, where a project needs some capital to start and adds some
 * profit to the capital once it is finished.
 *
 * <p>Two readings answer it. The first sorts the projects by the capital they need and keeps a max
 * heap of the profits of the projects that are affordable right now: each round takes the largest
 * profit from the heap and adds it to the capital, which can only make more projects affordable. The
 * second never sorts and never uses a heap: each round it scans every project for the best affordable
 * one that has not been taken, which costs a scan per round.</p>
 */
public final class ProjectPick {

    private ProjectPick() {
    }

    /** The capital reached together with what the reading counted. */
    public static final class Run {

        private final int capital;
        private final int rounds;
        private final int pushes;
        private final int pops;
        private final int scans;

        Run(int capital, int rounds, int pushes, int pops, int scans) {
            this.capital = capital;
            this.rounds = rounds;
            this.pushes = pushes;
            this.pops = pops;
            this.scans = scans;
        }

        /** The capital after the last round. */
        public int capital() {
            return capital;
        }

        /** How many projects were funded. */
        public int rounds() {
            return rounds;
        }

        /** How many projects became affordable and went into the heap. */
        public int pushes() {
            return pushes;
        }

        /** How many projects came out of the heap. */
        public int pops() {
            return pops;
        }

        /** How many projects the scanning reading looked at. */
        public int scans() {
            return scans;
        }
    }

    /** Sorts by the capital needed and takes the largest affordable profit each round. */
    public static Run bySortAndHeap(int k, int capital, int[] profits, int[] required) {
        int n = profits.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (one, other) -> Integer.compare(required[one], required[other]));
        PriorityQueue<Integer> heap = new PriorityQueue<>((one, other) -> Integer.compare(other, one));
        int cash = capital;
        int at = 0;
        int rounds = 0;
        int pushes = 0;
        int pops = 0;
        for (int round = 0; round < k; round++) {
            while (at < n && required[order[at]] <= cash) {
                heap.add(profits[order[at]]);
                pushes++;
                at++;
            }
            if (heap.isEmpty()) {
                break;
            }
            cash += heap.poll();
            pops++;
            rounds++;
        }
        return new Run(cash, rounds, pushes, pops, 0);
    }

    /** Scans every project each round for the best affordable one that has not been taken. */
    public static Run byScan(int k, int capital, int[] profits, int[] required) {
        int n = profits.length;
        boolean[] taken = new boolean[n];
        int cash = capital;
        int rounds = 0;
        int scans = 0;
        for (int round = 0; round < k; round++) {
            int best = -1;
            for (int i = 0; i < n; i++) {
                scans++;
                if (taken[i] || required[i] > cash) {
                    continue;
                }
                if (best < 0 || profits[i] > profits[best]) {
                    best = i;
                }
            }
            if (best < 0) {
                break;
            }
            taken[best] = true;
            cash += profits[best];
            rounds++;
        }
        return new Run(cash, rounds, 0, rounds, scans);
    }
}
