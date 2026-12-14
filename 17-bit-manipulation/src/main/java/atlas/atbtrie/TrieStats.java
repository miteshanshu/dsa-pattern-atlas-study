package atlas.atbtrie;

/** What one trie build and its walks found: the nodes in the trie, the steps walked and the pairs counted. */
public final class TrieStats {

    private final int nodes;
    private final int steps;
    private final long counted;

    public TrieStats(int nodes, int steps, long counted) {
        this.nodes = nodes;
        this.steps = steps;
        this.counted = counted;
    }

    public int nodes() {
        return nodes;
    }

    public int steps() {
        return steps;
    }

    public long counted() {
        return counted;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrieStats)) {
            return false;
        }
        TrieStats that = (TrieStats) other;
        return nodes == that.nodes && steps == that.steps && counted == that.counted;
    }

    @Override
    public int hashCode() {
        return (nodes * 31 + steps) * 31 + Long.hashCode(counted);
    }

    @Override
    public String toString() {
        return "nodes " + nodes + " steps " + steps + " counted " + counted;
    }
}
