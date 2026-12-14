package atlas.atpair;

/** What one split read: the values walked, the bit it partitioned on and the two values it found. */
public final class PairStats {

    private final int steps;
    private final int partitionBit;
    private final int low;
    private final int high;

    public PairStats(int steps, int partitionBit, int low, int high) {
        this.steps = steps;
        this.partitionBit = partitionBit;
        this.low = low;
        this.high = high;
    }

    public int steps() {
        return steps;
    }

    public int partitionBit() {
        return partitionBit;
    }

    public int low() {
        return low;
    }

    public int high() {
        return high;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PairStats)) {
            return false;
        }
        PairStats that = (PairStats) other;
        return steps == that.steps && partitionBit == that.partitionBit
                && low == that.low && high == that.high;
    }

    @Override
    public int hashCode() {
        return ((steps * 31 + partitionBit) * 31 + low) * 31 + high;
    }

    @Override
    public String toString() {
        return "steps " + steps + " bit " + partitionBit + " pair " + low + " and " + high;
    }
}
