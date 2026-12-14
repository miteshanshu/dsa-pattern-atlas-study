package atlas.atstate;

/** What one state space holds: how many masks, how many bits and the highest mask. */
public final class StateStats {

    private final int states;
    private final int bits;
    private final int highest;

    public StateStats(int states, int bits, int highest) {
        this.states = states;
        this.bits = bits;
        this.highest = highest;
    }

    public int states() {
        return states;
    }

    public int bits() {
        return bits;
    }

    public int highest() {
        return highest;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateStats)) {
            return false;
        }
        StateStats that = (StateStats) other;
        return states == that.states && bits == that.bits && highest == that.highest;
    }

    @Override
    public int hashCode() {
        return (states * 31 + bits) * 31 + highest;
    }

    @Override
    public String toString() {
        return "states " + states + " bits " + bits + " highest " + highest;
    }
}
