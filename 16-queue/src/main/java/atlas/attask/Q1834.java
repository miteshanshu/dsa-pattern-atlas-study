package atlas.attask;

/** 1834. Single-Threaded CPU. */
public final class Q1834 {

    private Q1834() {
    }

    /** The order a single-threaded CPU finishes the tasks, shortest processing time first at every idle moment. */
    public static int[] getOrder(int[][] tasks) {
        if (tasks == null) {
            throw new IllegalArgumentException("tasks must not be null");
        }
        if (tasks.length == 0) {
            throw new IllegalArgumentException("a run holds at least one task");
        }
        for (int[] task : tasks) {
            if (task == null || task.length != 2) {
                throw new IllegalArgumentException("a task is an arrival and a cost");
            }
            if (task[0] < 0) {
                throw new IllegalArgumentException("a task arrives at zero or later");
            }
            if (task[1] < 1) {
                throw new IllegalArgumentException("a task costs at least one tick");
            }
        }
        int count = tasks.length;
        Integer[] arrival = new Integer[count];
        Job[] jobs = new Job[count];
        for (int i = 0; i < count; i++) {
            arrival[i] = i;
            jobs[i] = new Job(i, tasks[i][1], tasks[i][1]);
        }
        java.util.Arrays.sort(arrival, (a, b) -> tasks[a][0] != tasks[b][0]
                ? Integer.compare(tasks[a][0], tasks[b][0])
                : Integer.compare(a, b));
        TaskHeap ready = new TaskHeap(jobs);
        int[] answer = new int[count];
        int filled = 0;
        int next = 0;
        long time = 0;
        while (filled < count) {
            if (ready.isEmpty() && next < count && tasks[arrival[next]][0] > time) {
                time = tasks[arrival[next]][0];
            }
            while (next < count && tasks[arrival[next]][0] <= time) {
                ready.offer(arrival[next]);
                next++;
            }
            int index = ready.poll();
            time += tasks[index][1];
            answer[filled++] = index;
        }
        return answer;
    }
}
