package atlas.atbst;

/** LeetCode 897. Increasing Order Search Tree. */
public final class Q897 {

    private Q897() {
    }

    /**
     * Rewrites the shape so that the order runs down a single right chain.
     *
     * <p>The walk in order is the order the chain must have, so the rewrite is the walk itself:
     * each value is read in order, its left link is cleared and it is hung on the tail of the
     * chain so far. No value moves, and every value ends with no left child and at most one right
     * child.</p>
     */
    public static BstNode increasingBST(BstNode root) {
        BstNode dummy = new BstNode(0);
        relink(root, new BstNode[] {dummy});
        return dummy.right;
    }

    private static void relink(BstNode node, BstNode[] tail) {
        if (node == null) {
            return;
        }
        relink(node.left, tail);
        node.left = null;
        tail[0].right = node;
        tail[0] = node;
        relink(node.right, tail);
    }
}
