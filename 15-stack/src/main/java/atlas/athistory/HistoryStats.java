package atlas.athistory;

/** What one history did: entries added, steps back and steps forward, and how many entries can still be reached. */
public final class HistoryStats {
    private final int visits;
    private final int backs;
    private final int forwards;
    private final int size;

    public HistoryStats(int visits, int backs, int forwards, int size) {
        this.visits = visits;
        this.backs = backs;
        this.forwards = forwards;
        this.size = size;
    }

    public int visits() { return visits; }
    public int backs() { return backs; }
    public int forwards() { return forwards; }
    public int size() { return size; }

    @Override
    public String toString() {
        return "visits " + visits + " backs " + backs + " forwards " + forwards + " size " + size;
    }
}
