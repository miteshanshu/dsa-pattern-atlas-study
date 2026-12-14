package atlas.atgen;

/** The counters of one generation run, printed in one line. */
public final class GenStats {
    private final int produced;
    private final int enqueues;
    private final int dequeues;
    private final int peak;

    GenStats(int produced, int enqueues, int dequeues, int peak) {
        this.produced = produced;
        this.enqueues = enqueues;
        this.dequeues = dequeues;
        this.peak = peak;
    }

    public int produced() {
        return produced;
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
        return "produced " + produced + " enqueues " + enqueues + " dequeues " + dequeues + " peak " + peak;
    }
}
