import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    public int kthSmallest(int[][] mat, int k) {
        int[] sums = new int[]{0};
        for (int[] row : mat) {
            sums = keepSmallest(sums, row, k);
        }
        return sums[k - 1];
    }

    private int[] keepSmallest(int[] sums, int[] row, int k) {
        PriorityQueue<int[]> frontier = new PriorityQueue<>(Comparator.comparingInt(pair -> pair[0]));
        boolean[][] seen = new boolean[sums.length][row.length];
        frontier.add(new int[]{sums[0] + row[0], 0, 0});
        seen[0][0] = true;
        List<Integer> kept = new ArrayList<>();
        while (!frontier.isEmpty() && kept.size() < k) {
            int[] pair = frontier.poll();
            kept.add(pair[0]);
            int i = pair[1];
            int j = pair[2];
            if (i + 1 < sums.length && !seen[i + 1][j]) {
                seen[i + 1][j] = true;
                frontier.add(new int[]{sums[i + 1] + row[j], i + 1, j});
            }
            if (j + 1 < row.length && !seen[i][j + 1]) {
                seen[i][j + 1] = true;
                frontier.add(new int[]{sums[i] + row[j + 1], i, j + 1});
            }
        }
        int[] out = new int[kept.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = kept.get(i);
        }
        return out;
    }
}
