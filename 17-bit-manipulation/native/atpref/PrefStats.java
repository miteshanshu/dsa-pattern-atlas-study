package atlas.atpref;

/** What one range read found: the steps, the shared high bits and the AND they give. */
public final class PrefStats {

    private final int steps;
    private final int shared;
    private final int result;

    public PrefStats(int steps, int shared, int result) {
        this.steps = steps;
        this.shared = shared;
        this.result = result;
    }

    public int steps() {
        return steps;
    }

    public int shared() {
        return shared;
    }

    public int result() {
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrefStats)) {
            return false;
        }
        PrefStats that = (PrefStats) other;
        return steps == that.steps && shared == that.shared && result == that.result;
    }

    @Override
    public int hashCode() {
        return (steps * 31 + shared) * 31 + result;
    }

    @Override
    public String toString() {
        return "steps " + steps + " shared " + shared + " result " + result;
    }
}
