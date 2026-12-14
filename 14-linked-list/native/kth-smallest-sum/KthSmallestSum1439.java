package atlas.mergek;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Practice 1439: the k th smallest sum of one value taken from each row.
 * Each row merges the sorted sums so far with that row's sorted values, keeping only k of them.
 */
public final class KthSmallestSum1439 {
    private KthSmallestSum1439() {
    }

    public static int kthSmallest(int[][] matrix, int k) {
        int[] sums = new int[]{0};
        for (int[] row : matrix) {
            sums = mergeKeepSmallest(sums, row, k);
        }
        return sums[k - 1];
    }

    private static int[] mergeKeepSmallest(int[] sums, int[] row, int k) {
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
