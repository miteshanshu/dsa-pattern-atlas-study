package atlas.atstackq;

/** What one stack-over-queues did: values in, values out, and how many rotations it paid for. */
public final class QueueStats {
    private final int pushes;
    private final int pops;
    private final int rotations;
    private final int size;

    public QueueStats(int pushes, int pops, int rotations, int size) {
        this.pushes = pushes;
        this.pops = pops;
        this.rotations = rotations;
        this.size = size;
    }

    public int pushes() { return pushes; }
    public int pops() { return pops; }
    public int rotations() { return rotations; }
    public int size() { return size; }

    @Override
    public String toString() {
        return "pushes " + pushes + " pops " + pops + " rotations " + rotations + " size " + size;
    }
}
