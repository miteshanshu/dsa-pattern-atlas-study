public final class OddEven {
    private OddEven() {
    }

    public static MidFind.Node oddEven(MidFind.Node head) {
        if (head == null || head.next == null) return head;
        MidFind.Node odd = head;
        MidFind.Node even = head.next;
        MidFind.Node evenHead = even;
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
