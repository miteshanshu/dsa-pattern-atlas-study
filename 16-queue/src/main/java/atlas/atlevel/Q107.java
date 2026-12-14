package atlas.atlevel;

import java.util.ArrayList;
import java.util.List;

/** 107. Binary Tree Level Order Traversal II. */
public final class Q107 {

    private Q107() {
    }

    /** The rows of the tree from the leaves up, which is the level order read backwards. */
    public static List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> levels = LevelWalk.levels(root);
        List<List<Integer>> flipped = new ArrayList<>(levels.size());
        for (int row = levels.size() - 1; row >= 0; row--) {
            flipped.add(levels.get(row));
        }
        return flipped;
    }
}
