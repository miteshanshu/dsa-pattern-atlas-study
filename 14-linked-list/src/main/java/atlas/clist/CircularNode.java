package atlas.clist;

/** One node of a circular list: a value and the next node. There is no null at the end. */
public final class CircularNode {
    public int value;
    public CircularNode next;

    public CircularNode(int value) {
        this.value = value;
    }
}
