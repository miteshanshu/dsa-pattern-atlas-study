package atlas.atlevel;

import java.util.List;

/** 515. Find Largest Value in Each Tree Row. */
public final class Q515 {

    private Q515() {
    }

    /** The largest value of every row, which the walk gives one row at a time. */
    public static int[] largestValues(TreeNode root) {
        List<List<Integer>> levels = LevelWalk.levels(root);
        int[] largest = new int[levels.size()];
        for (int row = 0; row < levels.size(); row++) {
            int best = Integer.MIN_VALUE;
            for (int value : levels.get(row)) {
                best = Math.max(best, value);
            }
            largest[row] = best;
        }
        return largest;
    }
}
