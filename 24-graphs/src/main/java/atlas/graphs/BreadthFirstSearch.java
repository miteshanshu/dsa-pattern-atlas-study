package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/**
 * Breadth-first search over an adjacency list: a queue, a visited mark and a distance.
 *
 * <p>The source enters the queue, and each pass takes one vertex out and puts its unvisited
 * neighbours in at the back. Because the queue is first in first out, the vertices leave in
 * order of their distance from the source, so the first time a vertex is reached is along a
 * shortest path. A vertex is marked when it enters the queue rather than when it leaves, so a
 * vertex reached twice waits in the queue once.
 */
public final class BreadthFirstSearch {
    private BreadthFirstSearch() {
    }

    /** The vertices in the order the queue released them. */
    public static List<Integer> order(AdjacencyList graph, int source) {
        require(graph, source);
        boolean[] seen = new boolean[graph.vertexCount()];
        List<Integer> visited = new ArrayList<>();
        Deque<Integer> queue = new ArrayDeque<>();
        seen[source] = true;
        queue.add(source);
        while (!queue.isEmpty()) {
            int vertex = queue.remove();
            visited.add(vertex);
            for (int next : graph.neighbours(vertex)) {
                if (!seen[next]) {
                    seen[next] = true;
                    queue.add(next);
                }
            }
        }
        return visited;
    }

    /** The number of edges on a shortest path from the source, or -1 when none exists. */
    public static int[] distances(AdjacencyList graph, int source) {
        require(graph, source);
        int[] distance = new int[graph.vertexCount()];
        Arrays.fill(distance, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        distance[source] = 0;
        queue.add(source);
        while (!queue.isEmpty()) {
            int vertex = queue.remove();
            for (int next : graph.neighbours(vertex)) {
                if (distance[next] < 0) {
                    distance[next] = distance[vertex] + 1;
                    queue.add(next);
                }
            }
        }
        return distance;
    }

    /** One list per level, each holding the vertices that distance from the source. */
    public static List<List<Integer>> levels(AdjacencyList graph, int source) {
        require(graph, source);
        boolean[] seen = new boolean[graph.vertexCount()];
        List<List<Integer>> found = new ArrayList<>();
        Deque<Integer> queue = new ArrayDeque<>();
        seen[source] = true;
        queue.add(source);
        while (!queue.isEmpty()) {
            int width = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int at = 0; at < width; at++) {
                int vertex = queue.remove();
                level.add(vertex);
                for (int next : graph.neighbours(vertex)) {
                    if (!seen[next]) {
                        seen[next] = true;
                        queue.add(next);
                    }
                }
            }
            found.add(level);
        }
        return found;
    }

    /** The largest distance the search reaches, or 0 when the source stands alone. */
    public static int farthest(AdjacencyList graph, int source) {
        int far = 0;
        for (int value : distances(graph, source)) {
            if (value > far) {
                far = value;
            }
        }
        return far;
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
