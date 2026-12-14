package atlas.atrun;

/** LeetCode 1026, Maximum Difference Between Node and Ancestor: the largest gap on a path down. */
public final class Q1026 {

    private Q1026() {
    }

    public static int maxAncestorDiff(RunNode root) {
        if (root == null) {
            return 0;
        }
        return spread(root, root.value, root.value);
    }

    private static int spread(RunNode node, int low, int high) {
        int best = Math.max(high - node.value, node.value - low);
        int nextLow = Math.min(low, node.value);
        int nextHigh = Math.max(high, node.value);
        if (node.left != null) {
            best = Math.max(best, spread(node.left, nextLow, nextHigh));
        }
        if (node.right != null) {
            best = Math.max(best, spread(node.right, nextLow, nextHigh));
        }
        return best;
    }
}
