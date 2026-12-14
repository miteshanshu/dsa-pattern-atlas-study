import java.util.ArrayList;
import java.util.List;

class Solution {
    public long countPairs(int n, int[][] edges) {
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
}
