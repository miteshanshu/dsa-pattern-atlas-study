package atlas.atpow;

/** What one power-of-two check spent and what it found. */
public final class PowStats {

    private final int steps;
    private final int ones;
    private final boolean power;

    public PowStats(int steps, int ones, boolean power) {
        this.steps = steps;
        this.ones = ones;
        this.power = power;
    }

    public int steps() {
        return steps;
    }

    public int ones() {
        return ones;
    }

    public boolean power() {
        return power;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PowStats)) {
            return false;
        }
        PowStats that = (PowStats) other;
        return steps == that.steps && ones == that.ones && power == that.power;
    }

    @Override
    public int hashCode() {
        return (steps * 31 + ones) * 31 + (power ? 1 : 0);
    }

    @Override
    public String toString() {
        return "steps " + steps + " ones " + ones + " power " + power;
    }
}
