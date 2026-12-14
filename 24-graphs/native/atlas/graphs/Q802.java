package atlas.graphs;

import java.util.ArrayList;
import java.util.List;

/** 802 Find Eventual Safe States. */
public final class Q802 {
    private static final int UNKNOWN = 0;
    private static final int SAFE = 1;
    private static final int UNSAFE = 2;

    private Q802() {
    }

    /**
     * The vertices from which every path ends at a vertex with no outgoing edge.
     *
     * <p>A vertex is safe when all of its neighbours are safe, so the answer is a depth-first
     * walk that remembers a verdict per vertex. A vertex met again while it is still being
     * walked is on a cycle, which makes it unsafe, and the verdict is written on the way out so
     * the walk never has to repeat a vertex.
     */
    public static List<Integer> eventualSafeNodes(int[][] graph) {
        if (graph == null) {
            throw new IllegalArgumentException("the graph is required");
        }
        int[] state = new int[graph.length];
        List<Integer> safe = new ArrayList<>();
        for (int vertex = 0; vertex < graph.length; vertex++) {
            if (settle(graph, vertex, state)) {
                safe.add(vertex);
            }
        }
        return safe;
    }

    private static boolean settle(int[][] graph, int vertex, int[] state) {
        if (state[vertex] != UNKNOWN) {
            return state[vertex] == SAFE;
        }
        state[vertex] = UNSAFE;
        for (int next : graph[vertex]) {
            if (!settle(graph, next, state)) {
                return false;
            }
        }
        state[vertex] = SAFE;
        return true;
    }
}
