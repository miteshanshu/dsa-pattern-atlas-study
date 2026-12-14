package atlas.atbnd;

/** LeetCode 513, Find Bottom Left Tree Value: the deepest row's first value. */
public final class Q513 {

    private Q513() {
    }

    public static int findBottomLeftValue(BndNode root) {
        if (root == null) {
            return -1;
        }
        int[] best = {-1, -1};
        walk(root, 0, best);
        return best[1];
    }

    private static void walk(BndNode node, int depth, int[] best) {
        if (node == null) {
            return;
        }
        if (depth > best[0]) {
            best[0] = depth;
            best[1] = node.value;
        }
        walk(node.left, depth + 1, best);
        walk(node.right, depth + 1, best);
    }
}
