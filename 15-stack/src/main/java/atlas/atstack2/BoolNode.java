package atlas.atstack2;

/** The binary tree node the platform supplies for 2331, mirrored so the evaluation can be checked here. */
public final class BoolNode {
    public int val;
    public BoolNode left;
    public BoolNode right;

    public BoolNode(int val) {
        this.val = val;
    }

    public BoolNode(int val, BoolNode left, BoolNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
