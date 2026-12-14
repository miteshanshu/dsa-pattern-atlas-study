package atlas.atlevel;

import java.util.ArrayList;
import java.util.List;

/** The same rows found without a queue: descend the tree and drop each value into its own depth. */
public final class LevelWalkOracle {

    private LevelWalkOracle() {
    }

    public static List<List<Integer>> levels(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        descend(root, 0, levels);
        return levels;
    }

    private static void descend(TreeNode node, int depth, List<List<Integer>> levels) {
        if (node == null) {
            return;
        }
        if (depth == levels.size()) {
            levels.add(new ArrayList<>());
        }
        levels.get(depth).add(node.value());
        descend(node.left(), depth + 1, levels);
        descend(node.right(), depth + 1, levels);
    }
}
