package atlas.twopointers.adapters.entry142;

public final class Entry142 {
  public ListNode detectCycle(ListNode head) {
    ListNode runner = head;
    ListNode scout = head;
    while (scout != null && scout.next != null) {
      runner = runner.next;
      scout = scout.next.next;
      if (runner == scout) {
        ListNode fromHead = head;
        while (fromHead != runner) {
          fromHead = fromHead.next;
          runner = runner.next;
        }
        return fromHead;
      }
    }
    return null;
  }
}
