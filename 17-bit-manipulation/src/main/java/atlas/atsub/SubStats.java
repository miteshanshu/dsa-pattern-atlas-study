package atlas.atsub;

/** What one submask walk read: how many submasks, how many steps and how many bits the mask holds. */
public final class SubStats {

    private final int submasks;
    private final int steps;
    private final int bits;

    public SubStats(int submasks, int steps, int bits) {
        this.submasks = submasks;
        this.steps = steps;
        this.bits = bits;
    }

    public int submasks() {
        return submasks;
    }

    public int steps() {
        return steps;
    }

    public int bits() {
        return bits;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubStats)) {
            return false;
        }
        SubStats that = (SubStats) other;
        return submasks == that.submasks && steps == that.steps && bits == that.bits;
    }

    @Override
    public int hashCode() {
        return (submasks * 31 + steps) * 31 + bits;
    }

    @Override
    public String toString() {
        return "submasks " + submasks + " steps " + steps + " bits " + bits;
    }
}
