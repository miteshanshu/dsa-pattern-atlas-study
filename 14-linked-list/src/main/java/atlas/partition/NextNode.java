package atlas.partition;

/** One node of problem 117: a value, two children and the next pointer to fill. */
public final class NextNode {
    public int value;
    public NextNode left;
    public NextNode right;
    public NextNode next;

    public NextNode(int value) {
        this.value = value;
    }

    public NextNode(int value, NextNode left, NextNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
