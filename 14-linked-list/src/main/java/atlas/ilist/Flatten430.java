package atlas.ilist;

public final class Flatten430 {
    private Flatten430() {
    }

    public static MultiNode flatten(MultiNode head) {
        flattenLevel(head);
        return head;
    }

    private static MultiNode flattenLevel(MultiNode node) {
        MultiNode current = node;
        MultiNode last = null;
        while (current != null) {
            if (current.child != null) {
                MultiNode childTail = flattenLevel(current.child);
                MultiNode next = current.next;
                current.next = current.child;
                current.child.prev = current;
                childTail.next = next;
                if (next != null) next.prev = childTail;
                current.child = null;
                last = childTail;
                current = childTail;
            } else {
                last = current;
            }
            current = current.next;
        }
        return last;
    }
}
