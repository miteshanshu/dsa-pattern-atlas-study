package atlas.atring;

/** What one circular queue did: accepted offers, refusals, polls, peeks and the peak size. */
public final class RingStats {
    private final int accepted;
    private final int refused;
    private final int polls;
    private final int peeks;
    private final int peak;
    private final int wraps;

    public RingStats(int accepted, int refused, int polls, int peeks, int peak, int wraps) {
        this.accepted = accepted;
        this.refused = refused;
        this.polls = polls;
        this.peeks = peeks;
        this.peak = peak;
        this.wraps = wraps;
    }

    public int accepted() { return accepted; }
    public int refused() { return refused; }
    public int polls() { return polls; }
    public int peeks() { return peeks; }
    public int peak() { return peak; }
    public int wraps() { return wraps; }

    @Override
    public String toString() {
        return "accepted " + accepted + " refused " + refused + " polls " + polls + " peeks " + peeks
                + " peak " + peak + " wraps " + wraps;
    }
}
