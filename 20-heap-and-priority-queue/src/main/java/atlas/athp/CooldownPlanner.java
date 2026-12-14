package atlas.athp;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.PriorityQueue;

/**
 * Finds the shortest schedule that runs every task while the same task waits out a cooldown.
 *
 * <p>Two readings answer it. The first keeps a max heap of the remaining counts and a queue of the
 * tasks that are cooling down; each interval it places the most frequent task that is allowed right
 * now, sends it back to the queue with the interval at which it becomes allowed again, and idles only
 * when the queue is the only thing left. The second reads the answer straight off the counts: the most
 * frequent task needs a full block of its own, one copy followed by the cooldown, and any task that
 * fills one of those gaps costs nothing extra, so the answer is that block plus the tasks that share
 * the largest count, never less than the number of tasks itself.</p>
 */
public final class CooldownPlanner {

    private CooldownPlanner() {
    }

    /** One schedule together with what the reading counted. */
    public static final class Run {

        private final String plan;
        private final int intervals;
        private final int idles;
        private final int pops;
        private final int waits;
        private final int releases;

        Run(String plan, int intervals, int idles, int pops, int waits, int releases) {
            this.plan = plan;
            this.intervals = intervals;
            this.idles = idles;
            this.pops = pops;
            this.waits = waits;
            this.releases = releases;
        }

        /** The labels in the order they run, with a dash for every interval that idles. */
        public String plan() {
            return plan;
        }

        /** How many intervals the schedule takes. */
        public int intervals() {
            return intervals;
        }

        /** How many of those intervals idle. */
        public int idles() {
            return idles;
        }

        /** How many times a task came off the heap. */
        public int pops() {
            return pops;
        }

        /** How many times a task went into the cooldown queue. */
        public int waits() {
            return waits;
        }

        /** How many times a task came back out of the cooldown queue. */
        public int releases() {
            return releases;
        }
    }

    /**
     * Schedules by taking the most frequent allowed task each interval and cooling it down for
     * {@code n} intervals.
     */
    public static Run byHeap(char[] tasks, int n) {
        int[] counts = new int[26];
        for (char task : tasks) {
            counts[task - 'A']++;
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(other[0], one[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        for (int c = 0; c < 26; c++) {
            if (counts[c] > 0) {
                heap.add(new int[] {counts[c], c});
            }
        }
        Deque<int[]> cooling = new ArrayDeque<>();
        StringBuilder plan = new StringBuilder();
        int time = 0;
        int idles = 0;
        int pops = 0;
        int waits = 0;
        int releases = 0;
        while (!heap.isEmpty() || !cooling.isEmpty()) {
            while (!cooling.isEmpty() && cooling.peekFirst()[2] <= time) {
                int[] ready = cooling.pollFirst();
                heap.add(new int[] {ready[0], ready[1]});
                releases++;
            }
            if (heap.isEmpty()) {
                int next = cooling.peekFirst()[2];
                for (int i = time; i < next; i++) {
                    plan.append('-');
                }
                idles += next - time;
                time = next;
                continue;
            }
            int[] top = heap.poll();
            pops++;
            plan.append((char) ('A' + top[1]));
            top[0]--;
            if (top[0] > 0) {
                cooling.addLast(new int[] {top[0], top[1], time + n + 1});
                waits++;
            }
            time++;
        }
        return new Run(plan.toString(), time, idles, pops, waits, releases);
    }

    /**
     * Reads the answer off the counts: the most frequent task's block of one copy plus {@code n}
     * cooldown intervals, plus one interval for every task that shares the largest count, and never
     * fewer intervals than there are tasks.
     */
    public static int byFormula(char[] tasks, int n) {
        int[] counts = new int[26];
        for (char task : tasks) {
            counts[task - 'A']++;
        }
        int most = 0;
        int sharing = 0;
        for (int count : counts) {
            if (count > most) {
                most = count;
                sharing = 1;
            } else if (count == most && count > 0) {
                sharing++;
            }
        }
        if (most == 0) {
            return 0;
        }
        int block = (most - 1) * (n + 1) + sharing;
        return Math.max(block, tasks.length);
    }
}
