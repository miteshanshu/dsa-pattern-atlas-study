package atlas.athistogram;

/** What a histogram pass found: the largest area, the reads and the stack work. */
public final class RectResult {
    private final long largest;
    private final int reads;
    private final int pushes;
    private final int pops;

    public RectResult(long largest, int reads, int pushes, int pops) {
        this.largest = largest;
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
    }

    public long largest() {
        return largest;
    }

    public int reads() {
        return reads;
    }

    public int pushes() {
        return pushes;
    }

    public int pops() {
        return pops;
    }

    public int waiting() {
        return pushes - pops;
    }
}
