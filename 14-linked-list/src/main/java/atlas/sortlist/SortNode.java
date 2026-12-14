package atlas.sortlist;

/** One value of the sort lesson, with the next node hanging off it. */
public final class SortNode {
    public int value;
    public SortNode next;

    public SortNode(int value) {
        this.value = value;
    }
}
