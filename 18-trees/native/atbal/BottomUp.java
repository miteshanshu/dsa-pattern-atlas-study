package atlas.atbal;

/**
 * Two questions answered by one pass from the leaves: whether the tree is balanced, and whether it
 * is a search tree. Both return a fact upward instead of asking again below.
 */
public final class BottomUp {

    private int visits;
    private int sentinelHits;

    public int visits() {
        return visits;
    }

    public int sentinelHits() {
        return sentinelHits;
    }

    /** Whether every node's two subtrees differ in height by at most one. */
    public boolean balanced(BalNode root) {
        visits = 0;
        sentinelHits = 0;
        return height(root) >= 0;
    }

    private int height(BalNode node) {
        if (node == null) {
            return 0;
        }
        visits++;
        int left = height(node.left);
        int right = height(node.right);
        if (left < 0 || right < 0 || Math.abs(left - right) > 1) {
            sentinelHits++;
            return -1;
        }
        return 1 + Math.max(left, right);
    }

    /** Whether the tree is a search tree: every left subtree below, every right subtree above. */
    public boolean searchTree(BalNode root) {
        visits = 0;
        sentinelHits = 0;
        return root == null || bounds(root) != null;
    }

    private long[] bounds(BalNode node) {
        if (node == null) {
            return null;
        }
        visits++;
        long[] left = bounds(node.left);
        long[] right = bounds(node.right);
        if (left == null && node.left != null) {
            return null;
        }
        if (right == null && node.right != null) {
            return null;
        }
        long low = node.value;
        long high = node.value;
        if (left != null) {
            if (left[1] >= node.value) {
                return null;
            }
            low = left[0];
        }
        if (right != null) {
            if (right[0] <= node.value) {
                return null;
            }
            high = right[1];
        }
        return new long[] {low, high};
    }
}
