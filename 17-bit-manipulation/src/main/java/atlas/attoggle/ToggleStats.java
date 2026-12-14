package atlas.attoggle;

/** The counters one pass of toggles keeps. */
public final class ToggleStats {

    private int steps;
    private int setToClear;
    private int clearToSet;

    void record(boolean wasSet) {
        steps++;
        if (wasSet) {
            setToClear++;
        } else {
            clearToSet++;
        }
    }

    public int steps() {
        return steps;
    }

    public int setToClear() {
        return setToClear;
    }

    public int clearToSet() {
        return clearToSet;
    }

    @Override
    public String toString() {
        return "steps " + steps + " setToClear " + setToClear + " clearToSet " + clearToSet;
    }
}
