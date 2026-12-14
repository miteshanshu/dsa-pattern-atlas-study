package atlas.graphcol;

import java.util.ArrayList;
import java.util.List;

/**
 * Graph colouring: give every vertex one of a fixed number of colours so that no edge joins two vertices
 * of the same colour. The walk colours one vertex per call, tries the colours in order, refuses a colour
 * that a neighbour already wears, and records the assignment when every vertex is coloured.
 */
public final class GraphColour {
    private GraphColour() { }

    /** The colourings and the counters of one walk. */
    public static final class Result {
        private final List<int[]> colourings;
        private final int calls;
        private final int placements;
        private final int refusals;
        private final int depth;

        Result(List<int[]> colourings, int calls, int placements, int refusals, int depth) {
            this.colourings = colourings;
            this.calls = calls;
            this.placements = placements;
            this.refusals = refusals;
            this.depth = depth;
        }

        public List<int[]> colourings() { return colourings; }

        public int count() { return colourings.size(); }

        public int calls() { return calls; }

        public int placements() { return placements; }

        public int refusals() { return refusals; }

        public int depth() { return depth; }
    }

    private static final class Counters {
        private int calls;
        private int placements;
        private int refusals;
        private int depth;
    }

    public static Result colour(int vertices, int[][] edges, int colours) {
        check(vertices, edges, colours);
        boolean[][] joined = adjacency(vertices, edges);
        List<int[]> out = new ArrayList<>();
        Counters counters = new Counters();
        step(vertices, joined, colours, new int[vertices], 0, out, counters);
        return new Result(out, counters.calls, counters.placements, counters.refusals, counters.depth);
    }

    public static int count(int vertices, int[][] edges, int colours) {
        return colour(vertices, edges, colours).count();
    }

    public static int[] first(int vertices, int[][] edges, int colours) {
        List<int[]> all = colour(vertices, edges, colours).colourings();
        return all.isEmpty() ? null : all.get(0);
    }

    /** Whether no edge of the graph joins two vertices of the same colour. */
    public static boolean proper(int[] assignment, int[][] edges) {
        for (int[] edge : edges) {
            if (assignment[edge[0]] == assignment[edge[1]]) {
                return false;
            }
        }
        return true;
    }

    static boolean[][] adjacency(int vertices, int[][] edges) {
        boolean[][] joined = new boolean[vertices][vertices];
        for (int[] edge : edges) {
            joined[edge[0]][edge[1]] = true;
            joined[edge[1]][edge[0]] = true;
        }
        return joined;
    }

    static void check(int vertices, int[][] edges, int colours) {
        if (vertices < 1 || vertices > 10) {
            throw new IllegalArgumentException("vertices must be between one and ten");
        }
        if (colours < 1 || colours > 4) {
            throw new IllegalArgumentException("colours must be between one and four");
        }
        if (edges == null) {
            throw new IllegalArgumentException("edges must not be null");
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("every edge needs two ends");
            }
            if (edge[0] < 0 || edge[0] >= vertices || edge[1] < 0 || edge[1] >= vertices) {
                throw new IllegalArgumentException("an edge names a vertex outside the graph");
            }
            if (edge[0] == edge[1]) {
                throw new IllegalArgumentException("an edge cannot join a vertex to itself");
            }
        }
    }

    private static void step(int vertices, boolean[][] joined, int colours, int[] current, int vertex,
                             List<int[]> out, Counters counters) {
        counters.calls++;
        counters.depth = Math.max(counters.depth, vertex);
        if (vertex == vertices) {
            out.add(current.clone());
            return;
        }
        for (int colour = 1; colour <= colours; colour++) {
            if (!safe(joined, current, vertex, colour)) {
                counters.refusals++;
                continue;
            }
            counters.placements++;
            current[vertex] = colour;
            step(vertices, joined, colours, current, vertex + 1, out, counters);
            current[vertex] = 0;
        }
    }

    private static boolean safe(boolean[][] joined, int[] current, int vertex, int colour) {
        for (int other = 0; other < current.length; other++) {
            if (joined[vertex][other] && current[other] == colour) {
                return false;
            }
        }
        return true;
    }
}
