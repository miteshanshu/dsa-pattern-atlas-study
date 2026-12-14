class MiddleTemplate {
  static final class Node { Node next; }
  // Stable finite null-terminated chain, no cycle validation here.
  static Node find(Node head, boolean upper) {
    if (head == null) return null;
    Node one = head, two = upper ? head : head.next;
    while (two != null && two.next != null) {
      one = one.next;
      two = two.next.next;
    }
    return one;
  }
}
