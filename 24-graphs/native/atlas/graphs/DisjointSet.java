package atlas.graphs;

/**
 * A disjoint set over a fixed set of vertices: one parent per vertex and one size per group.
 *
 * <p>Each vertex starts alone. A union joins the two groups by pointing the smaller root at the
 * larger one, which keeps every tree shallow, and a find follows the parents to the root while
 * pointing the vertices it passes at that root, so a second question about the same vertex is
 * answered in one step. The cost of a find is therefore almost constant, and the count of groups
 * falls by one on every union that actually joins two of them.
 */
public final class DisjointSet {
    private final int[] parent;
    private final int[] size;
    private int groups;

    public DisjointSet(int vertices) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("the vertex count is required");
        }
        this.parent = new int[vertices];
        this.size = new int[vertices];
        for (int vertex = 0; vertex < vertices; vertex++) {
            this.parent[vertex] = vertex;
            this.size[vertex] = 1;
        }
        this.groups = vertices;
    }

    /** The root of the group a vertex belongs to, with the path to it shortened on the way. */
    public int find(int vertex) {
        check(vertex);
        int root = vertex;
        while (parent[root] != root) {
            root = parent[root];
        }
        int at = vertex;
        while (parent[at] != at) {
            int next = parent[at];
            parent[at] = root;
            at = next;
        }
        return root;
    }

    /** Joins two groups and answers whether they were apart; a repeated union changes nothing. */
    public boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) {
            return false;
        }
        if (size[rootA] < size[rootB]) {
            int swap = rootA;
            rootA = rootB;
            rootB = swap;
        }
        parent[rootB] = rootA;
        size[rootA] += size[rootB];
        groups--;
        return true;
    }

    public boolean connected(int a, int b) {
        return find(a) == find(b);
    }

    /** The number of groups left, which is the number of vertices minus the unions that joined. */
    public int groupCount() {
        return groups;
    }

    /** The number of vertices in the group a vertex belongs to. */
    public int sizeOf(int vertex) {
        return size[find(vertex)];
    }

    private void check(int vertex) {
        if (vertex < 0 || vertex >= parent.length) {
            throw new IllegalArgumentException("the vertex is outside the set");
        }
    }
}
