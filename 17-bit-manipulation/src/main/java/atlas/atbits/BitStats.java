package atlas.atbits;

/** The counters one walk keeps. */
public final class BitStats {

    private int steps;
    private int bitsRead;
    private int flips;

    void recordStep(int width) {
        steps++;
        bitsRead += width;
    }

    void recordFlip() {
        flips++;
    }

    public int steps() {
        return steps;
    }

    public int bitsRead() {
        return bitsRead;
    }

    public int flips() {
        return flips;
    }

    @Override
    public String toString() {
        return "steps " + steps + " bitsRead " + bitsRead + " flips " + flips;
    }
}
