package atlas.atbfs;

import java.util.Arrays;

/** An undirected graph held as one adjacency array, built once from its list of roads. */
public final class Graph {

    private final int nodes;
    private final int[] start;
    private final int[] adjacency;

    private Graph(int nodes, int[] start, int[] adjacency) {
        this.nodes = nodes;
        this.start = start;
        this.adjacency = adjacency;
    }

    public static Graph of(int nodes, int[][] roads) {
        if (nodes < 1) {
            throw new IllegalArgumentException("nodes must be at least one");
        }
        if (roads == null) {
            throw new IllegalArgumentException("roads must not be null");
        }
        int[] degree = new int[nodes];
        for (int[] road : roads) {
            check(road, nodes);
            degree[road[0]]++;
            degree[road[1]]++;
        }
        int[] start = new int[nodes + 1];
        for (int node = 0; node < nodes; node++) {
            start[node + 1] = start[node] + degree[node];
        }
        int[] fill = Arrays.copyOf(start, nodes);
        int[] adjacency = new int[start[nodes]];
        for (int[] road : roads) {
            adjacency[fill[road[0]]++] = road[1];
            adjacency[fill[road[1]]++] = road[0];
        }
        return new Graph(nodes, start, adjacency);
    }

    private static void check(int[] road, int nodes) {
        if (road == null || road.length != 2) {
            throw new IllegalArgumentException("a road is a pair of nodes");
        }
        if (road[0] < 0 || road[0] >= nodes || road[1] < 0 || road[1] >= nodes) {
            throw new IllegalArgumentException("a road endpoint is out of range");
        }
        if (road[0] == road[1]) {
            throw new IllegalArgumentException("a road needs two different nodes");
        }
    }

    public int nodes() {
        return nodes;
    }

    public int roads() {
        return adjacency.length / 2;
    }

    public int degree(int node) {
        range(node);
        return start[node + 1] - start[node];
    }

    /** The neighbours of a node, in the order the roads were given. */
    public int[] neighbours(int node) {
        range(node);
        return Arrays.copyOfRange(adjacency, start[node], start[node + 1]);
    }

    private void range(int node) {
        if (node < 0 || node >= nodes) {
            throw new IllegalArgumentException("node out of range");
        }
    }
}
