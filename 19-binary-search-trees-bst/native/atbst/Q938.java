package atlas.atbst;

/** LeetCode 938. Range Sum of BST. */
public final class Q938 {

    private Q938() {
    }

    /**
     * The sum of the values inside the closed range, with the bounds deciding which side to read.
     *
     * <p>A value below the range rules out its own left subtree, because everything there is
     * smaller still, and a value above the range rules out its right subtree for the same reason.
     * Only a value inside the range needs both sides read.</p>
     */
    public static int rangeSumBST(BstNode root, int low, int high) {
        return rangeSumBST(root, low, high, new int[1]);
    }

    /** The same sum, counting every node read into the first slot of the given array. */
    public static int rangeSumBST(BstNode root, int low, int high, int[] reads) {
        if (root == null) {
            return 0;
        }
        reads[0]++;
        if (root.value < low) {
            return rangeSumBST(root.right, low, high, reads);
        }
        if (root.value > high) {
            return rangeSumBST(root.left, low, high, reads);
        }
        return root.value + rangeSumBST(root.left, low, high, reads)
                + rangeSumBST(root.right, low, high, reads);
    }

    /** The same sum read without the bounds, which visits every node of the shape. */
    public static int rangeSumEverywhere(BstNode root, int low, int high) {
        if (root == null) {
            return 0;
        }
        int inside = root.value >= low && root.value <= high ? root.value : 0;
        return inside + rangeSumEverywhere(root.left, low, high) + rangeSumEverywhere(root.right, low, high);
    }
}
