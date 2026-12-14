package atlas.atsim;

/** LeetCode 572. Subtree of Another Tree. */
public final class Q572 {

    private Q572() {
    }

    public static boolean isSubtree(SimNode root, SimNode subRoot) {
        if (root == null) {
            return false;
        }
        if (Q100.isSameTree(root, subRoot)) {
            return true;
        }
        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }
}
