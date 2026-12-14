package atlas.graphs;

/** 2039 The Time When the Network Becomes Idle. */
public final class Q2039 {
    private Q2039() {
    }

    /**
     * The first second in which no message is still travelling.
     *
     * <p>Every data server sends on its own timer until the master's reply to its first message
     * comes back, so the answer is the latest reply arrival over all servers, plus one. A server
     * at distance d has a round trip of 2d seconds, and its last send lands on the largest
     * multiple of its patience below that round trip.
     */
    public static int networkBecomesIdle(int[][] edges, int[] patience) {
        if (patience == null || patience.length < 2) {
            throw new IllegalArgumentException("the patience array is required");
        }
        if (edges == null) {
            throw new IllegalArgumentException("the edge list is required");
        }
        int servers = patience.length;
        AdjacencyList graph = new AdjacencyList(servers);
        for (int[] edge : edges) {
            require(edge, servers);
            graph.addUndirectedEdge(edge[0], edge[1]);
        }
        int[] distance = BreadthFirstSearch.distances(graph, 0);
        int last = 0;
        for (int i = 1; i < servers; i++) {
            if (patience[i] <= 0) {
                throw new IllegalArgumentException("a patience is required");
            }
            int trip = 2 * distance[i];
            int sent = idle(trip, patience[i]);
            int arrival = sent + trip;
            if (arrival > last) {
                last = arrival;
            }
        }
        return last + 1;
    }

    /** The last second a server sends before the reply to its first message returns. */
    private static int idle(int trip, int wait) {
        return ((trip - 1) / wait) * wait;
    }

    private static void require(int[] edge, int servers) {
        if (edge == null || edge.length != 2) {
            throw new IllegalArgumentException("an edge is a pair of servers");
        }
        if (edge[0] < 0 || edge[0] >= servers) {
            throw new IllegalArgumentException("the server is outside the network");
        }
        if (edge[1] < 0 || edge[1] >= servers) {
            throw new IllegalArgumentException("the server is outside the network");
        }
    }
}
