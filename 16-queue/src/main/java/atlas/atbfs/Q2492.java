package atlas.atbfs;

import java.util.ArrayList;
import java.util.List;

/** 2492. Minimum Score of a Path Between Two Cities. */
public final class Q2492 {

    private Q2492() {
    }

    /** The smallest road on any path from city 1 to city n, which is the smallest road in city 1's own group. */
    public static int minScore(int n, int[][] roads) {
        if (n < 2) {
            throw new IllegalArgumentException("there are at least two cities");
        }
        if (roads == null) {
            throw new IllegalArgumentException("roads must not be null");
        }
        List<List<int[]>> group = group(n, roads);
        boolean[] seen = new boolean[n];
        WalkQueue frontier = new WalkQueue(n);
        seen[0] = true;
        frontier.offer(0);
        int best = Integer.MAX_VALUE;
        while (!frontier.isEmpty()) {
            int city = frontier.poll();
            for (int[] road : group.get(city)) {
                best = Math.min(best, road[1]);
                if (!seen[road[0]]) {
                    seen[road[0]] = true;
                    frontier.offer(road[0]);
                }
            }
        }
        return best;
    }

    private static List<List<int[]>> group(int n, int[][] roads) {
        List<List<int[]>> group = new ArrayList<>(n);
        for (int city = 0; city < n; city++) {
            group.add(new ArrayList<>());
        }
        for (int[] road : roads) {
            if (road == null || road.length != 3) {
                throw new IllegalArgumentException("a road is two cities and a distance");
            }
            if (road[0] < 1 || road[0] > n || road[1] < 1 || road[1] > n) {
                throw new IllegalArgumentException("a city is out of range");
            }
            if (road[0] == road[1]) {
                throw new IllegalArgumentException("a road needs two different cities");
            }
            if (road[2] < 1) {
                throw new IllegalArgumentException("a distance is positive");
            }
            group.get(road[0] - 1).add(new int[] {road[1] - 1, road[2]});
            group.get(road[1] - 1).add(new int[] {road[0] - 1, road[2]});
        }
        return group;
    }
}
