package atlas.atmaskdp;

/** What one table build found: the masks filled, the transitions tried and the best answer reached. */
public final class MaskDpStats {

    private final int states;
    private final int transitions;
    private final long best;

    public MaskDpStats(int states, int transitions, long best) {
        this.states = states;
        this.transitions = transitions;
        this.best = best;
    }

    public int states() {
        return states;
    }

    public int transitions() {
        return transitions;
    }

    public long best() {
        return best;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaskDpStats)) {
            return false;
        }
        MaskDpStats that = (MaskDpStats) other;
        return states == that.states && transitions == that.transitions && best == that.best;
    }

    @Override
    public int hashCode() {
        return (states * 31 + transitions) * 31 + Long.hashCode(best);
    }

    @Override
    public String toString() {
        return "states " + states + " transitions " + transitions + " best " + best;
    }
}
