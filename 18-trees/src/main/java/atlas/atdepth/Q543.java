package atlas.atdepth;

/** LeetCode 543, Diameter of Binary Tree: the longest path in edges between any two nodes. */
public final class Q543 {

    private int best;

    public int diameterOfBinaryTree(DepthNode root) {
        best = 0;
        depth(root);
        return best;
    }

    private int depth(DepthNode node) {
        if (node == null) {
            return 0;
        }
        int left = depth(node.left);
        int right = depth(node.right);
        if (left + right > best) {
            best = left + right;
        }
        return 1 + Math.max(left, right);
    }
}
