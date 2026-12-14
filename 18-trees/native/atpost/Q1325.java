package atlas.atpost;

/** LeetCode 1325, Delete Leaves With a Given Value: a leaf of that value goes, and its parent may follow. */
public final class Q1325 {

    private Q1325() {
    }

    /** The tree with every leaf of the given value removed, repeatedly, until none is left. */
    public static PostNode removeLeafNodes(PostNode root, int target) {
        if (root == null) {
            return null;
        }
        root.left = removeLeafNodes(root.left, target);
        root.right = removeLeafNodes(root.right, target);
        if (root.left == null && root.right == null && root.value == target) {
            return null;
        }
        return root;
    }
}
