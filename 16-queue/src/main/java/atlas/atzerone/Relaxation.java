package atlas.atzerone;

import java.util.Arrays;

/** The same costs found with no deque at all: relax every road until a whole sweep changes nothing. */
public final class Relaxation {

    private static final int UNKNOWN = Integer.MAX_VALUE;

    private Relaxation() {
    }

    public static int[] costs(WeightedRoads roads, int source) {
        if (roads == null) {
            throw new IllegalArgumentException("roads must not be null");
        }
        if (source < 0 || source >= roads.nodes()) {
            throw new IllegalArgumentException("source out of range");
        }
        int[] distance = new int[roads.nodes()];
        Arrays.fill(distance, UNKNOWN);
        distance[source] = 0;
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int node = 0; node < roads.nodes(); node++) {
                if (distance[node] == UNKNOWN) {
                    continue;
                }
                int degree = roads.degree(node);
                for (int k = 0; k < degree; k++) {
                    int next = roads.neighbour(node, k);
                    int candidate = distance[node] + roads.cost(node, k);
                    if (candidate < distance[next]) {
                        distance[next] = candidate;
                        changed = true;
                    }
                }
            }
        }
        return distance;
    }
}
