package atlas.graphs;

/** LeetCode 684 Redundant Connection: the edge that closes the one cycle of a tree plus an edge. */
public final class Q684 {
    private Q684() {
    }

    /** Hands the edges to the disjoint set, which answers the first edge that joins two joined ends. */
    public static int[] findRedundantConnection(int[][] edges) {
        return UndirectedCycle.redundantEdge(edges);
    }
}
