package atlas.reclist;

public final class ReorderList143 {
    private ReorderList143() {
    }

    public static void reorderList(RecNode head) {
        if (head == null) return;
        int size = 0;
        for (RecNode node = head; node != null; node = node.next) size++;
        RecNode[] front = {head};
        interleave(front, head, size, 1);
        front[0].next = null;
    }

    private static void interleave(RecNode[] front, RecNode node, int size, int index) {
        if (node == null) return;
        interleave(front, node.next, size, index + 1);
        if (index > (size + 1) / 2) {
            RecNode first = front[0];
            RecNode nextFirst = first.next;
            first.next = node;
            node.next = nextFirst;
            front[0] = nextFirst;
        }
    }
}
