package atlas.atrecstack;

/** What one recursive reversal did: values in and out, placements at the bottom, and how deep the recursion went. */
public final class ReverseStats {
    private final int pushes;
    private final int pops;
    private final int placements;
    private final int depth;
    private final int size;

    public ReverseStats(int pushes, int pops, int placements, int depth, int size) {
        this.pushes = pushes;
        this.pops = pops;
        this.placements = placements;
        this.depth = depth;
        this.size = size;
    }

    public int pushes() { return pushes; }
    public int pops() { return pops; }
    public int placements() { return placements; }
    public int depth() { return depth; }
    public int size() { return size; }

    @Override
    public String toString() {
        return "pushes " + pushes + " pops " + pops + " placements " + placements + " depth " + depth + " size " + size;
    }
}
