package atlas.attask;

import java.util.Arrays;

/** A priority schedule: the most urgent ready job runs to its end before the next one starts. */
public final class UrgentFirst {

    private UrgentFirst() {
    }

    public static Schedule run(Job[] jobs, TaskStats stats) {
        if (jobs == null) {
            throw new IllegalArgumentException("jobs must not be null");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        TaskHeap ready = new TaskHeap(jobs);
        for (int i = 0; i < jobs.length; i++) {
            ready.offer(i);
            stats.recordOffer(ready.size());
        }
        int[] order = new int[jobs.length];
        int[] finish = new int[jobs.length];
        int done = 0;
        int ticks = 0;
        while (!ready.isEmpty()) {
            int index = ready.poll();
            stats.recordPoll();
            ticks += jobs[index].burst();
            stats.recordTicks(jobs[index].burst());
            order[done] = jobs[index].id();
            finish[done] = ticks;
            done++;
            stats.recordCompletion();
        }
        return new Schedule(Arrays.copyOf(order, done), Arrays.copyOf(finish, done), stats);
    }
}
