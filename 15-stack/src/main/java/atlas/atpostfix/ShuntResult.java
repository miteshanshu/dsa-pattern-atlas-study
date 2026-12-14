package atlas.atpostfix;

/** What a conversion produced, and what it cost to read the infix form. */
public final class ShuntResult {
    private final String postfix;
    private final int reads;
    private final int pushes;
    private final int pops;

    public ShuntResult(String postfix, int reads, int pushes, int pops) {
        this.postfix = postfix;
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
    }

    public String postfix() {
        return postfix;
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
