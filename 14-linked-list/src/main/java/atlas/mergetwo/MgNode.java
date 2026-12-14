package atlas.mergetwo;

/** One node of a singly linked list of integers. */
public final class MgNode {
    public int value;
    public MgNode next;

    public MgNode(int value) {
        this.value = value;
    }

    public MgNode(int value, MgNode next) {
        this.value = value;
        this.next = next;
    }

    @Override
    public String toString() {
        StringBuilder out = new StringBuilder();
        MgNode node = this;
        int guard = 0;
        while (node != null && guard++ < 64) {
            if (out.length() > 0) {
                out.append(", ");
            }
            out.append(node.value);
            node = node.next;
        }
        return "[" + out + "]";
    }
}
