package atlas.atbfs;

import java.util.ArrayList;
import java.util.List;

/** 1466. Reorder Routes to Make All Paths Lead to the City Zero. */
public final class Q1466 {

    private Q1466() {
    }

    /** The number of roads pointing away from the capital that have to be turned round. */
    public static int minReorder(int n, int[][] connections) {
        if (n < 1) {
            throw new IllegalArgumentException("there is at least one city");
        }
        if (connections == null || connections.length != n - 1) {
            throw new IllegalArgumentException("a tree of n cities has n minus one roads");
        }
        List<List<int[]>> graph = roads(n, connections);
        boolean[] seen = new boolean[n];
        WalkQueue frontier = new WalkQueue(n);
        seen[0] = true;
        frontier.offer(0);
        int turns = 0;
        while (!frontier.isEmpty()) {
            int city = frontier.poll();
            for (int[] road : graph.get(city)) {
                if (seen[road[0]]) {
                    continue;
                }
                seen[road[0]] = true;
                if (road[1] == 1) {
                    turns++;
                }
                frontier.offer(road[0]);
            }
        }
        return turns;
    }

    private static List<List<int[]>> roads(int n, int[][] connections) {
        List<List<int[]>> graph = new ArrayList<>(n);
        for (int city = 0; city < n; city++) {
            graph.add(new ArrayList<>());
        }
        for (int[] road : connections) {
            if (road == null || road.length != 2) {
                throw new IllegalArgumentException("a road is a pair of cities");
            }
            if (road[0] < 0 || road[0] >= n || road[1] < 0 || road[1] >= n) {
                throw new IllegalArgumentException("a city is out of range");
            }
            if (road[0] == road[1]) {
                throw new IllegalArgumentException("a road needs two different cities");
            }
            graph.get(road[0]).add(new int[] {road[1], 1});
            graph.get(road[1]).add(new int[] {road[0], 0});
        }
        return graph;
    }
}
