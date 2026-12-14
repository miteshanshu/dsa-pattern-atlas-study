package atlas.clist;

/** Splits a list into k consecutive parts whose lengths differ by at most one, earlier parts first. */
public final class SplitList725 {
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

    public static Node[] splitListToParts(Node head, int k) {
        int length = 0;
        for (Node node = head; node != null; node = node.next) {
            length++;
        }
        int base = length / k;
        int extra = length % k;
        Node[] parts = new Node[k];
        Node node = head;
        for (int part = 0; part < k; part++) {
            int take = base + (part < extra ? 1 : 0);
            if (take == 0) {
                parts[part] = null;
                continue;
            }
            parts[part] = node;
            for (int step = 1; step < take; step++) {
                node = node.next;
            }
            Node following = node.next;
            node.next = null;
            node = following;
        }
        return parts;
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
        Node[] small = splitListToParts(of(1, 2, 3), 5);
        StringBuilder first = new StringBuilder("[");
        for (int index = 0; index < small.length; index++) {
            if (index > 0) {
                first.append(", ");
            }
            first.append(text(small[index]));
        }
        first.append("]");
        Node[] large = splitListToParts(of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10), 3);
        StringBuilder second = new StringBuilder("[");
        for (int index = 0; index < large.length; index++) {
            if (index > 0) {
                second.append(", ");
            }
            second.append(text(large[index]));
        }
        second.append("]");
        return first + " " + second;
    }
}
