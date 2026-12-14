package atlas.midlist;

public final class OddEvenList328 {
    private OddEvenList328() {
    }

    public static MidNode oddEven(MidNode head) {
        if (head == null || head.next == null) return head;
        MidNode odd = head;
        MidNode even = head.next;
        MidNode evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }
}
