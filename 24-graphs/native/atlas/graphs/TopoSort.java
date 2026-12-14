package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Topological sorting of a directed graph: an order in which every edge points forward.
 *
 * <p>Two ways to build one. Kahn's algorithm keeps the vertices whose incoming edges are all used up,
 * takes them one at a time, and lowers the count of every vertex they point at, so the order is the
 * order they leave the queue. The depth-first way finishes a vertex only after every vertex it points
 * at has finished, so the finishing order has every edge pointing backward and reversing it gives a
 * topological order. Both answer an empty array when the graph has a cycle, because a cycle leaves
 * every vertex in it waiting on another.
 */
public final class TopoSort {
    private TopoSort() {
    }

    /**
     * A topological order by Kahn's algorithm, or an empty array when the graph has a cycle.
     *
     * <p>Edges are pairs {@code {from, to}} over vertices numbered from zero. Vertices that wait on
     * nothing leave the queue first, and the order among equals is the order they were numbered.
     */
    public static int[] kahnOrder(int vertices, int[][] edges) {
        check(vertices, edges);
        List<List<Integer>> out = adjacency(vertices, edges);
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
        int taken = 0;
        while (!ready.isEmpty()) {
            int vertex = ready.pollFirst();
            order[taken++] = vertex;
            for (int next : out.get(vertex)) {
                if (--waiting[next] == 0) {
                    ready.addLast(next);
                }
            }
        }
        return taken == vertices ? order : new int[0];
    }

    /**
     * A topological order by depth-first postorder, reversed, or an empty array on a cycle.
     *
     * <p>A vertex on the current path that is met again closes a cycle, which is the only way the walk
     * fails; a vertex already finished is skipped.
     */
    public static int[] postorderOrder(int vertices, int[][] edges) {
        check(vertices, edges);
        List<List<Integer>> out = adjacency(vertices, edges);
        int[] state = new int[vertices];
        int[] finished = new int[vertices];
        int at = 0;
        for (int start = 0; start < vertices; start++) {
            if (state[start] == 0) {
                at = finish(out, state, finished, at, start);
                if (at < 0) {
                    return new int[0];
                }
            }
        }
        int[] order = new int[vertices];
        for (int index = 0; index < vertices; index++) {
            order[index] = finished[vertices - 1 - index];
        }
        return order;
    }

    /** Whether {@code order} is a permutation of every vertex with every edge pointing forward. */
    public static boolean isOrder(int vertices, int[][] edges, int[] order) {
        check(vertices, edges);
        if (order == null || order.length != vertices) {
            return false;
        }
        int[] place = new int[vertices];
        for (int index = 0; index < vertices; index++) {
            if (order[index] < 0 || order[index] >= vertices) {
                return false;
            }
            place[order[index]] = index;
        }
        boolean[] seen = new boolean[vertices];
        for (int vertex : order) {
            if (seen[vertex]) {
                return false;
            }
            seen[vertex] = true;
        }
        for (int[] edge : edges) {
            if (place[edge[0]] >= place[edge[1]]) {
                return false;
            }
        }
        return true;
    }

    private static int finish(List<List<Integer>> out, int[] state, int[] finished, int at, int vertex) {
        state[vertex] = 1;
        for (int next : out.get(vertex)) {
            if (state[next] == 1) {
                return -1;
            }
            if (state[next] == 0) {
                at = finish(out, state, finished, at, next);
                if (at < 0) {
                    return -1;
                }
            }
        }
        state[vertex] = 2;
        finished[at] = vertex;
        return at + 1;
    }

    private static List<List<Integer>> adjacency(int vertices, int[][] edges) {
        List<List<Integer>> out = new ArrayList<>(vertices);
        for (int vertex = 0; vertex < vertices; vertex++) {
            out.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            out.get(edge[0]).add(edge[1]);
        }
        return out;
    }

    private static void check(int vertices, int[][] edges) {
        if (vertices < 0) {
            throw new IllegalArgumentException("the vertex count cannot be negative");
        }
        if (edges == null) {
            throw new IllegalArgumentException("the edge list is required");
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("every edge is a pair of vertices");
            }
            if (edge[0] < 0 || edge[0] >= vertices || edge[1] < 0 || edge[1] >= vertices) {
                throw new IllegalArgumentException("an endpoint is outside the graph");
            }
        }
    }
}
