package atlas.twopointers;

import java.util.IdentityHashMap;

/** Read-only analysis of a finite, stable singly-linked successor chain. */
public final class ReachableCycle {
  private ReachableCycle() {}

  public static final class Node {
    public final int value;
    public Node next;
    public Node(int value) { this.value = value; }
  }

  /** For an acyclic chain, prefixLength is its full length and cycleLength is zero. */
  public record Shape(Node entry, long prefixLength, long cycleLength) {
    public boolean cyclic() { return entry != null; }
    public long distinctReachable() { return prefixLength + cycleLength; }
  }

  /** Expected linear time and linear extra storage, using reference rather than value equality. */
  public static Shape byIdentity(Node head) {
    IdentityHashMap<Node, Long> positions = new IdentityHashMap<>();
    Node cursor = head;
    long count = 0;
    while (cursor != null) {
      Long earlier = positions.put(cursor, count);
      if (earlier != null) return new Shape(cursor, earlier, count - earlier);
      count++;
      cursor = cursor.next;
    }
    return new Shape(null, count, 0);
  }

  public static boolean hasCycle(Node head) { return collision(head) != null; }

  /** Linear time and constant extra storage. No payload or link is written. */
  public static Shape analyze(Node head) {
    Node meeting = collision(head);
    if (meeting == null) {
      long count = 0;
      for (Node cursor = head; cursor != null; cursor = cursor.next) count++;
      return new Shape(null, count, 0);
    }
    long period = 1;
    for (Node cursor = meeting.next; cursor != meeting; cursor = cursor.next) period++;
    Node fromHead = head;
    long prefix = 0;
    while (fromHead != meeting) {
      fromHead = fromHead.next;
      meeting = meeting.next;
      prefix++;
    }
    return new Shape(fromHead, prefix, period);
  }

  private static Node collision(Node head) {
    Node one = head;
    Node two = head;
    while (two != null && two.next != null) {
      one = one.next;
      two = two.next.next;
      // Equality before the first move would incorrectly accept every nonempty chain.
      if (one == two) return one;
    }
    return null;
  }
}
