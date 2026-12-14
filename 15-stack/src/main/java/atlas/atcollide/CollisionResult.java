package atlas.atcollide;

import java.util.Arrays;

/** What a collision pass kept, and what it cost to find out. */
public final class CollisionResult {
    private final int[] kept;
    private final int reads;
    private final int pushes;
    private final int pops;
    private final int destroyed;

    public CollisionResult(int[] kept, int reads, int pushes, int pops, int destroyed) {
        this.kept = kept.clone();
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
        this.destroyed = destroyed;
    }

    public int[] kept() {
        return kept.clone();
    }

    public int reads() {
        return reads;
    }

    public int pushes() {
        return pushes;
    }

    public int pops() {
        return pops;
    }

    public int destroyed() {
        return destroyed;
    }

    public int waiting() {
        return pushes - pops;
    }

    public String text() {
        return Arrays.toString(kept);
    }
}
