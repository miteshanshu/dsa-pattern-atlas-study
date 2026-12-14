package atlas.atbst;

/** LeetCode 98. Validate Binary Search Tree, read as a question about the order in order. */
public final class Q98 {

    private static boolean increasing;
    private static long previous;
    private static boolean seen;

    private Q98() {
    }

    /**
     * Whether the tree is a search tree, judged by the order rather than by bounds.
     *
     * <p>The walk in order of a search tree increases strictly, so the tree is a search tree
     * exactly when no adjacent pair in that order fails to increase. The bounds reading carries a
     * range down the recursion; this reading carries one remembered value across the whole walk,
     * which is the same information once the walk is in order.</p>
     */
    public static boolean isValidBST(BstNode root) {
        increasing = true;
        seen = false;
        previous = 0L;
        walk(root);
        return increasing;
    }

    private static void walk(BstNode node) {
        if (node == null || !increasing) {
            return;
        }
        walk(node.left);
        if (seen && node.value <= previous) {
            increasing = false;
            return;
        }
        previous = node.value;
        seen = true;
        walk(node.right);
    }
}
