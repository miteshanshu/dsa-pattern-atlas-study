package atlas.atzerone;

/** The counters one zero-one walk keeps. */
public final class ZeroOneStats {

    private int frontPushes;
    private int backPushes;
    private int pops;
    private int stale;
    private int freeEdges;
    private int paidEdges;
    private int settled;

    void recordFrontPush() {
        frontPushes++;
    }

    void recordBackPush() {
        backPushes++;
    }

    void recordPop() {
        pops++;
    }

    void recordStale() {
        stale++;
    }

    void recordEdge(int cost) {
        if (cost == 0) {
            freeEdges++;
        } else {
            paidEdges++;
        }
    }

    void recordSettled() {
        settled++;
    }

    public int frontPushes() {
        return frontPushes;
    }

    public int backPushes() {
        return backPushes;
    }

    public int pops() {
        return pops;
    }

    public int stale() {
        return stale;
    }

    public int freeEdges() {
        return freeEdges;
    }

    public int paidEdges() {
        return paidEdges;
    }

    public int settled() {
        return settled;
    }

    @Override
    public String toString() {
        return "frontPushes " + frontPushes + " backPushes " + backPushes + " pops " + pops
                + " stale " + stale + " freeEdges " + freeEdges + " paidEdges " + paidEdges
                + " settled " + settled;
    }
}
