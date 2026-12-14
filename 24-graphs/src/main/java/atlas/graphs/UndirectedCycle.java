package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Cycle detection on an undirected graph: a walk that remembers the vertex it came from, and a
 * disjoint set that answers the same question by refusing to join two vertices already joined.
 *
 * <p>In an undirected graph every edge is seen twice, once from each end, so a visited neighbour is
 * only a cycle when it is not the vertex the walk arrived from. That single exception is the whole
 * of the walk, and the disjoint set needs no exception at all: an edge whose ends are already in one
 * set closes a cycle, whatever direction it is read from.
 */
public final class UndirectedCycle {
    private UndirectedCycle() {
    }

    /**
     * Whether the graph holds a cycle, by a breadth-first walk that carries each vertex's parent.
     *
     * <p>Vertices are numbered from zero to {@code vertices - 1} and every edge joins two of them.
     */
    public static boolean hasCycle(int vertices, int[][] edges) {
        List<List<Integer>> neighbours = adjacency(vertices, edges);
        boolean[] seen = new boolean[vertices];
        for (int start = 0; start < vertices; start++) {
            if (seen[start]) {
                continue;
            }
            Deque<int[]> queue = new ArrayDeque<>();
            seen[start] = true;
            queue.addLast(new int[] {start, -1});
            while (!queue.isEmpty()) {
                int[] here = queue.pollFirst();
                for (int next : neighbours.get(here[0])) {
                    if (!seen[next]) {
                        seen[next] = true;
                        queue.addLast(new int[] {next, here[0]});
                    } else if (next != here[1]) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /** The same question by a recursion that carries the parent down the call stack. */
    public static boolean hasCycleByParent(int vertices, int[][] edges) {
        List<List<Integer>> neighbours = adjacency(vertices, edges);
        boolean[] seen = new boolean[vertices];
        for (int start = 0; start < vertices; start++) {
            if (!seen[start] && walk(neighbours, seen, start, -1)) {
                return true;
            }
        }
        return false;
    }

    private static boolean walk(List<List<Integer>> neighbours, boolean[] seen, int vertex, int parent) {
        seen[vertex] = true;
        for (int next : neighbours.get(vertex)) {
            if (!seen[next]) {
                if (walk(neighbours, seen, next, vertex)) {
                    return true;
                }
            } else if (next != parent) {
                return true;
            }
        }
        return false;
    }

    /**
     * The first edge that closes a cycle, by a disjoint set that joins the ends of each edge in
     * order and reports the first edge whose ends are already joined.
     */
    public static int[] redundantEdge(int[][] edges) {
        if (edges == null || edges.length == 0) {
            throw new IllegalArgumentException("the edges are required");
        }
        int vertices = 0;
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("an edge joins two vertices");
            }
            vertices = Math.max(vertices, Math.max(edge[0], edge[1]));
        }
        int[] parent = new int[vertices + 1];
        for (int vertex = 0; vertex <= vertices; vertex++) {
            parent[vertex] = vertex;
        }
        for (int[] edge : edges) {
            if (edge[0] < 0 || edge[1] < 0) {
                throw new IllegalArgumentException("a vertex number cannot be negative");
            }
            int left = root(parent, edge[0]);
            int right = root(parent, edge[1]);
            if (left == right) {
                return new int[] {edge[0], edge[1]};
            }
            parent[left] = right;
        }
        throw new IllegalArgumentException("the edges hold no cycle");
    }

    /**
     * The connections that have to be moved to join every machine into one network, or -1 when
     * there are not enough connections to try.
     */
    public static int networkOperations(int computers, int[][] connections) {
        if (computers < 1) {
            throw new IllegalArgumentException("at least one computer is required");
        }
        if (connections == null) {
            throw new IllegalArgumentException("the connections are required");
        }
        for (int[] connection : connections) {
            if (connection == null || connection.length != 2) {
                throw new IllegalArgumentException("a connection joins two computers");
            }
            if (connection[0] < 0 || connection[0] >= computers
                    || connection[1] < 0 || connection[1] >= computers) {
                throw new IllegalArgumentException("a connection names a computer outside the network");
            }
        }
        if (connections.length < computers - 1) {
            return -1;
        }
        int[] parent = new int[computers];
        for (int computer = 0; computer < computers; computer++) {
            parent[computer] = computer;
        }
        int groups = computers;
        for (int[] connection : connections) {
            int left = root(parent, connection[0]);
            int right = root(parent, connection[1]);
            if (left != right) {
                parent[left] = right;
                groups--;
            }
        }
        return groups - 1;
    }

    private static int root(int[] parent, int vertex) {
        int here = vertex;
        while (parent[here] != here) {
            here = parent[here];
        }
        return here;
    }

    private static List<List<Integer>> adjacency(int vertices, int[][] edges) {
        if (vertices < 0) {
            throw new IllegalArgumentException("the vertex count cannot be negative");
        }
        if (edges == null) {
            throw new IllegalArgumentException("the edges are required");
        }
        List<List<Integer>> neighbours = new ArrayList<>();
        for (int vertex = 0; vertex < vertices; vertex++) {
            neighbours.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("an edge joins two vertices");
            }
            if (edge[0] < 0 || edge[0] >= vertices || edge[1] < 0 || edge[1] >= vertices) {
                throw new IllegalArgumentException("an edge names a vertex outside the graph");
            }
            neighbours.get(edge[0]).add(edge[1]);
            neighbours.get(edge[1]).add(edge[0]);
        }
        return neighbours;
    }
}
