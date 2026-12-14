package atlas.atpath;

import java.util.Arrays;

/** The same distances found without a queue: relax every node against its neighbours until nothing changes. */
public final class PathOracle {

    private PathOracle() {
    }

    public static int[] distances(Roads roads, int source) {
        if (roads == null) {
            throw new IllegalArgumentException("roads must not be null");
        }
        if (source < 0 || source >= roads.nodes()) {
            throw new IllegalArgumentException("source out of range");
        }
        int[] distance = new int[roads.nodes()];
        Arrays.fill(distance, -1);
        distance[source] = 0;
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int node = 0; node < roads.nodes(); node++) {
                int degree = roads.degree(node);
                for (int k = 0; k < degree; k++) {
                    int next = roads.neighbour(node, k);
                    if (distance[node] >= 0 && (distance[next] < 0 || distance[node] + 1 < distance[next])) {
                        distance[next] = distance[node] + 1;
                        changed = true;
                    }
                }
            }
        }
        return distance;
    }
}
