package atlas.atdpc;

/** What one table build found: the cells filled, the set bits of the last value and the running total. */
public final class BitDpStats {

    private final int steps;
    private final int bits;
    private final int total;

    public BitDpStats(int steps, int bits, int total) {
        this.steps = steps;
        this.bits = bits;
        this.total = total;
    }

    public int steps() {
        return steps;
    }

    public int bits() {
        return bits;
    }

    public int total() {
        return total;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BitDpStats)) {
            return false;
        }
        BitDpStats that = (BitDpStats) other;
        return steps == that.steps && bits == that.bits && total == that.total;
    }

    @Override
    public int hashCode() {
        return (steps * 31 + bits) * 31 + total;
    }

    @Override
    public String toString() {
        return "steps " + steps + " bits " + bits + " total " + total;
    }
}
