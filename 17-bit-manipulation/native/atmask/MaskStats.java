package atlas.atmask;

/** What one enumeration read: the masks it walked, the steps it spent and the values it touched. */
public final class MaskStats {

    private final int masks;
    private final int steps;
    private final int touched;

    public MaskStats(int masks, int steps, int touched) {
        this.masks = masks;
        this.steps = steps;
        this.touched = touched;
    }

    public int masks() {
        return masks;
    }

    public int steps() {
        return steps;
    }

    public int touched() {
        return touched;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaskStats)) {
            return false;
        }
        MaskStats that = (MaskStats) other;
        return masks == that.masks && steps == that.steps && touched == that.touched;
    }

    @Override
    public int hashCode() {
        return (masks * 31 + steps) * 31 + touched;
    }

    @Override
    public String toString() {
        return "masks " + masks + " steps " + steps + " touched " + touched;
    }
}
