package atlas.atgas;

/** The counters one tour keeps. */
public final class TourStats {

    private int starts;
    private int steps;
    private int resets;
    private int offers;
    private int polls;
    private int peak;

    void recordStart() {
        starts++;
    }

    void recordStep() {
        steps++;
    }

    void recordReset() {
        resets++;
    }

    void recordOffer(int size) {
        offers++;
        peak = Math.max(peak, size);
    }

    void recordPoll() {
        polls++;
    }

    public int starts() {
        return starts;
    }

    public int steps() {
        return steps;
    }

    public int resets() {
        return resets;
    }

    public int offers() {
        return offers;
    }

    public int polls() {
        return polls;
    }

    public int peak() {
        return peak;
    }

    @Override
    public String toString() {
        return "starts " + starts + " steps " + steps + " resets " + resets
                + " offers " + offers + " polls " + polls + " peak " + peak;
    }
}
