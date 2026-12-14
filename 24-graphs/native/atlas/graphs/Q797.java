package atlas.graphs;

import java.util.ArrayList;
import java.util.List;

/** 797 All Paths From Source to Target. */
public final class Q797 {
    private Q797() {
    }

    /**
     * Every path from vertex zero to the last vertex, in a directed acyclic graph.
     *
     * <p>The graph arrives already held as lists, so no representation is built. The walk keeps
     * one path and adds it to the answer when it reaches the last vertex, then takes the vertex
     * back off the path on the way out, which is what lets the same vertex sit on another path
     * later.
     */
    public static List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        if (graph == null || graph.length == 0) {
            throw new IllegalArgumentException("the graph is required");
        }
        for (int[] row : graph) {
            if (row == null) {
                throw new IllegalArgumentException("a row is required");
            }
            for (int next : row) {
                if (next < 0 || next >= graph.length) {
                    throw new IllegalArgumentException("the vertex is outside");
                }
            }
        }
        List<List<Integer>> found = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        path.add(0);
        walk(graph, 0, path, found);
        return found;
    }

    private static void walk(int[][] graph, int vertex, List<Integer> path,
            List<List<Integer>> found) {
        if (vertex == graph.length - 1) {
            found.add(List.copyOf(path));
            return;
        }
        for (int next : graph[vertex]) {
            path.add(next);
            walk(graph, next, path, found);
            path.remove(path.size() - 1);
        }
    }
}
