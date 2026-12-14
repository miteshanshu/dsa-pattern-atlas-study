package atlas.atlevel;

/** The counters one level-order walk keeps. */
public final class LevelStats {

    private int enqueued;
    private int dequeued;
    private int levels;
    private int widest;

    void recordEnqueue() {
        enqueued++;
    }

    void recordDequeue() {
        dequeued++;
    }

    void recordLevel(int width) {
        levels++;
        widest = Math.max(widest, width);
    }

    public int enqueued() {
        return enqueued;
    }

    public int dequeued() {
        return dequeued;
    }

    public int levels() {
        return levels;
    }

    public int widest() {
        return widest;
    }

    @Override
    public String toString() {
        return "enqueued " + enqueued + " dequeued " + dequeued
                + " levels " + levels + " widest " + widest;
    }
}
