package atlas.atheap;

/** What one heap did: offers, polls, sifts, comparisons, growths and the peak size. */
public final class HeapStats {
    private final int offers;
    private final int polls;
    private final int siftsUp;
    private final int siftsDown;
    private final int comparisons;
    private final int growths;
    private final int peak;

    public HeapStats(int offers, int polls, int siftsUp, int siftsDown, int comparisons, int growths, int peak) {
        this.offers = offers;
        this.polls = polls;
        this.siftsUp = siftsUp;
        this.siftsDown = siftsDown;
        this.comparisons = comparisons;
        this.growths = growths;
        this.peak = peak;
    }

    public int offers() { return offers; }
    public int polls() { return polls; }
    public int siftsUp() { return siftsUp; }
    public int siftsDown() { return siftsDown; }
    public int comparisons() { return comparisons; }
    public int growths() { return growths; }
    public int peak() { return peak; }

    @Override
    public String toString() {
        return "offers " + offers + " polls " + polls + " siftsUp " + siftsUp + " siftsDown " + siftsDown
                + " comparisons " + comparisons + " growths " + growths + " peak " + peak;
    }
}
