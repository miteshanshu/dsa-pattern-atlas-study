package atlas.mcolour;

import java.util.Arrays;

/**
 * The M-colouring problem: decide whether a graph can be coloured with a fixed number of colours so that no
 * edge joins two vertices of the same colour, and answer the smallest number of colours that works. The
 * search decides one vertex per call, refuses a colour a neighbour wears, and stops at the first complete
 * colouring, so the counters show how much of the tree the decision question actually needed.
 */
public final class MColour {
    private MColour() { }

    /** The answer of one decision and the counters of the walk behind it. */
    public static final class Result {
        private final int[] colouring;
        private final int calls;
        private final int placements;
        private final int refusals;
        private final int backtracks;
        private final int depth;

        Result(int[] colouring, int calls, int placements, int refusals, int backtracks, int depth) {
            this.colouring = colouring;
            this.calls = calls;
            this.placements = placements;
            this.refusals = refusals;
            this.backtracks = backtracks;
            this.depth = depth;
        }

        public boolean exists() { return colouring != null; }

        public int[] colouring() { return colouring == null ? null : colouring.clone(); }

        public int calls() { return calls; }

        public int placements() { return placements; }

        public int refusals() { return refusals; }

        public int backtracks() { return backtracks; }

        public int depth() { return depth; }
    }

    private static final class Counters {
        private int calls;
        private int placements;
        private int refusals;
        private int backtracks;
        private int depth;
    }

    public static Result search(int vertices, int[][] edges, int colours) {
        check(vertices, edges, colours);
        boolean[][] joined = adjacency(vertices, edges);
        Counters counters = new Counters();
        int[] current = new int[vertices];
        boolean found = step(joined, colours, current, 0, counters);
        return new Result(found ? current : null, counters.calls, counters.placements, counters.refusals, counters.backtracks, counters.depth);
    }

    public static boolean exists(int vertices, int[][] edges, int colours) {
        return search(vertices, edges, colours).exists();
    }

    public static int[] first(int vertices, int[][] edges, int colours) {
        return search(vertices, edges, colours).colouring();
    }

    /** The smallest number of colours that colours the graph, which is at most the number of vertices. */
    public static int chromaticNumber(int vertices, int[][] edges) {
        check(vertices, edges, 1);
        for (int colours = 1; colours <= vertices; colours++) {
            if (exists(vertices, edges, colours)) {
                return colours;
            }
        }
        return vertices;
    }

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

    private static boolean step(boolean[][] joined, int colours, int[] current, int vertex, Counters counters) {
        counters.calls++;
        counters.depth = Math.max(counters.depth, vertex);
        if (vertex == current.length) {
            return true;
        }
        for (int colour = 1; colour <= colours; colour++) {
            if (!safe(joined, current, vertex, colour)) {
                counters.refusals++;
                continue;
            }
            counters.placements++;
            current[vertex] = colour;
            if (step(joined, colours, current, vertex + 1, counters)) {
                return true;
            }
            current[vertex] = 0;
            counters.backtracks++;
        }
        return false;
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
