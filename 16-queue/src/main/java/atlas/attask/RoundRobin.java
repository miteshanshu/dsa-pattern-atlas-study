package atlas.attask;

import java.util.Arrays;

/** A first-in first-out schedule: the oldest waiting job runs one quantum and goes to the back. */
public final class RoundRobin {

    private RoundRobin() {
    }

    public static Schedule run(Job[] jobs, int quantum, TaskStats stats) {
        if (jobs == null) {
            throw new IllegalArgumentException("jobs must not be null");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        if (quantum < 1) {
            throw new IllegalArgumentException("a quantum is at least one tick");
        }
        int[] remaining = new int[jobs.length];
        TaskQueue line = new TaskQueue();
        for (int i = 0; i < jobs.length; i++) {
            remaining[i] = jobs[i].burst();
            line.offer(i);
            stats.recordOffer(line.size());
        }
        int[] order = new int[jobs.length];
        int[] finish = new int[jobs.length];
        int done = 0;
        int ticks = 0;
        while (!line.isEmpty()) {
            int index = line.poll();
            stats.recordPoll();
            int slice = Math.min(quantum, remaining[index]);
            remaining[index] -= slice;
            ticks += slice;
            stats.recordTicks(slice);
            if (remaining[index] == 0) {
                order[done] = jobs[index].id();
                finish[done] = ticks;
                done++;
                stats.recordCompletion();
            } else {
                line.offer(index);
                stats.recordOffer(line.size());
                stats.recordRequeue();
            }
        }
        return new Schedule(Arrays.copyOf(order, done), Arrays.copyOf(finish, done), stats);
    }
}
