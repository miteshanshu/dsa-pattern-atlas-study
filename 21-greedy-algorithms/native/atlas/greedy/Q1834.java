package atlas.greedy;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Orders the tasks a single processor runs, taking the shortest available task whenever the processor frees up.
 *
 * <p>Tasks are sorted by when they arrive. At each step the processor takes the shortest task that has already
 * arrived, which is the choice that keeps the average wait down and is the order the problem asks for. A heap
 * of available tasks keeps the shortest on top, and a jump moves the clock to the next arrival when nothing is
 * waiting.</p>
 */
public final class Q1834 {

    private Q1834() {
    }

    /** The order the tasks run in, as task indices. */
    public static int[] getOrder(int[][] tasks) {
        int size = tasks.length;
        Integer[] order = new Integer[size];
        for (int at = 0; at < size; at++) {
            order[at] = at;
        }
        Arrays.sort(order, (a, b) -> tasks[a][0] != tasks[b][0] ? tasks[a][0] - tasks[b][0]
                : tasks[a][1] != tasks[b][1] ? tasks[a][1] - tasks[b][1] : a - b);
        PriorityQueue<int[]> ready = new PriorityQueue<>((a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
        int[] result = new int[size];
        int next = 0;
        int done = 0;
        long clock = 0;
        while (done < size) {
            if (ready.isEmpty() && next < size && clock < tasks[order[next]][0]) {
                clock = tasks[order[next]][0];
            }
            while (next < size && tasks[order[next]][0] <= clock) {
                ready.add(new int[] {tasks[order[next]][1], order[next]});
                next++;
            }
            int[] job = ready.poll();
            clock += job[0];
            result[done++] = job[1];
        }
        return result;
    }

    /**
     * The same order by rescanning every available task instead of keeping a heap.
     *
     * <p>At each step the scan looks at every task that has arrived and has not run, and takes the shortest,
     * breaking ties by the smaller index. It is the same rule with none of the machinery, which is what makes
     * it a check on the heap version.</p>
     */
    public static int[] simulate(int[][] tasks) {
        int size = tasks.length;
        boolean[] ran = new boolean[size];
        int[] result = new int[size];
        long clock = 0;
        for (int done = 0; done < size; done++) {
            int pick = -1;
            for (int at = 0; at < size; at++) {
                if (!ran[at] && tasks[at][0] <= clock
                        && (pick < 0 || tasks[at][1] < tasks[pick][1]
                        || (tasks[at][1] == tasks[pick][1] && at < pick))) {
                    pick = at;
                }
            }
            if (pick < 0) {
                long earliest = Long.MAX_VALUE;
                for (int at = 0; at < size; at++) {
                    if (!ran[at] && tasks[at][0] < earliest) {
                        earliest = tasks[at][0];
                    }
                }
                clock = earliest;
                for (int at = 0; at < size; at++) {
                    if (!ran[at] && tasks[at][0] <= clock
                            && (pick < 0 || tasks[at][1] < tasks[pick][1]
                            || (tasks[at][1] == tasks[pick][1] && at < pick))) {
                        pick = at;
                    }
                }
            }
            ran[pick] = true;
            clock += tasks[pick][1];
            result[done] = pick;
        }
        return result;
    }
}
