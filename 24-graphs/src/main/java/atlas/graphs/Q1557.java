package atlas.graphs;

import java.util.ArrayList;
import java.util.List;

/** 1557. Minimum Number of Vertices to Reach All Nodes. */
public final class Q1557 {
    private Q1557() {
    }

    /**
     * Returns the vertices with no edge entering them, which is the smallest set that reaches
     * every vertex of the graph.
     *
     * <p>A vertex with an edge entering it is reachable from somewhere else, so it never has to be
     * in the set. A vertex with nothing entering it has to be in the set, because no other vertex
     * can reach it. The table of who enters whom is a single column of the adjacency matrix, and
     * one pass over the edges fills it.
     */
    public static List<Integer> findSmallestSetOfVertices(int n, int[][] edges) {
        if (n <= 0) {
            throw new IllegalArgumentException("the vertex count is required");
        }
        boolean[] entered = new boolean[n];
        if (edges != null) {
            for (int[] edge : edges) {
                if (edge == null || edge.length != 2) {
                    throw new IllegalArgumentException("each edge names two vertices");
                }
                if (edge[0] < 0 || edge[0] >= n || edge[1] < 0 || edge[1] >= n) {
                    throw new IllegalArgumentException("a vertex is outside the graph");
                }
                entered[edge[1]] = true;
            }
        }
        List<Integer> answer = new ArrayList<>();
        for (int vertex = 0; vertex < n; vertex++) {
            if (!entered[vertex]) {
                answer.add(vertex);
            }
        }
        return answer;
    }
}
