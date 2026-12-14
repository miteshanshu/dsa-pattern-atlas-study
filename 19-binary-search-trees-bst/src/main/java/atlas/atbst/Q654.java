package atlas.atbst;

/** LeetCode 654. Maximum Binary Tree. */
public final class Q654 {

    private Q654() {
    }

    public static BstNode constructMaximumBinaryTree(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private static BstNode build(int[] nums, int low, int high) {
        if (low > high) {
            return null;
        }
        int best = low;
        for (int i = low + 1; i <= high; i++) {
            if (nums[i] > nums[best]) {
                best = i;
            }
        }
        BstNode node = new BstNode(nums[best]);
        node.left = build(nums, low, best - 1);
        node.right = build(nums, best + 1, high);
        return node;
    }
}
