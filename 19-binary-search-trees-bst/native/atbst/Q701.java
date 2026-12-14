package atlas.atbst;

/** LeetCode 701. Insert into a Binary Search Tree. */
public final class Q701 {

    private Q701() {
    }

    public static BstNode insertIntoBST(BstNode root, int val) {
        if (root == null) {
            return new BstNode(val);
        }
        BstNode node = root;
        while (true) {
            if (val < node.value) {
                if (node.left == null) {
                    node.left = new BstNode(val);
                    return root;
                }
                node = node.left;
            } else {
                if (node.right == null) {
                    node.right = new BstNode(val);
                    return root;
                }
                node = node.right;
            }
        }
    }
}
