package atlas.athp;

import java.util.PriorityQueue;

/** LeetCode 1882. Process Tasks Using Servers. */
public final class Q1882 {

    private Q1882() {
    }

    /**
     * The server each task is given to, where the free server with the smallest weight wins and the
     * smallest index breaks a tie.
     *
     * <p>Two heaps hold the servers: a min heap of the free ones ordered by weight and index, and a
     * min heap of the busy ones ordered by the time they free up. A task takes the best free server,
     * which then becomes busy until the task finishes, and every server whose time has come moves
     * back to the free heap before the next task is placed.</p>
     */
    public static int[] assignTasks(int[] servers, int[] tasks) {
        PriorityQueue<int[]> free = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Integer.compare(one[0], other[0]);
            }
            return Integer.compare(one[1], other[1]);
        });
        PriorityQueue<long[]> busy = new PriorityQueue<>((one, other) -> {
            if (one[0] != other[0]) {
                return Long.compare(one[0], other[0]);
            }
            if (one[1] != other[1]) {
                return Long.compare(one[1], other[1]);
            }
            return Long.compare(one[2], other[2]);
        });
        for (int i = 0; i < servers.length; i++) {
            free.add(new int[] {servers[i], i});
        }
        int[] answer = new int[tasks.length];
        long time = 0;
        for (int i = 0; i < tasks.length; i++) {
            while (!busy.isEmpty() && busy.peek()[0] <= time) {
                long[] done = busy.poll();
                free.add(new int[] {(int) done[1], (int) done[2]});
            }
            if (free.isEmpty()) {
                time = busy.peek()[0];
                while (!busy.isEmpty() && busy.peek()[0] <= time) {
                    long[] done = busy.poll();
                    free.add(new int[] {(int) done[1], (int) done[2]});
                }
            }
            int[] chosen = free.poll();
            answer[i] = chosen[1];
            busy.add(new long[] {time + tasks[i], chosen[0], chosen[1]});
            time++;
        }
        return answer;
    }
}
