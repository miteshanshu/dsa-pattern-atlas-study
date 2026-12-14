package atlas.kgroup;

/** A node of the k group lesson: a value and the reference to the node after it. */
public final class KNode {
    public int value;
    public KNode next;

    public KNode(int value) {
        this.value = value;
    }

    public KNode(int value, KNode next) {
        this.value = value;
        this.next = next;
    }
}
