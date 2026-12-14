package atlas.atsym;

/** LeetCode 1372. Longest ZigZag Path in a Binary Tree. */
public final class Q1372 {

    private static int best;

    private Q1372() {
    }

    public static int longestZigZag(SymNode root) {
        best = 0;
        step(root, true);
        step(root, false);
        return best;
    }

    private static int step(SymNode node, boolean toLeft) {
        if (node == null) {
            return -1;
        }
        int fromLeft = step(node.left, false);
        int fromRight = step(node.right, true);
        best = Math.max(best, Math.max(fromLeft, fromRight) + 1);
        return toLeft ? fromLeft + 1 : fromRight + 1;
    }
}
