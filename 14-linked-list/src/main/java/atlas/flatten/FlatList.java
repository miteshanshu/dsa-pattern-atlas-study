package atlas.flatten;

/** Builds and reads the multilevel chains of the flatten lesson. */
public final class FlatList {
    private FlatList() {
    }

    public static FlatNode of(int... values) {
        FlatNode head = null;
        FlatNode tail = null;
        for (int value : values) {
            FlatNode node = new FlatNode(value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
                node.prev = tail;
            }
            tail = node;
        }
        return head;
    }

    /** Hangs a child chain under the node at index, counting from zero. */
    public static FlatNode withChild(FlatNode head, int index, FlatNode child) {
        FlatNode walk = head;
        for (int i = 0; i < index; i++) {
            walk = walk.next;
        }
        walk.child = child;
        return head;
    }

    public static int length(FlatNode head) {
        int count = 0;
        for (FlatNode walk = head; walk != null; walk = walk.next) {
            count++;
        }
        return count;
    }

    public static int countAll(FlatNode head) {
        int count = length(head);
        for (FlatNode walk = head; walk != null; walk = walk.next) {
            if (walk.child != null) {
                count += countAll(walk.child);
            }
        }
        return count;
    }

    public static String toText(FlatNode head) {
        StringBuilder out = new StringBuilder();
        for (FlatNode walk = head; walk != null; walk = walk.next) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(walk.value);
        }
        return out.length() == 0 ? "empty" : out.toString();
    }

    public static int[] toArray(FlatNode head) {
        int[] values = new int[length(head)];
        int at = 0;
        for (FlatNode walk = head; walk != null; walk = walk.next) {
            values[at++] = walk.value;
        }
        return values;
    }

    /** True when every prev link points back at the node that points forward to it. */
    public static boolean prevLinksHold(FlatNode head) {
        FlatNode previous = null;
        for (FlatNode walk = head; walk != null; walk = walk.next) {
            if (walk.prev != previous) {
                return false;
            }
            previous = walk;
        }
        return true;
    }

    /** True when no node still carries a child, which a flattened chain must satisfy. */
    public static boolean noChildren(FlatNode head) {
        for (FlatNode walk = head; walk != null; walk = walk.next) {
            if (walk.child != null) {
                return false;
            }
        }
        return true;
    }
}
