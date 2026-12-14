package atlas.atprefix;

/** What a conversion produced, and what it cost to read the infix form. */
public final class PrefixResult {
    private final String prefix;
    private final int reads;
    private final int pushes;
    private final int pops;

    public PrefixResult(String prefix, int reads, int pushes, int pops) {
        this.prefix = prefix;
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
    }

    public String prefix() {
        return prefix;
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
