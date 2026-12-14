package atlas.states;

import java.util.List;

/** Standalone solution: a call is the state (row, column) and returns the smallest sum of a path from that cell down to the last row. It adds the cell to the smaller answer of the two cells below, and each state is solved once. */
public final class TriangleMinPath {
    public int minimumTotal(List<List<Integer>> triangle) {
        int rows = triangle.size();
        int[][] memo = new int[rows][rows];
        for (int[] row : memo) java.util.Arrays.fill(row, Integer.MAX_VALUE);
        return best(triangle, 0, 0, memo);
    }

    private int best(List<List<Integer>> t, int r, int c, int[][] memo) {
        if (memo[r][c] != Integer.MAX_VALUE) return memo[r][c];
        int here = t.get(r).get(c);
        if (r == t.size() - 1) return memo[r][c] = here;
        return memo[r][c] = here + Math.min(best(t, r + 1, c, memo), best(t, r + 1, c + 1, memo));
    }
}
