package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Cycle detection on a directed graph, in the two forms a directed graph needs.
 *
 * <p>The parent exception of the undirected row does not work here, because a directed edge is
 * stored once and a visited neighbour really can close a cycle. The walk therefore colours its
 * vertices: grey while a vertex is on the current path, black once the path has left it, and a grey
 * neighbour is a cycle. The second form peels the vertices that have nothing waiting on them, and a
 * graph that cannot be peeled empty holds a cycle.
 */
public final class DirectedCycle {
    private DirectedCycle() {
    }

    /**
     * Whether the graph holds a directed cycle, by a recursion that colours what it is walking.
     *
     * <p>Edges are pairs of {@code from, to} over vertices numbered from zero.
     */
    public static boolean hasCycle(int vertices, int[][] edges) {
        List<List<Integer>> out = outgoing(vertices, edges);
        int[] colour = new int[vertices];
        for (int start = 0; start < vertices; start++) {
            if (colour[start] == 0 && walk(out, colour, start)) {
                return true;
            }
        }
        return false;
    }

    private static boolean walk(List<List<Integer>> out, int[] colour, int vertex) {
        colour[vertex] = 1;
        for (int next : out.get(vertex)) {
            if (colour[next] == 1) {
                return true;
            }
            if (colour[next] == 0 && walk(out, colour, next)) {
                return true;
            }
        }
        colour[vertex] = 2;
        return false;
    }

    /**
     * A topological order of the graph, or an empty array when the graph holds a cycle.
     *
     * <p>The peel takes every vertex nothing points at, removes it, and repeats; a graph with a
     * cycle leaves at least one vertex that is never taken.
     */
    public static int[] topologicalOrder(int vertices, int[][] edges) {
        List<List<Integer>> out = outgoing(vertices, edges);
        int[] waiting = new int[vertices];
        for (int[] edge : edges) {
            waiting[edge[1]]++;
        }
        Deque<Integer> ready = new ArrayDeque<>();
        for (int vertex = 0; vertex < vertices; vertex++) {
            if (waiting[vertex] == 0) {
                ready.addLast(vertex);
            }
        }
        int[] order = new int[vertices];
        int placed = 0;
        while (!ready.isEmpty()) {
            int vertex = ready.pollFirst();
            order[placed++] = vertex;
            for (int next : out.get(vertex)) {
                waiting[next]--;
                if (waiting[next] == 0) {
                    ready.addLast(next);
                }
            }
        }
        return placed == vertices ? order : new int[0];
    }

    /** Whether the graph holds a cycle, by the peel: a graph that cannot be emptied has one. */
    public static boolean hasCycleByPeel(int vertices, int[][] edges) {
        return topologicalOrder(vertices, edges).length != vertices;
    }

    private static List<List<Integer>> outgoing(int vertices, int[][] edges) {
        if (vertices < 0) {
            throw new IllegalArgumentException("the vertex count cannot be negative");
        }
        if (edges == null) {
            throw new IllegalArgumentException("the edges are required");
        }
        List<List<Integer>> out = new ArrayList<>();
        for (int vertex = 0; vertex < vertices; vertex++) {
            out.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("an edge joins two vertices");
            }
            if (edge[0] < 0 || edge[0] >= vertices || edge[1] < 0 || edge[1] >= vertices) {
                throw new IllegalArgumentException("an edge names a vertex outside the graph");
            }
            out.get(edge[0]).add(edge[1]);
        }
        return out;
    }
}
