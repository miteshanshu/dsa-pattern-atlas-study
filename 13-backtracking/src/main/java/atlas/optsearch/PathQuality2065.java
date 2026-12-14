package atlas.optsearch;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem 2065: walk from node zero and back within a time budget, collecting each node's value the first time it is
 * visited. The walk keeps the time spent, cuts a branch that passes the budget, and cuts a branch whose quality plus
 * every value still unvisited cannot beat the best answer found.
 */
public final class PathQuality2065 {
    private List<int[]>[] graph;
    private int[] values;
    private int[] visits;
    private int budget;
    private int best;
    private int total;

    public int maximalPathQuality(int[] values, int[][] edges, int maxTime) {
        this.values = values;
        budget = maxTime;
        total = 0;
        for (int value : values) {
            total += value;
        }
        graph = new List[values.length];
        for (int i = 0; i < values.length; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            graph[edge[0]].add(new int[]{edge[1], edge[2]});
            graph[edge[1]].add(new int[]{edge[0], edge[2]});
        }
        visits = new int[values.length];
        visits[0] = 1;
        best = 0;
        walk(0, 0, values[0], total);
        return best;
    }

    private void walk(int node, int time, int quality, int left) {
        if (quality + left <= best) {
            return;
        }
        if (node == 0) {
            best = Math.max(best, quality);
        }
        for (int[] next : graph[node]) {
            if (time + next[1] > budget) {
                continue;
            }
            int remaining = left;
            if (visits[next[0]] == 0) {
                remaining -= values[next[0]];
            }
            visits[next[0]]++;
            walk(next[0], time + next[1], quality + (visits[next[0]] == 1 ? values[next[0]] : 0), remaining);
            visits[next[0]]--;
        }
    }
}
