package atlas.atbst;

/** LeetCode 700. Search in a Binary Search Tree. */
public final class Q700 {

    private Q700() {
    }

    public static BstNode searchBST(BstNode root, int val) {
        BstNode node = root;
        while (node != null && node.value != val) {
            node = val < node.value ? node.left : node.right;
        }
        return node;
    }
}
