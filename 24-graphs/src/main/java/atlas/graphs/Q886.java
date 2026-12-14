package atlas.graphs;

/** LeetCode 886 Possible Bipartition: whether a dislike list can be split into two groups. */
public final class Q886 {
    private Q886() {
    }

    /** Turns the dislike pairs into edges and asks whether the graph can be two-coloured. */
    public static boolean possibleBipartition(int n, int[][] dislikes) {
        return Bipartite.isBipartiteByEdges(n, dislikes);
    }
}
