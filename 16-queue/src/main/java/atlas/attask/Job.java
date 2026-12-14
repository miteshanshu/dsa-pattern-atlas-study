package atlas.attask;

/** One unit of work: a label, how long it needs and how urgent it is. */
public final class Job {

    private final int id;
    private final int burst;
    private final int priority;

    public Job(int id, int burst, int priority) {
        if (id < 0) {
            throw new IllegalArgumentException("a job has a label of zero or more");
        }
        if (burst < 1) {
            throw new IllegalArgumentException("a job needs at least one tick");
        }
        if (priority < 0) {
            throw new IllegalArgumentException("a priority is zero or more");
        }
        this.id = id;
        this.burst = burst;
        this.priority = priority;
    }

    public int id() {
        return id;
    }

    public int burst() {
        return burst;
    }

    public int priority() {
        return priority;
    }

    @Override
    public String toString() {
        return "J" + id;
    }
}
