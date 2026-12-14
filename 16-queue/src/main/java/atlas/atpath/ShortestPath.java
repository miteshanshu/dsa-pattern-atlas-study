package atlas.atpath;

import java.util.Arrays;

/** A breadth-first walk from one node, which answers the fewest roads to every node it can reach. */
public final class ShortestPath {

    private ShortestPath() {
    }

    public static Walk from(Roads roads, int source, PathStats stats) {
        if (roads == null) {
            throw new IllegalArgumentException("roads must not be null");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        if (source < 0 || source >= roads.nodes()) {
            throw new IllegalArgumentException("source out of range");
        }
        int[] distance = new int[roads.nodes()];
        Arrays.fill(distance, -1);
        int[] previous = new int[roads.nodes()];
        Arrays.fill(previous, -1);
        int[] order = new int[roads.nodes()];
        int reached = 0;
        PathQueue frontier = new PathQueue();
        distance[source] = 0;
        frontier.offer(source);
        stats.recordEnqueue();
        stats.recordReached();
        while (!frontier.isEmpty()) {
            int width = frontier.size();
            for (int i = 0; i < width; i++) {
                int node = frontier.poll();
                stats.recordDequeue();
                order[reached++] = node;
                int degree = roads.degree(node);
                for (int k = 0; k < degree; k++) {
                    int next = roads.neighbour(node, k);
                    stats.recordEdge();
                    if (distance[next] != -1) {
                        continue;
                    }
                    distance[next] = distance[node] + 1;
                    previous[next] = node;
                    frontier.offer(next);
                    stats.recordEnqueue();
                    stats.recordReached();
                }
            }
            stats.recordLayer(width);
        }
        return new Walk(distance, previous, Arrays.copyOf(order, reached));
    }
}
