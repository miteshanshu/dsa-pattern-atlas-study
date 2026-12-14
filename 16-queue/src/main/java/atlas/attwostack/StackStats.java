package atlas.attwostack;

/** What one stack did: pushes, pops, peeks and the peak size. */
public final class StackStats {
    private final int pushes;
    private final int pops;
    private final int peeks;
    private final int peak;

    public StackStats(int pushes, int pops, int peeks, int peak) {
        this.pushes = pushes;
        this.pops = pops;
        this.peeks = peeks;
        this.peak = peak;
    }

    public int pushes() { return pushes; }
    public int pops() { return pops; }
    public int peeks() { return peeks; }
    public int peak() { return peak; }

    @Override
    public String toString() {
        return "pushes " + pushes + " pops " + pops + " peeks " + peeks + " peak " + peak;
    }
}
