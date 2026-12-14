package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Two-colouring a graph: a walk paints each vertex the opposite of the one it came from, and an edge
 * whose ends carry the same colour is the contradiction that makes the graph not bipartite.
 *
 * <p>A graph is bipartite exactly when its vertices can be split into two sides with every edge
 * crossing between them, which is the same as saying a two-colouring exists. A cycle of odd length
 * is the only obstruction: an even cycle alternates and closes, and an odd one needs both colours on
 * the same vertex.
 */
public final class Bipartite {
    private Bipartite() {
    }

    /**
     * Whether an adjacency-list graph can be two-coloured, answering for every component.
     *
     * <p>Vertex numbers are the indexes of {@code graph}, and a missing edge list is a vertex with no
     * neighbours.
     */
    public static boolean isBipartite(int[][] graph) {
        if (graph == null) {
            throw new IllegalArgumentException("the graph is required");
        }
        int vertices = graph.length;
        int[] colour = new int[vertices];
        for (int start = 0; start < vertices; start++) {
            if (colour[start] != 0) {
                continue;
            }
            if (!paint(graph, colour, start)) {
                return false;
            }
        }
        return true;
    }

    /**
     * The colour of every vertex, or an empty array when no two-colouring exists.
     *
     * <p>Colours are one and two rather than zero and one, so zero can mean uncoloured and a caller
     * can tell a vertex that was painted first from one that was never reached.
     */
    public static int[] colours(int[][] graph) {
        if (graph == null) {
            throw new IllegalArgumentException("the graph is required");
        }
        int vertices = graph.length;
        int[] colour = new int[vertices];
        for (int start = 0; start < vertices; start++) {
            if (colour[start] != 0) {
                continue;
            }
            if (!paint(graph, colour, start)) {
                return new int[0];
            }
        }
        return colour;
    }

    private static boolean paint(int[][] graph, int[] colour, int start) {
        Deque<Integer> queue = new ArrayDeque<>();
        colour[start] = 1;
        queue.addLast(start);
        while (!queue.isEmpty()) {
            int vertex = queue.pollFirst();
            int[] neighbours = graph[vertex];
            if (neighbours == null) {
                continue;
            }
            for (int next : neighbours) {
                if (next < 0 || next >= graph.length) {
                    throw new IllegalArgumentException("an edge names a vertex outside the graph");
                }
                if (colour[next] == 0) {
                    colour[next] = 3 - colour[vertex];
                    queue.addLast(next);
                } else if (colour[next] == colour[vertex]) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Whether a graph given as edges over vertices numbered from one can be two-coloured.
     *
     * <p>This is the shape a statement uses when it gives a count and a list of pairs that must not
     * share a side.
     */
    public static boolean isBipartiteByEdges(int vertices, int[][] edges) {
        if (vertices < 1) {
            throw new IllegalArgumentException("at least one vertex is required");
        }
        if (edges == null) {
            throw new IllegalArgumentException("the edges are required");
        }
        List<List<Integer>> neighbours = new ArrayList<>();
        for (int vertex = 0; vertex <= vertices; vertex++) {
            neighbours.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("an edge joins two vertices");
            }
            if (edge[0] < 1 || edge[0] > vertices || edge[1] < 1 || edge[1] > vertices) {
                throw new IllegalArgumentException("an edge names a vertex outside the graph");
            }
            neighbours.get(edge[0]).add(edge[1]);
            neighbours.get(edge[1]).add(edge[0]);
        }
        int[] colour = new int[vertices + 1];
        for (int start = 1; start <= vertices; start++) {
            if (colour[start] != 0) {
                continue;
            }
            Deque<Integer> queue = new ArrayDeque<>();
            colour[start] = 1;
            queue.addLast(start);
            while (!queue.isEmpty()) {
                int vertex = queue.pollFirst();
                for (int next : neighbours.get(vertex)) {
                    if (colour[next] == 0) {
                        colour[next] = 3 - colour[vertex];
                        queue.addLast(next);
                    } else if (colour[next] == colour[vertex]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
