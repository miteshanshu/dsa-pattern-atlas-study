package atlas.cycstart;

import java.util.ArrayList;
import java.util.List;

public final class MaxInvitations2127 {
    private MaxInvitations2127() {
    }

    public static int maximumInvitations(int[] favorite) {
        int n = favorite.length;
        List<List<Integer>> incoming = new ArrayList<>();
        for (int i = 0; i < n; i++) incoming.add(new ArrayList<>());
        for (int i = 0; i < n; i++) incoming.get(favorite[i]).add(i);
        boolean[] onCycle = new boolean[n];
        boolean[] seen = new boolean[n];
        List<List<Integer>> cycles = new ArrayList<>();
        for (int start = 0; start < n; start++) {
            if (seen[start]) continue;
            List<Integer> walk = new ArrayList<>();
            int[] at = new int[n];
            java.util.Arrays.fill(at, -1);
            int node = start;
            while (!seen[node] && at[node] < 0) {
                at[node] = walk.size();
                walk.add(node);
                node = favorite[node];
            }
            if (at[node] >= 0) {
                List<Integer> cycle = new ArrayList<>(walk.subList(at[node], walk.size()));
                for (int member : cycle) onCycle[member] = true;
                cycles.add(cycle);
            }
            for (int visited : walk) seen[visited] = true;
        }
        int[] chain = new int[n];
        boolean[] done = new boolean[n];
        int pairTotal = 0;
        int best = 0;
        for (List<Integer> cycle : cycles) {
            if (cycle.size() == 2) {
                pairTotal += 2 + chainLength(cycle.get(0), favorite, incoming, onCycle, chain, done)
                        + chainLength(cycle.get(1), favorite, incoming, onCycle, chain, done);
            } else {
                best = Math.max(best, cycle.size());
            }
        }
        return Math.max(best, pairTotal);
    }

    private static int chainLength(int node, int[] favorite, List<List<Integer>> incoming, boolean[] onCycle, int[] chain, boolean[] done) {
        if (done[node]) return chain[node];
        done[node] = true;
        int best = 0;
        for (int child : incoming.get(node)) {
            if (onCycle[child]) continue;
            best = Math.max(best, chainLength(child, favorite, incoming, onCycle, chain, done) + 1);
        }
        chain[node] = best;
        return best;
    }
}
