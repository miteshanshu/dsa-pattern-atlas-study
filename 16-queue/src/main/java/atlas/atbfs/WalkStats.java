package atlas.atbfs;

/** The counters one walk keeps, so a lesson can show what the search actually did. */
public final class WalkStats {

    private int enqueued;
    private int dequeued;
    private int edgesScanned;
    private int layers;

    void recordEnqueue() {
        enqueued++;
    }

    void recordDequeue() {
        dequeued++;
    }

    void recordEdge() {
        edgesScanned++;
    }

    void recordLayer() {
        layers++;
    }

    public int enqueued() {
        return enqueued;
    }

    public int dequeued() {
        return dequeued;
    }

    public int edgesScanned() {
        return edgesScanned;
    }

    public int layers() {
        return layers;
    }

    @Override
    public String toString() {
        return "enqueued " + enqueued + " dequeued " + dequeued
                + " edges " + edgesScanned + " layers " + layers;
    }
}
