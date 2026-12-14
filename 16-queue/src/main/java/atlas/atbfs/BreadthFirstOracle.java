package atlas.atbfs;

import java.util.Arrays;

/** The same distances found without a queue: relax every road until nothing changes. */
public final class BreadthFirstOracle {

    private BreadthFirstOracle() {
    }

    public static int[] distances(Graph graph, int source) {
        if (graph == null) {
            throw new IllegalArgumentException("graph must not be null");
        }
        if (source < 0 || source >= graph.nodes()) {
            throw new IllegalArgumentException("source out of range");
        }
        int[] distance = new int[graph.nodes()];
        Arrays.fill(distance, -1);
        distance[source] = 0;
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int node = 0; node < graph.nodes(); node++) {
                if (distance[node] == -1) {
                    continue;
                }
                for (int next : graph.neighbours(node)) {
                    if (distance[next] == -1 || distance[next] > distance[node] + 1) {
                        distance[next] = distance[node] + 1;
                        changed = true;
                    }
                }
            }
        }
        return distance;
    }
}
