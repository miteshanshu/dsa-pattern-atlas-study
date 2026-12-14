package atlas.atbst;

/** LeetCode 530. Minimum Absolute Difference in BST. */
public final class Q530 {

    private static int best;
    private static int previous;
    private static boolean seen;

    private Q530() {
    }

    public static int getMinimumDifference(BstNode root) {
        best = Integer.MAX_VALUE;
        previous = 0;
        seen = false;
        walk(root);
        return best;
    }

    private static void walk(BstNode node) {
        if (node == null) {
            return;
        }
        walk(node.left);
        if (seen && node.value - previous < best) {
            best = node.value - previous;
        }
        previous = node.value;
        seen = true;
        walk(node.right);
    }
}
