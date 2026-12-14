package atlas.atshift;

/** The counters one walk of shifts keeps. */
public final class ShiftStats {

    private int lefts;
    private int rights;
    private int bitsLost;
    private int steps;

    void recordLeft(int lost) {
        lefts++;
        bitsLost += lost;
        steps++;
    }

    void recordRight(int lost) {
        rights++;
        bitsLost += lost;
        steps++;
    }

    public int lefts() {
        return lefts;
    }

    public int rights() {
        return rights;
    }

    public int bitsLost() {
        return bitsLost;
    }

    public int steps() {
        return steps;
    }

    @Override
    public String toString() {
        return "steps " + steps + " lefts " + lefts + " rights " + rights + " bitsLost " + bitsLost;
    }
}
