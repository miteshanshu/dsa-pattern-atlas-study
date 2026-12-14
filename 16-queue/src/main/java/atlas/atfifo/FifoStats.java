package atlas.atfifo;

/** What one run of the operations did: accepted offers, refusals, polls, peeks and the peak size. */
public final class FifoStats {
    private final int accepted;
    private final int refused;
    private final int polls;
    private final int peeks;
    private final int peak;

    public FifoStats(int accepted, int refused, int polls, int peeks, int peak) {
        this.accepted = accepted;
        this.refused = refused;
        this.polls = polls;
        this.peeks = peeks;
        this.peak = peak;
    }

    public int accepted() { return accepted; }
    public int refused() { return refused; }
    public int polls() { return polls; }
    public int peeks() { return peeks; }
    public int peak() { return peak; }

    @Override
    public String toString() {
        return "accepted " + accepted + " refused " + refused + " polls " + polls + " peeks " + peeks + " peak " + peak;
    }
}
