package atlas.atbal;

/** LeetCode 236, Lowest Common Ancestor of a Binary Tree: the deepest node above both. */
public final class Q236 {

    private Q236() {
    }

    public static BalNode lowestCommonAncestor(BalNode root, BalNode first, BalNode second) {
        if (root == null || root == first || root == second) {
            return root;
        }
        BalNode left = lowestCommonAncestor(root.left, first, second);
        BalNode right = lowestCommonAncestor(root.right, first, second);
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }
}
