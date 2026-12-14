package atlas.atpath;

/** The counters one shortest-path walk keeps. */
public final class PathStats {

    private int enqueued;
    private int dequeued;
    private int edges;
    private int layers;
    private int widest;
    private int reached;

    void recordEnqueue() {
        enqueued++;
    }

    void recordDequeue() {
        dequeued++;
    }

    void recordEdge() {
        edges++;
    }

    void recordLayer(int width) {
        layers++;
        widest = Math.max(widest, width);
    }

    void recordReached() {
        reached++;
    }

    public int enqueued() {
        return enqueued;
    }

    public int dequeued() {
        return dequeued;
    }

    public int edges() {
        return edges;
    }

    public int layers() {
        return layers;
    }

    public int widest() {
        return widest;
    }

    public int reached() {
        return reached;
    }

    @Override
    public String toString() {
        return "enqueued " + enqueued + " dequeued " + dequeued + " edges " + edges
                + " layers " + layers + " widest " + widest + " reached " + reached;
    }
}
