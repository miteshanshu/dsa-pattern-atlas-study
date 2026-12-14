package atlas.atmulti;

/** The counters one multi-source walk keeps. */
public final class RottingStats {

    private int sources;
    private int enqueued;
    private int dequeued;
    private int layers;
    private int widest;
    private int fresh;

    void recordSource() {
        sources++;
    }

    void recordFresh(int count) {
        fresh = count;
    }

    void recordEnqueue() {
        enqueued++;
    }

    void recordDequeue() {
        dequeued++;
    }

    void recordLayer(int width) {
        layers++;
        widest = Math.max(widest, width);
    }

    public int sources() {
        return sources;
    }

    public int enqueued() {
        return enqueued;
    }

    public int dequeued() {
        return dequeued;
    }

    public int layers() {
        return layers;
    }

    public int widest() {
        return widest;
    }

    public int fresh() {
        return fresh;
    }

    @Override
    public String toString() {
        return "sources " + sources + " enqueued " + enqueued + " dequeued " + dequeued
                + " layers " + layers + " widest " + widest + " fresh " + fresh;
    }
}
