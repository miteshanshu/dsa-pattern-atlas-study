package atlas.atbst;

/** LeetCode 1038. Binary Search Tree to Greater Sum Tree, the same problem as 538. */
public final class Q1038 {

    private Q1038() {
    }

    /**
     * Replaces every value with itself plus the sum of the values larger than it.
     *
     * <p>The decreasing order is exactly the order of the additions: read the values from the
     * largest down, keep a running sum, and the sum at each value is already the total of
     * everything larger. So the walk that answers the kth largest value also answers this
     * question, when the running total is written back into the node.</p>
     */
    public static BstNode bstToGst(BstNode root) {
        return convert(root, new int[1]);
    }

    private static BstNode convert(BstNode node, int[] sum) {
        if (node == null) {
            return null;
        }
        BstNode right = convert(node.right, sum);
        sum[0] += node.value;
        BstNode fresh = new BstNode(sum[0]);
        fresh.right = right;
        fresh.left = convert(node.left, sum);
        return fresh;
    }
}
