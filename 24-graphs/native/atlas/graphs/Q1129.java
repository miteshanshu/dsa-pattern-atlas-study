package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/** 1129 Shortest Path with Alternating Colors: a walk whose edges take turns by colour. */
public final class Q1129 {
    private Q1129() {
    }

    /**
     * For every node, the fewest edges on a path from node zero whose colours alternate, or minus
     * one where no such path exists. The state is the node and the colour of the edge that
     * arrived, so a node is reachable twice and both arrivals are kept.
     */
    public static int[] shortestAlternatingPaths(int n, int[][] redEdges, int[][] blueEdges) {
        if (n < 1) {
            throw new IllegalArgumentException("at least one node is required");
        }
        List<List<Integer>> red = adjacency(n, redEdges, "red");
        List<List<Integer>> blue = adjacency(n, blueEdges, "blue");
        int[][] distance = new int[n][2];
        for (int[] row : distance) {
            Arrays.fill(row, -1);
        }
        distance[0][0] = 0;
        distance[0][1] = 0;
        Deque<int[]> queue = new ArrayDeque<>();
        queue.addLast(new int[] {0, 0});
        queue.addLast(new int[] {0, 1});
        while (!queue.isEmpty()) {
            int[] state = queue.pollFirst();
            int node = state[0];
            int last = state[1];
            List<List<Integer>> use = last == 0
                    ? blue : red;
            for (int next : use.get(node)) {
                if (distance[next][1 - last] < 0) {
                    distance[next][1 - last] = distance[node][last] + 1;
                    queue.addLast(new int[] {next, 1 - last});
                }
            }
        }
        int[] answer = new int[n];
        for (int node = 0; node < n; node++) {
            int redSteps = distance[node][0];
            int blueSteps = distance[node][1];
            answer[node] = redSteps < 0 ? blueSteps
                    : blueSteps < 0 ? redSteps : Math.min(redSteps, blueSteps);
        }
        return answer;
    }

    private static List<List<Integer>> adjacency(int n, int[][] edges, String colour) {
        if (edges == null) {
            throw new IllegalArgumentException(colour + " edges are required");
        }
        List<List<Integer>> next = new ArrayList<>();
        for (int node = 0; node < n; node++) {
            next.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("every edge is a pair");
            }
            if (edge[0] < 0 || edge[0] >= n || edge[1] < 0 || edge[1] >= n) {
                throw new IllegalArgumentException("an edge leaves the graph");
            }
            next.get(edge[0]).add(edge[1]);
        }
        return next;
    }
}
