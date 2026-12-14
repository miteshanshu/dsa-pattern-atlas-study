package atlas.atbfs;

import java.util.Arrays;

/** What one walk found: the distance to every node and the order the nodes came out. */
public final class Walk {

    private final int[] distance;
    private final int[] order;
    private final WalkStats stats;

    Walk(int[] distance, int[] order, WalkStats stats) {
        this.distance = distance;
        this.order = order;
        this.stats = stats;
    }

    public int[] distance() {
        return distance.clone();
    }

    public int distanceTo(int node) {
        if (node < 0 || node >= distance.length) {
            throw new IllegalArgumentException("node out of range");
        }
        return distance[node];
    }

    public boolean canReach(int node) {
        return distanceTo(node) != -1;
    }

    public int[] order() {
        return order.clone();
    }

    public int reached() {
        return order.length;
    }

    public WalkStats stats() {
        return stats;
    }

    @Override
    public String toString() {
        return Arrays.toString(distance);
    }
}
