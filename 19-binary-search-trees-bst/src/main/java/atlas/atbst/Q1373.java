package atlas.atbst;

/** LeetCode 1373. Maximum Sum BST in Binary Tree. */
public final class Q1373 {

    private static int best;

    private Q1373() {
    }

    /**
     * The largest sum of any subtree that is a search tree, counting an empty one as zero.
     *
     * <p>Each call reports whether its subtree is a search tree, its size, its smallest and largest
     * values and its sum, and a node is a search tree when both children are and its own value sits
     * between the largest value of the left subtree and the smallest of the right one.</p>
     */
    public static int maxSumBST(BstNode root) {
        best = 0;
        walk(root);
        return best;
    }

    private static int[] walk(BstNode node) {
        if (node == null) {
            return new int[] {1, 0, Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
        }
        int[] left = walk(node.left);
        int[] right = walk(node.right);
        int sum = left[4] + right[4] + node.value;
        if (left[0] == 1 && right[0] == 1 && left[3] < node.value && node.value < right[2]) {
            if (sum > best) {
                best = sum;
            }
            return new int[] {1, left[1] + right[1] + 1, Math.min(left[2], node.value),
                Math.max(right[3], node.value), sum};
        }
        return new int[] {0, 0, 0, 0, sum};
    }
}
