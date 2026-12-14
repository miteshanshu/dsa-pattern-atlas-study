package atlas.atpath;

/** An unweighted graph held as one neighbour array, built from a list of roads that join two nodes. */
public final class Roads {

    private final int nodes;
    private final int[] start;
    private final int[] links;
    private final int roads;

    public Roads(int nodes, int[][] edges) {
        if (nodes < 1) {
            throw new IllegalArgumentException("a graph has at least one node");
        }
        if (edges == null) {
            throw new IllegalArgumentException("edges must not be null");
        }
        this.nodes = nodes;
        this.roads = edges.length;
        int[] degree = new int[nodes];
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("a road joins two nodes");
            }
            if (edge[0] < 0 || edge[0] >= nodes || edge[1] < 0 || edge[1] >= nodes) {
                throw new IllegalArgumentException("road end out of range");
            }
            if (edge[0] == edge[1]) {
                throw new IllegalArgumentException("a road joins two different nodes");
            }
            degree[edge[0]]++;
            degree[edge[1]]++;
        }
        this.start = new int[nodes + 1];
        for (int node = 0; node < nodes; node++) {
            start[node + 1] = start[node] + degree[node];
        }
        this.links = new int[start[nodes]];
        int[] filled = new int[nodes];
        for (int[] edge : edges) {
            links[start[edge[0]] + filled[edge[0]]++] = edge[1];
            links[start[edge[1]] + filled[edge[1]]++] = edge[0];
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
        int degree = degree(node);
        if (index < 0 || index >= degree) {
            throw new IllegalArgumentException("neighbour out of range");
        }
        return links[start[node] + index];
    }
}
