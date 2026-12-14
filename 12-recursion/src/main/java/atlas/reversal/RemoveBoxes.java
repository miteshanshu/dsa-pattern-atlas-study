package atlas.reversal;

/** Standalone solution: the state is the range of boxes left and the number of boxes of the first color already waiting on its left, a call either removes the first color now or joins it to a later box of the same color after clearing the boxes between, and a table keeps each state. */
public final class RemoveBoxes {
    public int removeBoxes(int[] boxes) {
        int n = boxes.length;
        return best(boxes, 0, n - 1, 0, new int[n][n][n]);
    }

    private int best(int[] b, int left, int right, int waiting, int[][][] memo) {
        if (left > right) return 0;
        if (memo[left][right][waiting] != 0) return memo[left][right][waiting];
        int low = left, extra = waiting;
        while (low + 1 <= right && b[low + 1] == b[low]) {
            low++;
            extra++;
        }
        int result = (extra + 1) * (extra + 1) + best(b, low + 1, right, 0, memo);
        for (int m = low + 1; m <= right; m++) {
            if (b[m] == b[low]) result = Math.max(result, best(b, low + 1, m - 1, 0, memo) + best(b, m, right, extra + 1, memo));
        }
        memo[left][right][waiting] = result;
        return result;
    }
}
