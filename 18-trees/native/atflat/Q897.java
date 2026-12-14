package atlas.atflat;

/** LeetCode 897. Increasing Order Search Tree. */
public final class Q897 {

    private static FlatNode head;
    private static FlatNode tail;

    private Q897() {
    }

    public static FlatNode increasingBST(FlatNode root) {
        head = null;
        tail = null;
        append(root);
        return head;
    }

    private static void append(FlatNode node) {
        if (node == null) {
            return;
        }
        append(node.left);
        node.left = null;
        if (head == null) {
            head = node;
        } else {
            tail.right = node;
        }
        tail = node;
        append(node.right);
    }
}
