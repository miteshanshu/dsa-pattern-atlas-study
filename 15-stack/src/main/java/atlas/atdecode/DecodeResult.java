package atlas.atdecode;

/** What a decode pass produced, and what it cost to read the encoding. */
public final class DecodeResult {
    private final String text;
    private final int reads;
    private final int pushes;
    private final int pops;

    public DecodeResult(String text, int reads, int pushes, int pops) {
        this.text = text;
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
    }

    public String text() {
        return text;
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
