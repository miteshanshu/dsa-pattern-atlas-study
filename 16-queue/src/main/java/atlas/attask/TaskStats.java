package atlas.attask;

/** The counters one schedule keeps. */
public final class TaskStats {

    private int ticks;
    private int offers;
    private int polls;
    private int requeues;
    private int completions;
    private int peak;

    void recordTicks(int count) {
        ticks += count;
    }

    void recordOffer(int size) {
        offers++;
        peak = Math.max(peak, size);
    }

    void recordPoll() {
        polls++;
    }

    void recordRequeue() {
        requeues++;
    }

    void recordCompletion() {
        completions++;
    }

    public int ticks() {
        return ticks;
    }

    public int offers() {
        return offers;
    }

    public int polls() {
        return polls;
    }

    public int requeues() {
        return requeues;
    }

    public int completions() {
        return completions;
    }

    public int peak() {
        return peak;
    }

    @Override
    public String toString() {
        return "ticks " + ticks + " offers " + offers + " polls " + polls + " requeues " + requeues
                + " completions " + completions + " peak " + peak;
    }
}
