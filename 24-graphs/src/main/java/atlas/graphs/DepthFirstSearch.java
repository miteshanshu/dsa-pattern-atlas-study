package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Depth-first search over an adjacency list: a mark, and a frontier that is a stack.
 *
 * <p>The recursive form follows one edge as far as it can before it backs up, and the mark is
 * set on the way in, so each vertex is entered once. The iterative form keeps the same order
 * with an explicit stack, pushing the neighbours so that the first one added is read first.
 */
public final class DepthFirstSearch {
    private DepthFirstSearch() {
    }

    /** The vertices in the order the walk entered them, the source first. */
    public static List<Integer> order(AdjacencyList graph, int source) {
        require(graph, source);
        List<Integer> visited = new ArrayList<>();
        enter(graph, source, new boolean[graph.vertexCount()], visited);
        return visited;
    }

    /** The vertices in the order the walk left them, so a leaf comes first. */
    public static List<Integer> postorder(AdjacencyList graph, int source) {
        require(graph, source);
        List<Integer> finished = new ArrayList<>();
        leave(graph, source, new boolean[graph.vertexCount()], finished);
        return finished;
    }

    /** The same order as the recursive walk, with the frontier held in a stack. */
    public static List<Integer> iterative(AdjacencyList graph, int source) {
        require(graph, source);
        boolean[] seen = new boolean[graph.vertexCount()];
        List<Integer> visited = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        seen[source] = true;
        stack.push(source);
        while (!stack.isEmpty()) {
            int vertex = stack.pop();
            visited.add(vertex);
            List<Integer> row = graph.neighbours(vertex);
            for (int at = row.size() - 1; at >= 0; at--) {
                int next = row.get(at);
                if (!seen[next]) {
                    seen[next] = true;
                    stack.push(next);
                }
            }
        }
        return visited;
    }

    /** The number of edges on the longest path the walk follows, the source counting zero. */
    public static int deepest(AdjacencyList graph, int source) {
        require(graph, source);
        return descend(graph, source, new boolean[graph.vertexCount()]);
    }

    private static void enter(AdjacencyList graph, int vertex, boolean[] seen, List<Integer> out) {
        seen[vertex] = true;
        out.add(vertex);
        for (int next : graph.neighbours(vertex)) {
            if (!seen[next]) {
                enter(graph, next, seen, out);
            }
        }
    }

    private static void leave(AdjacencyList graph, int vertex, boolean[] seen, List<Integer> out) {
        seen[vertex] = true;
        for (int next : graph.neighbours(vertex)) {
            if (!seen[next]) {
                leave(graph, next, seen, out);
            }
        }
        out.add(vertex);
    }

    private static int descend(AdjacencyList graph, int vertex, boolean[] seen) {
        seen[vertex] = true;
        int deepest = 0;
        for (int next : graph.neighbours(vertex)) {
            if (!seen[next]) {
                int below = descend(graph, next, seen) + 1;
                if (below > deepest) {
                    deepest = below;
                }
            }
        }
        return deepest;
    }

    private static void require(AdjacencyList graph, int source) {
        if (graph == null) {
            throw new IllegalArgumentException("the graph is required");
        }
        if (source < 0 || source >= graph.vertexCount()) {
            throw new IllegalArgumentException("the source is outside the graph");
        }
    }
}
