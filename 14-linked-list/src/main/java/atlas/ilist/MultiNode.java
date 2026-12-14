package atlas.ilist;

public final class MultiNode {
    public int value;
    public MultiNode prev;
    public MultiNode next;
    public MultiNode child;

    public MultiNode(int value) {
        this.value = value;
    }
}
