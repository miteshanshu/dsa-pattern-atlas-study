package atlas.atkset;

/** The counters one pass of writes keeps. */
public final class SetStats {

    private int steps;
    private int changed;
    private int unchanged;

    void record(boolean wasSet) {
        steps++;
        if (wasSet) {
            unchanged++;
        } else {
            changed++;
        }
    }

    public int steps() {
        return steps;
    }

    public int changed() {
        return changed;
    }

    public int unchanged() {
        return unchanged;
    }

    @Override
    public String toString() {
        return "steps " + steps + " changed " + changed + " unchanged " + unchanged;
    }
}
