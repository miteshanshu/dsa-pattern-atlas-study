package atlas.twopointers.adapters.cycle141;

public final class Cycle141 {
  public boolean hasCycle(ListNode head) {
    ListNode runner = head;
    ListNode scout = head;
    while (scout != null && scout.next != null) {
      runner = runner.next;
      scout = scout.next.next;
      if (runner == scout) {
        return true;
      }
    }
    return false;
  }
}
