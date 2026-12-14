package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/**
 * Distances from one vertex in an unweighted undirected graph, taken a layer at a time.
 *
 * <p>Every edge costs one step, so a breadth-first walk reaches each vertex on its shortest
 * path: the walk finishes every vertex at distance one before it looks at distance two. The
 * distance array doubles as the visited mark, because a vertex that already has a distance
 * never needs another one.
 */
public final class ShortestPath {
    private ShortestPath() {
    }

    /**
     * Distance from the source to every vertex, or minus one where no path exists.
     */
    public static int[] distances(int vertices, int[][] edges, int source) {
        check(vertices, edges);
        checkVertex(vertices, source, "source");
        List<List<Integer>> next = adjacency(vertices, edges);
        int[] distance = new int[vertices];
        Arrays.fill(distance, -1);
        distance[source] = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.addLast(source);
        while (!queue.isEmpty()) {
            int vertex = queue.pollFirst();
            for (int neighbour : next.get(vertex)) {
                if (distance[neighbour] < 0) {
                    distance[neighbour] = distance[vertex] + 1;
                    queue.addLast(neighbour);
                }
            }
        }
        return distance;
    }

    /**
     * The vertices of one shortest path from the source to the target, both ends included, or an
     * empty list when the target cannot be reached.
     */
    public static List<Integer> path(int vertices, int[][] edges, int source, int target) {
        check(vertices, edges);
        checkVertex(vertices, source, "source");
        checkVertex(vertices, target, "target");
        List<List<Integer>> next = adjacency(vertices, edges);
        int[] parent = new int[vertices];
        Arrays.fill(parent, -1);
        boolean[] seen = new boolean[vertices];
        seen[source] = true;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.addLast(source);
        while (!queue.isEmpty()) {
            int vertex = queue.pollFirst();
            for (int neighbour : next.get(vertex)) {
                if (!seen[neighbour]) {
                    seen[neighbour] = true;
                    parent[neighbour] = vertex;
                    queue.addLast(neighbour);
                }
            }
        }
        List<Integer> answer = new ArrayList<>();
        if (!seen[target]) {
            return answer;
        }
        for (int vertex = target; vertex != -1; vertex = parent[vertex]) {
            answer.add(0, vertex);
        }
        return answer;
    }

    /**
     * The vertices grouped by distance from the source, each group in increasing order, with
     * unreachable vertices left out.
     */
    public static List<List<Integer>> layers(int vertices, int[][] edges, int source) {
        int[] distance = distances(vertices, edges, source);
        int far = 0;
        for (int value : distance) {
            far = Math.max(far, value);
        }
        List<List<Integer>> answer = new ArrayList<>();
        for (int step = 0; step <= far; step++) {
            answer.add(new ArrayList<>());
        }
        for (int vertex = 0; vertex < vertices; vertex++) {
            if (distance[vertex] >= 0) {
                answer.get(distance[vertex]).add(vertex);
            }
        }
        return answer;
    }

    private static List<List<Integer>> adjacency(int vertices, int[][] edges) {
        List<List<Integer>> next = new ArrayList<>();
        for (int vertex = 0; vertex < vertices; vertex++) {
            next.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            next.get(edge[0]).add(edge[1]);
            next.get(edge[1]).add(edge[0]);
        }
        return next;
    }

    private static void check(int vertices, int[][] edges) {
        if (vertices < 0) {
            throw new IllegalArgumentException("vertex count must not be negative");
        }
        if (edges == null) {
            throw new IllegalArgumentException("edges are required");
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("every edge is a pair");
            }
            checkVertex(vertices, edge[0], "edge");
            checkVertex(vertices, edge[1], "edge");
        }
    }

    private static void checkVertex(int vertices, int vertex, String what) {
        if (vertex < 0 || vertex >= vertices) {
            throw new IllegalArgumentException(what + " is outside the graph");
        }
    }
}
