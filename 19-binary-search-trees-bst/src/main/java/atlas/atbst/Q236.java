package atlas.atbst;

/**
 * 236. Lowest Common Ancestor of a Binary Tree.
 *
 * <p>Without the rule there is no side to take, so the answer is found from below: a node reports
 * itself when it is one of the two values, and the first node that hears from both sides is the
 * lowest common ancestor.</p>
 */
public final class Q236 {

    private Q236() {
    }

    /** The lowest node that holds both values below it, one of them possibly itself. */
    public static BstNode lowestCommonAncestor(BstNode root, int p, int q) {
        if (root == null || root.value == p || root.value == q) {
            return root;
        }
        BstNode left = lowestCommonAncestor(root.left, p, q);
        BstNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }
}
