import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a call is given a node and the text of the path above it. It adds the value of its node to the text. At a leaf it records the text. Otherwise it makes one call for each child that exists, the left child first. */
public final class BinaryTreePaths {
    /** A binary tree node. */
    public static final class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;
        public TreeNode(int val) { this.val = val; }
    }

    public List<String> binaryTreePaths(TreeNode root) {
        List<String> found = new ArrayList<>();
        walk(root, "", found);
        return found;
    }

    private void walk(TreeNode node, String above, List<String> found) {
        if (node == null) return;
        String here = above + node.val;
        if (node.left == null && node.right == null) {
            found.add(here);
            return;
        }
        walk(node.left, here + "->", found);
        walk(node.right, here + "->", found);
    }
}
