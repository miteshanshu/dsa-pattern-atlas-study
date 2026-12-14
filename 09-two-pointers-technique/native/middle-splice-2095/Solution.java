class Solution {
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
