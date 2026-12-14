package atlas.atclear;

/** The counters one pass of clears keeps. */
public final class ClearStats {

    private int steps;
    private int changed;
    private int unchanged;

    void record(boolean wasSet) {
        steps++;
        if (wasSet) {
            changed++;
        } else {
            unchanged++;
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
