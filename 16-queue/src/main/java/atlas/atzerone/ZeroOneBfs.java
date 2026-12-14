package atlas.atzerone;

import java.util.Arrays;

/** A walk that keeps its frontier in a deque: a free road goes to the front and a paid one to the back. */
public final class ZeroOneBfs {

    private static final int UNKNOWN = Integer.MAX_VALUE;

    private ZeroOneBfs() {
    }

    public static Route from(WeightedRoads roads, int source, ZeroOneStats stats) {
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
        Arrays.fill(distance, UNKNOWN);
        boolean[] settled = new boolean[roads.nodes()];
        int[] order = new int[roads.nodes()];
        int done = 0;
        ZeroOneDeque frontier = new ZeroOneDeque();
        distance[source] = 0;
        frontier.pushFront(source);
        stats.recordFrontPush();
        while (!frontier.isEmpty()) {
            int node = frontier.popFront();
            stats.recordPop();
            if (settled[node]) {
                stats.recordStale();
                continue;
            }
            settled[node] = true;
            stats.recordSettled();
            order[done++] = node;
            int degree = roads.degree(node);
            for (int k = 0; k < degree; k++) {
                int next = roads.neighbour(node, k);
                int cost = roads.cost(node, k);
                stats.recordEdge(cost);
                if (settled[next]) {
                    continue;
                }
                int candidate = distance[node] + cost;
                if (candidate >= distance[next]) {
                    continue;
                }
                distance[next] = candidate;
                if (cost == 0) {
                    frontier.pushFront(next);
                    stats.recordFrontPush();
                } else {
                    frontier.pushBack(next);
                    stats.recordBackPush();
                }
            }
        }
        return new Route(distance, Arrays.copyOf(order, done), stats);
    }
}
