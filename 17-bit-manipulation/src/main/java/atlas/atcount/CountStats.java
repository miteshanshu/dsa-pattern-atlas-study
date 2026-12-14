package atlas.atcount;

/** The counters one count of ones keeps. */
public final class CountStats {

    private int steps;
    private int ones;

    void record(boolean set) {
        steps++;
        if (set) {
            ones++;
        }
    }

    void recordStep() {
        steps++;
    }

    void recordOnes(int count) {
        ones = count;
    }

    public int steps() {
        return steps;
    }

    public int ones() {
        return ones;
    }

    @Override
    public String toString() {
        return "steps " + steps + " ones " + ones;
    }
}
