package atlas.attreerep;

/** LeetCode 226, Invert Binary Tree: every node's two children trade places. */
public final class Q226 {

    private Q226() {
    }

    /** The same tree with the left and right child of every node exchanged. */
    public static BinNode invertTree(BinNode root) {
        if (root == null) {
            return null;
        }
        BinNode left = invertTree(root.left);
        BinNode right = invertTree(root.right);
        root.left = right;
        root.right = left;
        return root;
    }
}
