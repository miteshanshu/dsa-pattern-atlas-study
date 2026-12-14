package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** 2685 Count the Number of Complete Components. */
public final class Q2685 {
    private Q2685() {
    }

    /**
     * How many connected components have an edge between every pair of their vertices.
     *
     * <p>Each component is read with one breadth-first walk, and the walk also collects its
     * members and their edge ends. A component of k vertices is complete exactly when it holds
     * k times k minus one over two edges, so the count of edge ends divided by two is compared
     * with that number.
     */
    public static int countCompleteComponents(int n, int[][] edges) {
        if (n <= 0) {
            throw new IllegalArgumentException("the vertex count is required");
        }
        if (edges == null) {
            throw new IllegalArgumentException("the edge list is required");
        }
        AdjacencyList graph = new AdjacencyList(n);
        for (int[] edge : edges) {
            require(edge, n);
            graph.addUndirectedEdge(edge[0], edge[1]);
        }
        boolean[] seen = new boolean[n];
        int complete = 0;
        for (int start = 0; start < n; start++) {
            if (seen[start]) {
                continue;
            }
            List<Integer> members = walk(graph, start, seen);
            int ends = 0;
            for (int vertex : members) {
                ends += graph.outDegree(vertex);
            }
            int size = members.size();
            int pairs = size * (size - 1) / 2;
            if (ends / 2 == pairs) {
                complete++;
            }
        }
        return complete;
    }

    private static List<Integer> walk(AdjacencyList graph, int start, boolean[] seen) {
        List<Integer> members = new ArrayList<>();
        Deque<Integer> queue = new ArrayDeque<>();
        seen[start] = true;
        queue.add(start);
        while (!queue.isEmpty()) {
            int vertex = queue.remove();
            members.add(vertex);
            for (int next : graph.neighbours(vertex)) {
                if (!seen[next]) {
                    seen[next] = true;
                    queue.add(next);
                }
            }
        }
        return members;
    }

    private static void require(int[] edge, int n) {
        if (edge == null || edge.length != 2) {
            throw new IllegalArgumentException("an edge is a pair of vertices");
        }
        if (edge[0] < 0 || edge[0] >= n) {
            throw new IllegalArgumentException("the vertex is outside the graph");
        }
        if (edge[1] < 0 || edge[1] >= n) {
            throw new IllegalArgumentException("the vertex is outside the graph");
        }
    }
}
