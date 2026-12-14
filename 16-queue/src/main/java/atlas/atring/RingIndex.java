package atlas.atring;

/** The three index moves a ring needs: the next cell, a step of k cells, and the distance between two cells. */
public final class RingIndex {
    private RingIndex() {}

    public static int next(int index, int length) {
        return (index + 1) % length;
    }

    public static int step(int index, int k, int length) {
        return (index + k) % length;
    }

    public static int distance(int from, int to, int length) {
        return (to - from + length) % length;
    }

    public static int wrapCount(int start, int steps, int length) {
        return (start + steps) / length;
    }
}
