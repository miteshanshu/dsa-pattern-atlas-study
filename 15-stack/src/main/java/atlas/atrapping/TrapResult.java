package atlas.atrapping;

/** What a trapping pass found: the water, the reads and the stack work. */
public final class TrapResult {
    private final long water;
    private final int reads;
    private final int pushes;
    private final int pops;

    public TrapResult(long water, int reads, int pushes, int pops) {
        this.water = water;
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
    }

    public long water() {
        return water;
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
