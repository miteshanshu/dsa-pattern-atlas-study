import java.util.ArrayList;
import java.util.List;

/**
 * Count Unreachable Pairs of Nodes in an Undirected Graph (LeetCode 2316), standalone: measure every
 * connected component with an explicit stack, then add the products of the sizes seen so far with the size
 * of the component just measured. A long carries the answer because the pairs grow with the square of n.
 */
public final class ComponentPairs {
    private ComponentPairs() { }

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
        int[] stack = new int[n];
        long answer = 0;
        long reached = 0;
        for (int start = 0; start < n; start++) {
            if (seen[start]) {
                continue;
            }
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
            answer += reached * size;
            reached += size;
        }
        return answer;
    }

    public static void main(String[] args) {
        System.out.println(countPairs(3, new int[][] {{0, 1}, {0, 2}, {1, 2}}));
        System.out.println(countPairs(7, new int[][] {{0, 2}, {0, 5}, {2, 4}, {1, 6}, {5, 4}}));
    }
}
