package atlas.atreverse;

/** The counters of one queue, printed in one line. */
public final class LineStats {
    private final int enqueues;
    private final int dequeues;
    private final int peak;

    LineStats(int enqueues, int dequeues, int peak) {
        this.enqueues = enqueues;
        this.dequeues = dequeues;
        this.peak = peak;
    }

    public int enqueues() {
        return enqueues;
    }

    public int dequeues() {
        return dequeues;
    }

    public int peak() {
        return peak;
    }

    @Override
    public String toString() {
        return "enqueues " + enqueues + " dequeues " + dequeues + " peak " + peak;
    }
}
