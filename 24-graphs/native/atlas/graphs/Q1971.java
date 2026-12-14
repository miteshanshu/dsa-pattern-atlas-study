package atlas.graphs;

import java.util.ArrayDeque;
import java.util.Deque;

/** 1971. Find if Path Exists in Graph. */
public final class Q1971 {
    private Q1971() {
    }

    /**
     * Builds the lists from the pairs and then walks from the source. The walk is here only to
     * read the lists; the walks themselves are the subject of later rows.
     */
    public static boolean validPath(int n, int[][] edges, int source, int destination) {
        if (edges == null) {
            throw new IllegalArgumentException("the edges are required");
        }
        if (n <= 0) {
            throw new IllegalArgumentException("the vertex count is required");
        }
        if (source < 0 || source >= n || destination < 0 || destination >= n) {
            throw new IllegalArgumentException("a vertex is outside the graph");
        }
        AdjacencyList graph = new AdjacencyList(n);
        for (int[] edge : edges) {
            require(edge);
            graph.addUndirectedEdge(edge[0], edge[1]);
        }
        boolean[] seen = new boolean[n];
        Deque<Integer> frontier = new ArrayDeque<>();
        seen[source] = true;
        frontier.push(source);
        while (!frontier.isEmpty()) {
            int vertex = frontier.pop();
            if (vertex == destination) {
                return true;
            }
            for (int next : graph.neighbours(vertex)) {
                if (!seen[next]) {
                    seen[next] = true;
                    frontier.push(next);
                }
            }
        }
        return false;
    }

    private static void require(int[] edge) {
        if (edge == null || edge.length != 2) {
            throw new IllegalArgumentException("an edge is a pair");
        }
    }
}
