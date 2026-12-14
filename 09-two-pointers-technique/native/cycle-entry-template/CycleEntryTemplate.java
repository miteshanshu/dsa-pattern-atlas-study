class CycleEntryTemplate {
  static final class Node { Node next; }
  static Node entry(Node head) {
    Node slow = head;
    Node fast = head;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
      if (slow != fast) continue;
      Node anchor = head;
      while (anchor != slow) {
        anchor = anchor.next;
        slow = slow.next;
      }
      return anchor;
    }
    return null;
  }
}
