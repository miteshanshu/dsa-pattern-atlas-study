package atlas.graphcol;

import java.util.ArrayList;
import java.util.List;

/**
 * Count Unreachable Pairs of Nodes in an Undirected Graph (LeetCode 2316): find the size of every connected
 * component, and add the products of the sizes of the pairs of different components. The answer is a long
 * because the count of pairs grows with the square of the vertices.
 */
public final class UnreachablePairs {
    private UnreachablePairs() { }

    public static long countPairs(int n, int[][] edges) {
        List<List<Integer>> neighbours = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            neighbours.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            neighbours.get(edge[0]).add(edge[1]);
            neighbours.get(edge[1]).add(edge[0]);
        }
        boolean[] seen = new boolean[n];
        long answer = 0;
        long reached = 0;
        for (int start = 0; start < n; start++) {
            if (seen[start]) {
                continue;
            }
            long size = flood(neighbours, seen, start);
            answer += reached * size;
            reached += size;
        }
        return answer;
    }

    private static long flood(List<List<Integer>> neighbours, boolean[] seen, int start) {
        int[] stack = new int[seen.length];
        int top = 0;
        stack[top++] = start;
        seen[start] = true;
        long size = 0;
        while (top > 0) {
            int vertex = stack[--top];
            size++;
            for (int next : neighbours.get(vertex)) {
                if (!seen[next]) {
                    seen[next] = true;
                    stack[top++] = next;
                }
            }
        }
        return size;
    }
}
