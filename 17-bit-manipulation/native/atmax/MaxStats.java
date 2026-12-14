package atlas.atmax;

/** What one search spent and what it found: the steps, the bits it walked and the best XOR. */
public final class MaxStats {

    private final int steps;
    private final int bits;
    private final int best;

    public MaxStats(int steps, int bits, int best) {
        this.steps = steps;
        this.bits = bits;
        this.best = best;
    }

    public int steps() {
        return steps;
    }

    public int bits() {
        return bits;
    }

    public int best() {
        return best;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaxStats)) {
            return false;
        }
        MaxStats that = (MaxStats) other;
        return steps == that.steps && bits == that.bits && best == that.best;
    }

    @Override
    public int hashCode() {
        return (steps * 31 + bits) * 31 + best;
    }

    @Override
    public String toString() {
        return "steps " + steps + " bits " + bits + " best " + best;
    }
}
