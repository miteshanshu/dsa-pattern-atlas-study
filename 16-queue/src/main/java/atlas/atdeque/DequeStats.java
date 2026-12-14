package atlas.atdeque;

/** What one deque did: writes at each end, removals at each end, refusals and the peak size. */
public final class DequeStats {
    private final int frontWrites;
    private final int backWrites;
    private final int frontRemovals;
    private final int backRemovals;
    private final int refused;
    private final int peak;

    public DequeStats(int frontWrites, int backWrites, int frontRemovals, int backRemovals, int refused, int peak) {
        this.frontWrites = frontWrites;
        this.backWrites = backWrites;
        this.frontRemovals = frontRemovals;
        this.backRemovals = backRemovals;
        this.refused = refused;
        this.peak = peak;
    }

    public int frontWrites() { return frontWrites; }
    public int backWrites() { return backWrites; }
    public int frontRemovals() { return frontRemovals; }
    public int backRemovals() { return backRemovals; }
    public int refused() { return refused; }
    public int peak() { return peak; }

    @Override
    public String toString() {
        return "frontWrites " + frontWrites + " backWrites " + backWrites + " frontRemovals " + frontRemovals
                + " backRemovals " + backRemovals + " refused " + refused + " peak " + peak;
    }
}
