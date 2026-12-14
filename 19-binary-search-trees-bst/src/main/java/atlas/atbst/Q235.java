package atlas.atbst;

/**
 * 235. Lowest Common Ancestor of a Binary Search Tree.
 *
 * <p>The rule names one side per step, so the answer is the first node that does not send both
 * values the same way.</p>
 */
public final class Q235 {

    private Q235() {
    }

    /** The lowest node that has both values below it, one of them possibly itself. */
    public static BstNode lowestCommonAncestor(BstNode root, int p, int q) {
        BstNode node = root;
        while (node != null) {
            if (p < node.value && q < node.value) {
                node = node.left;
            } else if (p > node.value && q > node.value) {
                node = node.right;
            } else {
                return node;
            }
        }
        return null;
    }
}
