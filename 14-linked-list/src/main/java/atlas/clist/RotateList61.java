package atlas.clist;

/** Rotates a singly linked list to the right by joining it into a circle and cutting it at the new tail. */
public final class RotateList61 {
    public static final class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public static Node of(int... values) {
        Node head = null;
        Node tail = null;
        for (int value : values) {
            Node node = new Node(value);
            if (head == null) {
                head = node;
            } else {
                tail.next = node;
            }
            tail = node;
        }
        return head;
    }

    public static Node rotateRight(Node head, int k) {
        if (head == null || head.next == null) {
            return head;
        }
        int length = 1;
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        int shift = k % length;
        if (shift == 0) {
            return head;
        }
        tail.next = head;
        Node newTail = head;
        for (int step = 0; step < length - shift - 1; step++) {
            newTail = newTail.next;
        }
        Node newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }

    static String text(Node head) {
        StringBuilder out = new StringBuilder("[");
        for (Node node = head; node != null; node = node.next) {
            if (node != head) {
                out.append(", ");
            }
            out.append(node.value);
        }
        return out.append("]").toString();
    }

    public static String demo() {
        return text(rotateRight(of(1, 2, 3, 4, 5), 2)) + " " + text(rotateRight(of(0, 1, 2), 4));
    }
}
