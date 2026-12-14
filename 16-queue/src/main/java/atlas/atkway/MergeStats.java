package atlas.atkway;

/** The counters one merge keeps. */
public final class MergeStats {

    private int offers;
    private int polls;
    private int comparisons;
    private int peak;

    void recordOffer(int size) {
        offers++;
        peak = Math.max(peak, size);
    }

    void recordPoll() {
        polls++;
    }

    void recordComparison() {
        comparisons++;
    }

    public int offers() {
        return offers;
    }

    public int polls() {
        return polls;
    }

    public int comparisons() {
        return comparisons;
    }

    public int peak() {
        return peak;
    }

    @Override
    public String toString() {
        return "offers " + offers + " polls " + polls + " comparisons " + comparisons + " peak " + peak;
    }
}
