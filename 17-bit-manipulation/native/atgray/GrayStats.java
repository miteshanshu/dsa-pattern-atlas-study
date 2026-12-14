package atlas.atgray;

/** What one sequence build found: the values built, how many there are and how many neighbours differ by one bit. */
public final class GrayStats {

    private final int steps;
    private final int values;
    private final int oneBitNeighbours;

    public GrayStats(int steps, int values, int oneBitNeighbours) {
        this.steps = steps;
        this.values = values;
        this.oneBitNeighbours = oneBitNeighbours;
    }

    public int steps() {
        return steps;
    }

    public int values() {
        return values;
    }

    public int oneBitNeighbours() {
        return oneBitNeighbours;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GrayStats)) {
            return false;
        }
        GrayStats that = (GrayStats) other;
        return steps == that.steps && values == that.values && oneBitNeighbours == that.oneBitNeighbours;
    }

    @Override
    public int hashCode() {
        return (steps * 31 + values) * 31 + oneBitNeighbours;
    }

    @Override
    public String toString() {
        return "steps " + steps + " values " + values + " neighbours " + oneBitNeighbours;
    }
}
