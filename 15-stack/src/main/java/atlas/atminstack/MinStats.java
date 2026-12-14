package atlas.atminstack;

/** What one stack did: how many values went in, came out and how often the minimum was asked for. */
public final class MinStats {
    private final int pushes;
    private final int pops;
    private final int minReads;
    private final int size;

    public MinStats(int pushes, int pops, int minReads, int size) {
        this.pushes = pushes;
        this.pops = pops;
        this.minReads = minReads;
        this.size = size;
    }

    public int pushes() { return pushes; }
    public int pops() { return pops; }
    public int minReads() { return minReads; }
    public int size() { return size; }

    @Override
    public String toString() {
        return "pushes " + pushes + " pops " + pops + " min reads " + minReads + " size " + size;
    }
}
