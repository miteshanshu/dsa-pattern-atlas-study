package atlas.intersect;

/** One node of a singly linked list of integers. */
public final class INode {
    public int value;
    public INode next;

    public INode(int value) {
        this.value = value;
    }

    public INode(int value, INode next) {
        this.value = value;
        this.next = next;
    }
}
