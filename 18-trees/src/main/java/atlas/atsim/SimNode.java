package atlas.atsim;

/** A node of the trees a simultaneous walk compares: one value and two references. */
public final class SimNode {

    public final int value;
    public SimNode left;
    public SimNode right;

    public SimNode(int value) {
        this.value = value;
    }

    public SimNode(int value, SimNode left, SimNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
