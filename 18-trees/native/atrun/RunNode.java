package atlas.atrun;

/** A node of the tree the running-sum walks read: one value and two references. */
public final class RunNode {

    public final int value;
    public RunNode left;
    public RunNode right;

    public RunNode(int value) {
        this.value = value;
    }

    public RunNode(int value, RunNode left, RunNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
