package atlas.atkdigits;

/** What a removal pass found: the smallest kept number, the removals, the reads and the stack work. */
public final class KResult {
    private final String text;
    private final int removals;
    private final int reads;
    private final int pushes;
    private final int pops;

    public KResult(String text, int removals, int reads, int pushes, int pops) {
        this.text = text;
        this.removals = removals;
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
    }

    public String text() {
        return text;
    }

    public int removals() {
        return removals;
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
