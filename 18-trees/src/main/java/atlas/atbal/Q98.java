package atlas.atbal;

/** LeetCode 98, Validate Binary Search Tree: every left value below, every right value above. */
public final class Q98 {

    private Q98() {
    }

    public static boolean isValidBST(BalNode root) {
        return valid(root, null, null);
    }

    private static boolean valid(BalNode node, Integer low, Integer high) {
        if (node == null) {
            return true;
        }
        if (low != null && node.value <= low) {
            return false;
        }
        if (high != null && node.value >= high) {
            return false;
        }
        return valid(node.left, low, node.value) && valid(node.right, node.value, high);
    }
}
