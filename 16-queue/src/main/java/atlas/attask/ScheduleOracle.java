package atlas.attask;

import java.util.ArrayList;
import java.util.List;

/** The same two schedules found without a queue and without a heap, by replaying a plain list. */
public final class ScheduleOracle {

    private ScheduleOracle() {
    }

    /** Finish times by position in the order the jobs finish, replayed one quantum at a time on a list. */
    public static int[] fifoFinishTimes(Job[] jobs, int quantum) {
        if (jobs == null || quantum < 1) {
            throw new IllegalArgumentException("a line needs jobs and a quantum");
        }
        int[] remaining = new int[jobs.length];
        List<Integer> line = new ArrayList<>();
        for (int i = 0; i < jobs.length; i++) {
            remaining[i] = jobs[i].burst();
            line.add(i);
        }
        List<Integer> finish = new ArrayList<>();
        int ticks = 0;
        while (!line.isEmpty()) {
            int index = line.remove(0);
            int slice = Math.min(quantum, remaining[index]);
            remaining[index] -= slice;
            ticks += slice;
            if (remaining[index] == 0) {
                finish.add(ticks);
            } else {
                line.add(index);
            }
        }
        int[] answer = new int[finish.size()];
        for (int i = 0; i < answer.length; i++) {
            answer[i] = finish.get(i);
        }
        return answer;
    }

    /** Finish times of the most urgent first schedule, found by scanning for the smallest priority each turn. */
    public static int[] urgentFinishTimes(Job[] jobs) {
        if (jobs == null) {
            throw new IllegalArgumentException("jobs must not be null");
        }
        boolean[] done = new boolean[jobs.length];
        int[] answer = new int[jobs.length];
        int ticks = 0;
        for (int turn = 0; turn < jobs.length; turn++) {
            int best = -1;
            for (int i = 0; i < jobs.length; i++) {
                if (done[i]) {
                    continue;
                }
                if (best < 0 || jobs[i].priority() < jobs[best].priority()
                        || (jobs[i].priority() == jobs[best].priority() && jobs[i].id() < jobs[best].id())) {
                    best = i;
                }
            }
            done[best] = true;
            ticks += jobs[best].burst();
            answer[turn] = ticks;
        }
        return answer;
    }
}
