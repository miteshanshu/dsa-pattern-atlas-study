package atlas.twopointers.adapters.p148;

public final class Split148 {
  public ListNode sortList(ListNode head) {
    if (head == null || head.next == null) return head;
    ListNode lower = head, twice = head.next;
    while (twice != null && twice.next != null) {
      lower = lower.next;
      twice = twice.next.next;
    }
    ListNode right = lower.next;
    lower.next = null;
    return merge(sortList(head), sortList(right));
  }
  private ListNode merge(ListNode left, ListNode right) {
    ListNode dummy = new ListNode(0), tail = dummy;
    while (left != null && right != null) {
      if (left.val <= right.val) {
        tail.next = left;
        left = left.next;
      } else {
        tail.next = right;
        right = right.next;
      }
      tail = tail.next;
    }
    tail.next = left != null ? left : right;
    return dummy.next;
  }
}
