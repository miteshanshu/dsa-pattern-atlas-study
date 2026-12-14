package atlas.revlist;

public final class DoubleIt2816 {
    private DoubleIt2816() {
    }

    public static RevNode doubleIt(RevNode head) {
        RevNode reversed = reverse(head);
        int carry = 0;
        for (RevNode node = reversed; node != null; node = node.next) {
            int digit = node.value * 2 + carry;
            node.value = digit % 10;
            carry = digit / 10;
        }
        RevNode result = reverse(reversed);
        if (carry == 0) return result;
        RevNode grown = new RevNode(carry);
        grown.next = result;
        return grown;
    }

    private static RevNode reverse(RevNode head) {
        RevNode previous = null;
        RevNode current = head;
        while (current != null) {
            RevNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }
}
