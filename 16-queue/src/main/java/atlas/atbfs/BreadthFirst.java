package atlas.atbfs;

import java.util.Arrays;

/** A breadth-first walk of a graph: the queue holds the frontier, so the distance grows one layer at a time. */
public final class BreadthFirst {

    private BreadthFirst() {
    }

    public static Walk from(Graph graph, int source) {
        return from(graph, source, new WalkStats());
    }

    public static Walk from(Graph graph, int source, WalkStats stats) {
        if (graph == null) {
            throw new IllegalArgumentException("graph must not be null");
        }
        if (source < 0 || source >= graph.nodes()) {
            throw new IllegalArgumentException("source out of range");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        int[] distance = new int[graph.nodes()];
        Arrays.fill(distance, -1);
        int[] order = new int[graph.nodes()];
        int reached = 0;
        int layer = -1;
        WalkQueue frontier = new WalkQueue(graph.nodes());
        distance[source] = 0;
        frontier.offer(source);
        stats.recordEnqueue();
        while (!frontier.isEmpty()) {
            int node = frontier.poll();
            stats.recordDequeue();
            if (distance[node] != layer) {
                layer = distance[node];
                stats.recordLayer();
            }
            order[reached++] = node;
            for (int next : graph.neighbours(node)) {
                stats.recordEdge();
                if (distance[next] != -1) {
                    continue;
                }
                distance[next] = distance[node] + 1;
                frontier.offer(next);
                stats.recordEnqueue();
            }
        }
        return new Walk(distance, Arrays.copyOf(order, reached), stats);
    }
}
