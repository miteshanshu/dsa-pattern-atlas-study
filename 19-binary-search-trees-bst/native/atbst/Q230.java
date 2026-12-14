package atlas.atbst;

/** LeetCode 230. Kth Smallest Element in a BST. */
public final class Q230 {

    private Q230() {
    }

    /**
     * The kth smallest value, found by counting instead of walking.
     *
     * <p>Every node is told how many values its subtree holds, and that count decides which side
     * the answer is on: if the left subtree holds fewer than k-1 values the answer is the node, and
     * otherwise the walk descends one side and the other side is never entered.</p>
     */
    public static int kthSmallest(BstNode root, int k) {
        int left = size(root.left);
        if (k == left + 1) {
            return root.value;
        }
        if (k <= left) {
            return kthSmallest(root.left, k);
        }
        return kthSmallest(root.right, k - left - 1);
    }

    private static int size(BstNode node) {
        return node == null ? 0 : 1 + size(node.left) + size(node.right);
    }
}
