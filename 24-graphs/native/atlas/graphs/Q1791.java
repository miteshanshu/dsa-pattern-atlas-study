package atlas.graphs;

import java.util.HashMap;
import java.util.Map;

/** 1791. Find Center of Star Graph. */
public final class Q1791 {
    private Q1791() {
    }

    /**
     * Returns the centre of a star graph given as its edges.
     *
     * <p>A star has one centre joined to every other vertex, so the centre is the only vertex
     * whose degree is the number of vertices minus one. Counting the two ends of every edge gives
     * that degree without building the graph itself.
     */
    public static int findCenter(int[][] edges) {
        if (edges == null || edges.length == 0) {
            throw new IllegalArgumentException("the edges are required");
        }
        Map<Integer, Integer> degree = new HashMap<>();
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2 || edge[0] == edge[1]) {
                throw new IllegalArgumentException("each edge joins two different vertices");
            }
            degree.merge(edge[0], 1, Integer::sum);
            degree.merge(edge[1], 1, Integer::sum);
        }
        int vertices = edges.length + 1;
        int centre = -1;
        int best = -1;
        for (Map.Entry<Integer, Integer> entry : degree.entrySet()) {
            if (entry.getValue() > best) {
                best = entry.getValue();
                centre = entry.getKey();
            }
        }
        if (best != vertices - 1) {
            throw new IllegalArgumentException("the edges are not a star");
        }
        return centre;
    }
}
