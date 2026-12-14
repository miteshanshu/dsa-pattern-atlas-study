package atlas.twopointers.adapters.p2095;

public final class Splice2095 {
  public ListNode deleteMiddle(ListNode head) {
    if (head.next == null) return null;
    ListNode before = null, one = head, two = head;
    while (two != null && two.next != null) {
      before = one;
      one = one.next;
      two = two.next.next;
    }
    before.next = one.next;
    one.next = null;
    return head;
  }
}
