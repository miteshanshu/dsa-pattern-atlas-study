package atlas.attreedp;

/** LeetCode 968. Binary Tree Cameras. */
public final class Q968 {

    private static final int NEEDS = 0;
    private static final int COVERED = 1;
    private static final int CAMERA = 2;

    private static int cameras;

    private Q968() {
    }

    public static int minCameraCover(DpNode root) {
        cameras = 0;
        if (watch(root) == NEEDS) {
            cameras++;
        }
        return cameras;
    }

    private static int watch(DpNode node) {
        if (node == null) {
            return COVERED;
        }
        int left = watch(node.left);
        int right = watch(node.right);
        if (left == NEEDS || right == NEEDS) {
            cameras++;
            return CAMERA;
        }
        if (left == CAMERA || right == CAMERA) {
            return COVERED;
        }
        return NEEDS;
    }
}
