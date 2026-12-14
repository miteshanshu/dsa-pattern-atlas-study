package atlas.atbst;

/** LeetCode 669. Trim a Binary Search Tree. */
public final class Q669 {

    private Q669() {
    }

    public static BstNode trimBST(BstNode root, int low, int high) {
        if (root == null) {
            return null;
        }
        if (root.value < low) {
            return trimBST(root.right, low, high);
        }
        if (root.value > high) {
            return trimBST(root.left, low, high);
        }
        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);
        return root;
    }
}
