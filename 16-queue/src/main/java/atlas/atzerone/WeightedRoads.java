package atlas.atzerone;

/** A graph whose roads cost nothing or one, held as one neighbour block with the cost beside each road end. */
public final class WeightedRoads {

    private final int nodes;
    private final int[] start;
    private final int[] links;
    private final int[] costs;
    private final int roads;

    public WeightedRoads(int nodes, int[][] roads) {
        if (nodes < 1) {
            throw new IllegalArgumentException("a graph has at least one node");
        }
        if (roads == null) {
            throw new IllegalArgumentException("roads must not be null");
        }
        this.nodes = nodes;
        this.roads = roads.length;
        int[] degree = new int[nodes];
        for (int[] road : roads) {
            if (road == null || road.length != 3) {
                throw new IllegalArgumentException("a road is two ends and a cost");
            }
            if (road[0] < 0 || road[0] >= nodes || road[1] < 0 || road[1] >= nodes) {
                throw new IllegalArgumentException("road end out of range");
            }
            if (road[0] == road[1]) {
                throw new IllegalArgumentException("a road joins two different nodes");
            }
            if (road[2] != 0 && road[2] != 1) {
                throw new IllegalArgumentException("a road costs nothing or one");
            }
            degree[road[0]]++;
            degree[road[1]]++;
        }
        this.start = new int[nodes + 1];
        for (int node = 0; node < nodes; node++) {
            start[node + 1] = start[node] + degree[node];
        }
        this.links = new int[start[nodes]];
        this.costs = new int[start[nodes]];
        int[] filled = new int[nodes];
        for (int[] road : roads) {
            int at = start[road[0]] + filled[road[0]]++;
            links[at] = road[1];
            costs[at] = road[2];
            at = start[road[1]] + filled[road[1]]++;
            links[at] = road[0];
            costs[at] = road[2];
        }
    }

    public int nodes() {
        return nodes;
    }

    public int roads() {
        return roads;
    }

    public int degree(int node) {
        if (node < 0 || node >= nodes) {
            throw new IllegalArgumentException("node out of range");
        }
        return start[node + 1] - start[node];
    }

    public int neighbour(int node, int index) {
        if (index < 0 || index >= degree(node)) {
            throw new IllegalArgumentException("neighbour out of range");
        }
        return links[start[node] + index];
    }

    public int cost(int node, int index) {
        if (index < 0 || index >= degree(node)) {
            throw new IllegalArgumentException("neighbour out of range");
        }
        return costs[start[node] + index];
    }
}
