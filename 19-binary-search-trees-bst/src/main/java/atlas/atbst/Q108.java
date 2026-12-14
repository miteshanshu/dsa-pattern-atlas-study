package atlas.atbst;

/** LeetCode 108. Convert Sorted Array to Binary Search Tree. */
public final class Q108 {

    private Q108() {
    }

    /**
     * Builds a height-balanced search tree from an array in increasing order.
     *
     * <p>The middle of each range becomes the node, so the two halves differ in size by at most
     * one and the finished tree is balanced. Any balanced answer is accepted, which is why the
     * choice between the lower and the upper middle does not matter.</p>
     */
    public static BstNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private static BstNode build(int[] nums, int low, int high) {
        if (low > high) {
            return null;
        }
        int middle = (low + high) >>> 1;
        BstNode node = new BstNode(nums[middle]);
        node.left = build(nums, low, middle - 1);
        node.right = build(nums, middle + 1, high);
        return node;
    }
}
