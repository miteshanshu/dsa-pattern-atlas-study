package atlas.attask;

/** What one schedule produced: the order the jobs finished in, when each one finished, and the counters. */
public final class Schedule {

    private final int[] order;
    private final int[] finish;
    private final TaskStats stats;

    Schedule(int[] order, int[] finish, TaskStats stats) {
        this.order = order;
        this.finish = finish;
        this.stats = stats;
    }

    public int[] order() {
        return order.clone();
    }

    public int[] finishTimes() {
        return finish.clone();
    }

    public int completed() {
        return order.length;
    }

    public int makespan() {
        return finish.length == 0 ? 0 : finish[finish.length - 1];
    }

    /** When the job with this label finished, or -1 when it never ran. */
    public int finishTimeOf(int id) {
        for (int i = 0; i < order.length; i++) {
            if (order[i] == id) {
                return finish[i];
            }
        }
        return -1;
    }

    public TaskStats stats() {
        return stats;
    }
}
