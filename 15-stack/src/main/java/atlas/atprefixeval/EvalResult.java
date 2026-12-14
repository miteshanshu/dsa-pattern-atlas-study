package atlas.atprefixeval;

/** One evaluation pass: the value it produced and the work it did. */
public final class EvalResult {
    private final int value;
    private final int reads;
    private final int pushes;
    private final int pops;
    private final int waiting;

    public EvalResult(int value, int reads, int pushes, int pops, int waiting) {
        this.value = value;
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
        this.waiting = waiting;
    }

    public int value() { return value; }
    public int reads() { return reads; }
    public int pushes() { return pushes; }
    public int pops() { return pops; }
    public int waiting() { return waiting; }

    @Override
    public String toString() {
        return value + " reads " + reads + " pushes " + pushes + " pops " + pops + " waiting " + waiting;
    }
}
