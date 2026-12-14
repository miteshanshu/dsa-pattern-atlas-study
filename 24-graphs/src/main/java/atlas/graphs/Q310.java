package atlas.graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/**
 * 310 Minimum Height Trees: the roots that give a tree the smallest height.
 *
 * <p>A tree's middle is one vertex or two neighbours, and the way to find it is to peel the leaves:
 * every leaf is the farthest a tree can be from its own middle, so taking all leaves off at once and
 * repeating leaves the middle standing. Each round is one layer of the same peel Kahn's algorithm
 * uses, on an undirected graph whose degree is what counts.
 */
public final class Q310 {
    private Q310() {
    }

    /** Every root of the smallest height, in increasing order; a single vertex on its own is the root. */
    public static List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if (n <= 0) {
            throw new IllegalArgumentException("the node count must be positive");
        }
        if (edges == null) {
            throw new IllegalArgumentException("the edge list is required");
        }
        List<List<Integer>> neighbours = new ArrayList<>(n);
        for (int node = 0; node < n; node++) {
            neighbours.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("every edge is a pair of nodes");
            }
            if (edge[0] < 0 || edge[0] >= n || edge[1] < 0 || edge[1] >= n) {
                throw new IllegalArgumentException("an endpoint is outside the tree");
            }
            neighbours.get(edge[0]).add(edge[1]);
            neighbours.get(edge[1]).add(edge[0]);
        }
        List<Integer> roots = new ArrayList<>();
        if (n == 1) {
            roots.add(0);
            return roots;
        }
        int[] degree = new int[n];
        Deque<Integer> leaves = new ArrayDeque<>();
        for (int node = 0; node < n; node++) {
            degree[node] = neighbours.get(node).size();
            if (degree[node] == 1) {
                leaves.addLast(node);
            }
        }
        int left = n;
        while (left > 2) {
            int layer = leaves.size();
            left -= layer;
            for (int count = 0; count < layer; count++) {
                int leaf = leaves.pollFirst();
                for (int next : neighbours.get(leaf)) {
                    if (--degree[next] == 1) {
                        leaves.addLast(next);
                    }
                }
            }
        }
        while (!leaves.isEmpty()) {
            roots.add(leaves.pollFirst());
        }
        Collections.sort(roots);
        return roots;
    }
}
