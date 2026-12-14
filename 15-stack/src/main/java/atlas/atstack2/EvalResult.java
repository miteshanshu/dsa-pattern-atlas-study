package atlas.atstack2;

/** What an evaluation produced, and what it cost. */
public final class EvalResult {
    private final int value;
    private final int reads;
    private final int pushes;
    private final int pops;

    public EvalResult(int value, int reads, int pushes, int pops) {
        this.value = value;
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
    }

    public int value() {
        return value;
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
