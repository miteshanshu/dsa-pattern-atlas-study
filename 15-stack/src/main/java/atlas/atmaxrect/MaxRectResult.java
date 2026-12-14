package atlas.atmaxrect;

/** What a maximal rectangle pass found: the largest area, the reads, the stack work and the rows scanned. */
public final class MaxRectResult {
    private final long largest;
    private final int reads;
    private final int pushes;
    private final int pops;
    private final int rows;

    public MaxRectResult(long largest, int reads, int pushes, int pops, int rows) {
        this.largest = largest;
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
        this.rows = rows;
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

    public int rows() {
        return rows;
    }

    public int waiting() {
        return pushes - pops;
    }
}
