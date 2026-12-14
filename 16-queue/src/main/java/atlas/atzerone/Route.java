package atlas.atzerone;

/** What one zero-one walk found: a cost per node and the order the nodes were settled in. */
public final class Route {

    private final int[] distance;
    private final int[] order;
    private final ZeroOneStats stats;

    Route(int[] distance, int[] order, ZeroOneStats stats) {
        this.distance = distance;
        this.order = order;
        this.stats = stats;
    }

    public int costTo(int node) {
        if (node < 0 || node >= distance.length) {
            throw new IllegalArgumentException("node out of range");
        }
        return distance[node];
    }

    public int[] order() {
        return order.clone();
    }

    public int settledCount() {
        return order.length;
    }

    public ZeroOneStats stats() {
        return stats;
    }
}
