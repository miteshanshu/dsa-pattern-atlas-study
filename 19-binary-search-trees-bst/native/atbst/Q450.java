package atlas.atbst;

/** LeetCode 450. Delete Node in a BST. */
public final class Q450 {

    private Q450() {
    }

    public static BstNode deleteNode(BstNode root, int key) {
        if (root == null) {
            return null;
        }
        if (key < root.value) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.value) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null) {
                return root.right;
            }
            if (root.right == null) {
                return root.left;
            }
            BstNode next = root.right;
            while (next.left != null) {
                next = next.left;
            }
            BstNode lifted = new BstNode(next.value, root.left, root.right);
            lifted.right = deleteNode(lifted.right, next.value);
            return lifted;
        }
        return root;
    }
}
