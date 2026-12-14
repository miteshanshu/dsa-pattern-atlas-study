package atlas.sorting.adapters.multiconditionrows;

import java.util.Arrays;
import java.util.Comparator;

public class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int[][] ranked = new int[mat.length][2];
        for (int row = 0; row < mat.length; row++) {
            int lo = 0, hi = mat[row].length;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (mat[row][mid] == 1) lo = mid + 1;
                else hi = mid;
            }
            ranked[row][0] = lo;
            ranked[row][1] = row;
        }
        Arrays.sort(ranked, Comparator.<int[]>comparingInt(a -> a[0])
                .thenComparingInt(a -> a[1]));
        int[] result = new int[k];
        for (int i = 0; i < k; i++) result[i] = ranked[i][1];
        return result;
    }
}
