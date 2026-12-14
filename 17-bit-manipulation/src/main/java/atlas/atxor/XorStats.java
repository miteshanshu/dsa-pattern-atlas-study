package atlas.atxor;

/** What one pass read: the values walked, the pairs that cancelled and the value left standing. */
public final class XorStats {

    private final int steps;
    private final int cancelled;
    private final int survivor;

    public XorStats(int steps, int cancelled, int survivor) {
        this.steps = steps;
        this.cancelled = cancelled;
        this.survivor = survivor;
    }

    public int steps() {
        return steps;
    }

    public int cancelled() {
        return cancelled;
    }

    public int survivor() {
        return survivor;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XorStats)) {
            return false;
        }
        XorStats that = (XorStats) other;
        return steps == that.steps && cancelled == that.cancelled && survivor == that.survivor;
    }

    @Override
    public int hashCode() {
        return (steps * 31 + cancelled) * 31 + survivor;
    }

    @Override
    public String toString() {
        return "steps " + steps + " cancelled " + cancelled + " survivor " + survivor;
    }
}
