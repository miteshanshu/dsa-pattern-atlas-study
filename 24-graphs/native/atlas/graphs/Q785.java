package atlas.graphs;

/** LeetCode 785 Is Graph Bipartite?: whether an adjacency-list graph can be two-coloured. */
public final class Q785 {
    private Q785() {
    }

    /** Hands the adjacency lists to the two-colouring walk. */
    public static boolean isBipartite(int[][] graph) {
        return Bipartite.isBipartite(graph);
    }
}
