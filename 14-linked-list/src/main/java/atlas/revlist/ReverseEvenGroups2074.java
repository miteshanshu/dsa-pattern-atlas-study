package atlas.revlist;

public final class ReverseEvenGroups2074 {
    private ReverseEvenGroups2074() {
    }

    public static RevNode reverseEvenLengthGroups(RevNode head) {
        RevNode before = null;
        RevNode current = head;
        int size = 1;
        while (current != null) {
            int length = 0;
            RevNode probe = current;
            RevNode groupLast = current;
            while (probe != null && length < size) {
                groupLast = probe;
                probe = probe.next;
                length++;
            }
            RevNode groupTail = current;
            if (length % 2 == 0) {
                RevNode previous = null;
                RevNode node = current;
                for (int i = 0; i < length; i++) {
                    RevNode next = node.next;
                    node.next = previous;
                    previous = node;
                    node = next;
                }
                if (before == null) {
                    head = previous;
                } else {
                    before.next = previous;
                }
                groupTail.next = probe;
            }
            before = length % 2 == 0 ? groupTail : groupLast;
            current = probe;
            size++;
        }
        return head;
    }
}
