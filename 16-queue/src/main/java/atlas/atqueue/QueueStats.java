package atlas.atqueue;

/** What one queue did: offers, polls, moves between ends, and the size it grew to. */
public final class QueueStats {
    private final int offers;
    private final int polls;
    private final int moves;
    private final int peak;

    public QueueStats(int offers, int polls, int moves, int peak) {
        this.offers = offers;
        this.polls = polls;
        this.moves = moves;
        this.peak = peak;
    }

    public int offers() { return offers; }
    public int polls() { return polls; }
    public int moves() { return moves; }
    public int peak() { return peak; }

    @Override
    public String toString() {
        return "offers " + offers + " polls " + polls + " moves " + moves + " peak " + peak;
    }
}
