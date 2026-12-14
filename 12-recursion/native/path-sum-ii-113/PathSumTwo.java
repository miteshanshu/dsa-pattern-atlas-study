import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a call adds its value to the path and takes it from the remaining sum. At a leaf it records a copy of the path when nothing remains. It removes its value from the path before it returns, so the path is exact for the next call. */
public final class PathSumTwo {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> found = new ArrayList<>();
        walk(root, targetSum, new ArrayList<>(), found);
        return found;
    }

    private void walk(TreeNode node, int remaining, List<Integer> path, List<List<Integer>> found) {
        if (node == null) return;
        path.add(node.val);
        remaining -= node.val;
        if (node.left == null && node.right == null) {
            if (remaining == 0) found.add(new ArrayList<>(path));
        } else {
            walk(node.left, remaining, path, found);
            walk(node.right, remaining, path, found);
        }
        path.remove(path.size() - 1);
    }
}
