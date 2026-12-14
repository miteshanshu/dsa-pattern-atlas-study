package atlas.atiterdfs;

/** What one walk did: values visited, pushes and pops on the stack, and the deepest the stack got. */
public final class DfsStats {
    private final int visits;
    private final int pushes;
    private final int pops;
    private final int depth;
    private final int size;

    public DfsStats(int visits, int pushes, int pops, int depth, int size) {
        this.visits = visits;
        this.pushes = pushes;
        this.pops = pops;
        this.depth = depth;
        this.size = size;
    }

    public int visits() { return visits; }
    public int pushes() { return pushes; }
    public int pops() { return pops; }
    public int depth() { return depth; }
    public int size() { return size; }

    @Override
    public String toString() {
        return "visits " + visits + " pushes " + pushes + " pops " + pops + " depth " + depth + " size " + size;
    }
}
