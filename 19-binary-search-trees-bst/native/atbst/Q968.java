package atlas.atbst;

/** LeetCode 968. Binary Tree Cameras. */
public final class Q968 {

    private static final int NEEDS = 0;
    private static final int COVERED = 1;
    private static final int HAS = 2;

    private static int cameras;

    private Q968() {
    }

    /**
     * The fewest cameras that watch every node, where a camera watches its node, its parent and its
     * immediate children.
     *
     * <p>Each call reports its subtree's state from the children up: a node with a camera, a node
     * that is covered without one, or a node that still needs its parent to place one. A node with
     * an uncovered child must take a camera, a node with a camera among its children is covered,
     * and a node with neither waits for its parent.</p>
     */
    public static int minCameraCover(BstNode root) {
        cameras = 0;
        if (walk(root) == NEEDS) {
            cameras++;
        }
        return cameras;
    }

    private static int walk(BstNode node) {
        if (node == null) {
            return COVERED;
        }
        int left = walk(node.left);
        int right = walk(node.right);
        if (left == NEEDS || right == NEEDS) {
            cameras++;
            return HAS;
        }
        if (left == HAS || right == HAS) {
            return COVERED;
        }
        return NEEDS;
    }
}
