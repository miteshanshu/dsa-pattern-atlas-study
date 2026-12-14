package atlas.atmiss;

/** What one search read: the values walked, the fold it kept and the value it found absent. */
public final class MissStats {

    private final int steps;
    private final int fold;
    private final int missing;

    public MissStats(int steps, int fold, int missing) {
        this.steps = steps;
        this.fold = fold;
        this.missing = missing;
    }

    public int steps() {
        return steps;
    }

    public int fold() {
        return fold;
    }

    public int missing() {
        return missing;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MissStats)) {
            return false;
        }
        MissStats that = (MissStats) other;
        return steps == that.steps && fold == that.fold && missing == that.missing;
    }

    @Override
    public int hashCode() {
        return (steps * 31 + fold) * 31 + missing;
    }

    @Override
    public String toString() {
        return "steps " + steps + " fold " + fold + " missing " + missing;
    }
}
