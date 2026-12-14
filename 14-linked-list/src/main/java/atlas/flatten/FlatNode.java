package atlas.flatten;

/** One value of the flatten lesson: a next link, a prev link and a child link. */
public final class FlatNode {
    public int value;
    public FlatNode next;
    public FlatNode prev;
    public FlatNode child;

    public FlatNode(int value) {
        this.value = value;
    }
}
