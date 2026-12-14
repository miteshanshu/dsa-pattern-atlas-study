package atlas.atpath;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** What one walk found: a distance per node, the node that found it, and the order it came out in. */
public final class Walk {

    private final int[] distance;
    private final int[] previous;
    private final int[] order;

    Walk(int[] distance, int[] previous, int[] order) {
        this.distance = distance;
        this.previous = previous;
        this.order = order;
    }

    public int distanceTo(int node) {
        if (node < 0 || node >= distance.length) {
            throw new IllegalArgumentException("node out of range");
        }
        return distance[node];
    }

    public boolean reached(int node) {
        return distanceTo(node) >= 0;
    }

    public int[] order() {
        return order.clone();
    }

    public int reachedCount() {
        return order.length;
    }

    /** The fewest roads from the source to a node, as the nodes themselves, or null when none leads there. */
    public List<Integer> pathTo(int node) {
        if (!reached(node)) {
            return null;
        }
        List<Integer> path = new ArrayList<>();
        int step = node;
        while (step >= 0) {
            path.add(step);
            step = previous[step];
        }
        Collections.reverse(path);
        return path;
    }
}
